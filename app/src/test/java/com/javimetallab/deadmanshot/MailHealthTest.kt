package com.javimetallab.deadmanshot

import com.javimetallab.deadmanshot.core.ConnectionProblem
import com.javimetallab.deadmanshot.core.MailHealth
import com.javimetallab.deadmanshot.core.MailKind
import com.javimetallab.deadmanshot.core.MailRecord
import com.javimetallab.deadmanshot.core.MailWarning
import com.javimetallab.deadmanshot.core.SmtpConfig
import com.javimetallab.deadmanshot.mail.Security
import com.javimetallab.deadmanshot.mail.SmtpException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException
import java.net.ConnectException
import java.net.NoRouteToHostException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class MailHealthTest {
    private val smtp = SmtpConfig("smtp.example.com", 465, Security.SSL, "me@example.com", "", hasPassword = true)

    private fun record(lastAt: Long = 0, kind: MailKind = MailKind.TEST, ok: Boolean = false, everOk: Boolean = false) =
        MailRecord(lastAt, kind, ok, if (ok) "" else "reason", everOk)

    // --- Home warnings ---

    @Test fun newInstallWithSwitchOffSaysNothing() {
        assertNull(MailHealth.warning(MailRecord.NONE, switchOn = false, statusShowsFailure = false))
    }

    @Test fun switchOnWithoutAnyTestAsksForOne() {
        assertEquals(MailWarning.NeverTested, MailHealth.warning(MailRecord.NONE, switchOn = true, statusShowsFailure = false))
    }

    @Test fun switchOnAfterGoodTestSaysNothing() {
        assertNull(MailHealth.warning(record(100, ok = true, everOk = true), switchOn = true, statusShowsFailure = false))
    }

    @Test fun goodTestWithAnOldAccountStillAsksForOne() {
        // The last attempt went out, but the account changed since: everOk is false.
        val r = record(100, ok = true, everOk = false)
        assertEquals(MailWarning.NeverTested, MailHealth.warning(r, switchOn = true, statusShowsFailure = false))
        assertNull(MailHealth.warning(r, switchOn = false, statusShowsFailure = false))
    }

    @Test fun failedTestIsShownEvenWithTheSwitchOff() {
        val w = MailHealth.warning(record(100, MailKind.TEST), switchOn = false, statusShowsFailure = false)
        assertEquals(MailWarning.LastFailed(MailKind.TEST, 100, "reason"), w)
    }

    @Test fun failureWinsOverNeverTested() {
        val w = MailHealth.warning(record(100, MailKind.TEST), switchOn = true, statusShowsFailure = false)
        assertTrue(w is MailWarning.LastFailed)
    }

    @Test fun failureAfterAnEarlierSuccessIsStillShown() {
        val w = MailHealth.warning(record(200, MailKind.TEST, everOk = true), switchOn = true, statusShowsFailure = false)
        assertTrue(w is MailWarning.LastFailed)
    }

    @Test fun failedRealEmailStaysAfterTheSwitchIsReset() {
        // After "I'm OK" the status card no longer shows it: the warning does.
        val w = MailHealth.warning(record(300, MailKind.REAL), switchOn = true, statusShowsFailure = false)
        assertEquals(MailWarning.LastFailed(MailKind.REAL, 300, "reason"), w)
    }

    @Test fun failedRealEmailIsNotSaidTwiceWhileFired() {
        assertNull(MailHealth.warning(record(300, MailKind.REAL), switchOn = true, statusShowsFailure = true))
    }

    @Test fun failedTestIsShownEvenWhileTheRealEmailFails() {
        val w = MailHealth.warning(record(400, MailKind.TEST), switchOn = true, statusShowsFailure = true)
        assertTrue(w is MailWarning.LastFailed)
    }

    // --- Which account a success proves ---

    @Test fun successProvesTheSameAccount() {
        assertTrue(MailHealth.everOk(MailHealth.accountKey(smtp), smtp))
        // Case and spaces do not make it another account.
        assertTrue(MailHealth.everOk(MailHealth.accountKey(smtp), smtp.copy(host = " SMTP.Example.com ", user = "Me@Example.com")))
    }

    @Test fun noSuccessProvesNothing() {
        assertFalse(MailHealth.everOk(null, smtp))
        assertFalse(MailHealth.everOk("", smtp))
    }

    @Test fun anyAccountChangeNeedsANewTest() {
        val key = MailHealth.accountKey(smtp)
        for (other in listOf(
            smtp.copy(host = "mail.example.org"),
            smtp.copy(port = 587),
            smtp.copy(security = Security.STARTTLS),
            smtp.copy(user = "you@example.com"),
            smtp.copy(from = "alias@example.com"),
            smtp.copy(passwordGen = 1),
        )) {
            assertFalse(other.toString(), MailHealth.everOk(key, other))
            assertNotEquals(key, MailHealth.accountKey(other))
        }
    }

    @Test fun thePasswordItselfIsNeverInTheKey() {
        assertFalse("secret" in MailHealth.accountKey(smtp))
        assertEquals(MailHealth.accountKey(smtp), MailHealth.accountKey(smtp.copy(hasPassword = false)))
    }

    // --- Readable reasons ---

    @Test fun networkFailuresAreRecognised() {
        assertEquals(ConnectionProblem.NO_HOST, MailHealth.connectionProblem(UnknownHostException("smtp.gmail.com")))
        assertEquals(ConnectionProblem.NO_CONNECTION, MailHealth.connectionProblem(ConnectException("ECONNREFUSED")))
        assertEquals(ConnectionProblem.NO_CONNECTION, MailHealth.connectionProblem(SocketTimeoutException("connect timed out")))
        assertEquals(ConnectionProblem.NO_CONNECTION, MailHealth.connectionProblem(NoRouteToHostException()))
    }

    @Test fun wrappedNetworkFailuresAreRecognised() {
        val e = IOException("send failed", UnknownHostException("x"))
        assertEquals(ConnectionProblem.NO_HOST, MailHealth.connectionProblem(e))
    }

    @Test fun serverRefusalsAreNotNetworkFailures() {
        assertNull(MailHealth.connectionProblem(SmtpException("535 5.7.8 Username and Password not accepted")))
        assertNull(MailHealth.connectionProblem(IOException("Connection closed by the server")))
        assertNull(MailHealth.connectionProblem(IllegalStateException()))
    }
}
