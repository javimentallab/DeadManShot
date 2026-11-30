package com.javimetallab.deadmanshot.core

import java.net.ConnectException
import java.net.NoRouteToHostException
import java.net.PortUnreachableException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

/** A test sent from the app, or the real email when the switch fires. */
enum class MailKind { TEST, REAL }

/**
 * What the app remembers about sending, so that a failure does not vanish
 * once the test result scrolls away or the switch is reset.
 */
data class MailRecord(
    /** When the last attempt ended; 0 if none has been recorded. */
    val lastAt: Long,
    val lastKind: MailKind,
    val lastOk: Boolean,
    /** Why it failed, in words the user can act on; blank when it went out. */
    val lastError: String,
    /** A test or a real email went out with the sending account as it is now. */
    val everOk: Boolean,
) {
    companion object {
        val NONE = MailRecord(0, MailKind.TEST, lastOk = false, lastError = "", everOk = false)
    }
}

/** What Home has to say about the email, if anything. */
sealed interface MailWarning {
    /** The last test or real email did not go out. */
    data class LastFailed(val kind: MailKind, val at: Long, val reason: String) : MailWarning

    /** The switch is on, but no email has gone out yet with the current account. */
    data object NeverTested : MailWarning
}

/** A failure to reach the server at all, as opposed to the server saying no. */
enum class ConnectionProblem {
    /** The server's name does not resolve: a typo, or no internet. */
    NO_HOST,
    /** The name resolves but nothing answers: no internet, a wrong port, or a network that blocks it. */
    NO_CONNECTION,
}

/** Rules that do not need Android, so the JVM tests can check them. */
object MailHealth {
    /**
     * Everything that decides whether an email goes out. [passwordGen] changes
     * whenever the password does, so the password itself is never part of it.
     */
    fun accountKey(smtp: SmtpConfig): String = listOf(
        smtp.host.trim().lowercase(),
        smtp.port.toString(),
        smtp.security.name,
        smtp.user.trim().lowercase(),
        smtp.from.trim().lowercase(),
        smtp.passwordGen.toString(),
    ).joinToString("\n")

    /** True when [okKey] was saved by a successful send with the account as it is in [smtp]. */
    fun everOk(okKey: String?, smtp: SmtpConfig): Boolean = okKey != null && okKey == accountKey(smtp)

    /**
     * The warning Home shows. [statusShowsFailure] is true while the status card
     * already says that the real email failed, so it is not said twice.
     */
    fun warning(record: MailRecord, switchOn: Boolean, statusShowsFailure: Boolean): MailWarning? = when {
        record.lastAt > 0 && !record.lastOk ->
            if (statusShowsFailure && record.lastKind == MailKind.REAL) null
            else MailWarning.LastFailed(record.lastKind, record.lastAt, record.lastError)
        switchOn && !record.everOk -> MailWarning.NeverTested
        else -> null
    }

    /** Looks through the causes for a network failure; null if the server was reached. */
    fun connectionProblem(e: Throwable): ConnectionProblem? {
        var cause: Throwable? = e
        var depth = 0
        while (cause != null && depth++ < 8) {
            when (cause) {
                is UnknownHostException -> return ConnectionProblem.NO_HOST
                is ConnectException, is NoRouteToHostException, is PortUnreachableException,
                is SocketTimeoutException -> return ConnectionProblem.NO_CONNECTION
            }
            cause = cause.cause
        }
        return null
    }
}
