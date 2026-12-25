# Datenschutzerklärung — DeadManShot

*Letzte Aktualisierung: 25. Dezember 2026*

*[English](PRIVACY.md) · [Español](PRIVACY.es.md) · [Deutsch](PRIVACY.de.md) · [Français](PRIVACY.fr.md) · [Italiano](PRIVACY.it.md) · [Nederlands](PRIVACY.nl.md) · [Polski](PRIVACY.pl.md) · [Português](PRIVACY.pt.md) · [Русский](PRIVACY.ru.md) · [Українська](PRIVACY.uk.md) · [简体中文](PRIVACY.zh-CN.md) · [日本語](PRIVACY.ja.md) · [한국어](PRIVACY.ko.md) · [ไทย](PRIVACY.th.md) · [हिन्दी](PRIVACY.hi.md) · [Català](PRIVACY.ca.md) · [Galego](PRIVACY.gl.md) · [Euskara](PRIVACY.eu.md)*

## 1. Verantwortlicher

Die Anwendung DeadManShot (die „App“) wird auf Google Play, Huawei AppGallery und ONE store (zusammen die „Stores“) von Javier Comyn Pérez, mit Anschrift calle Olivos, número 36, 28670 Villaviciosa de Odón, Madrid, España (der „Anbieter“), unter dem Entwicklernamen javimentallab veröffentlicht. Der Anbieter ist der Verantwortliche für die in den Abschnitten 7 und 8 genannten personenbezogenen Daten, und der Nutzer kann den Anbieter unter jotacomyn@gmail.com kontaktieren.

## 2. Verarbeitung personenbezogener Daten in der App

Die Funktionen der App senden keinerlei Daten an den Anbieter oder an einen Server des Anbieters. Die App verfügt weder über Nutzerkonten noch über eigene Analysewerkzeuge. Die Werbung, die sie anzeigt, und der Kauf, der sie entfernt, sind in den Abschnitten 7 und 8 beschrieben.

## 3. Von der App übermittelte Daten und deren Empfänger

Abgesehen von der Werbung und dem Kauf verbindet sich die App ausschließlich mit den vom Nutzer eingerichteten Servern und nur, um die von ihm eingerichteten Aktionen auszuführen:

- **Mailserver des Nutzers (SMTP):** zum Senden der vom Nutzer verfassten E-Mail mit ihren Anhängen an die von ihm gewählten Empfänger, wenn die Frist abläuft oder wenn der Nutzer einen Test sendet. Die Verbindung ist stets verschlüsselt (TLS), und das Zertifikat des Servers wird geprüft.
- **Computer des Nutzers:** über Wake on LAN und SSH, um die vom Nutzer aktivierten Aktionen auszuführen: seinen eigenen Befehl, die Vernichtung eines Schlüssels, die Vernichtung eines Ordners und das Herunterfahren des Computers.

Die App wählt diese Server nicht aus; deren Betreiber verarbeiten die Daten nach ihren eigenen Bedingungen. Die Empfänger der E-Mail erhalten das, was der Nutzer geschrieben und angehängt hat. Der Anbieter greift auf diese Daten nicht zu und ist an ihrer Verarbeitung nicht beteiligt.

## 4. Herzfrequenz

Aktiviert der Nutzer die Funktion *Puls*, liest die App die letzten Herzfrequenzmessungen aus dem vom Nutzer gewählten Export der Datenbank der Anwendung Gadgetbridge. Die Messungen werden auf dem Gerät selbst gelesen und nirgendwohin gesendet, und es werden nur der letzte Wert und dessen Uhrzeit gespeichert, um sie dem Nutzer anzuzeigen. Der Anbieter greift auf diese Daten nicht zu.

## 5. Auf dem Gerät gespeicherte Daten

Die App speichert im privaten Speicher des Geräts: die Einstellungen zur Frist; die E-Mail (Empfänger, Betreff, Text und Liste der Anhänge); das Absenderkonto; das Ergebnis des letzten Versands mit seinem Datum, seiner Art (Test oder Warn-E-Mail), der Angabe, ob er erfolgreich war, und andernfalls dem Grund des Fehlers; die Daten des Computers (Adressen, Pfade, Befehl und SSH-Benutzer); den Fingerabdruck des SSH-Servers; die letzte Herzfrequenzmessung sowie die Angabe, ob dem Nutzer Werbung anzuzeigen ist, seine Wahl in Bezug auf die Werbung und die Daten, die die Werbe- und Kaufkomponenten für ihren Betrieb benötigen. Die Passwörter für E-Mail und SSH werden mit einem Schlüssel verschlüsselt gespeichert, der den Android Keystore niemals verlässt. Die Anhänge werden nicht kopiert: Die App behält lediglich die Berechtigung, sie an ihrem Speicherort zu lesen. Die Sicherung der App ist deaktiviert und wird nicht aktiviert, sodass keine dieser Daten im Rahmen von Android-Sicherungen das Gerät verlassen. Durch die Deinstallation der App werden sie alle gelöscht.

## 6. Berechtigungen

Die App fordert vom Nutzer ab Android 13 die Berechtigung für Benachrichtigungen für die Erinnerungen, die Alarme und die Ergebnisse an sowie die Berechtigung für genaue Alarme („Wecker und Erinnerungen“), damit die Frist pünktlich eingehalten wird. Die übrigen von der App verwendeten Berechtigungen werden bei der Installation erteilt und sind auf ihrer Seite in jedem der Stores aufgeführt.

## 7. Werbung

Die App ist kostenlos und finanziert sich durch Werbung. Sie zeigt eine bildschirmfüllende Anzeige, wenn der Nutzer sie über ihr Symbol öffnet, es sei denn, er hat den Kauf „Werbung entfernen“ getätigt oder hatte die App bereits installiert, als sie kostenpflichtig war. In diesen beiden Fällen fordert die App keine Anzeigen an.

Die Anzeigen werden in der Version von Google Play und in der von ONE store von Google (AdMob) und in der Version von Huawei AppGallery von Huawei (Petal Ads) ausgeliefert. Dazu erhebt die in die App integrierte Werbekomponente des jeweiligen Unternehmens auf dem Gerät folgende Daten und übermittelt sie an dieses Unternehmen:

- **Google:** die IP-Adresse, aus der sich der ungefähre Standort ableiten lässt; die Werbe-ID von Android und andere Kennungen der App oder des Kontos; die Interaktionen mit der App und mit der Anzeige sowie Diagnose- und Leistungsinformationen.
- **Huawei:** die Werbe-ID des Geräts (OAID oder, wenn die Google-Dienste installiert sind, die von Google); Marke, Modell, System, Sprache und andere Merkmale des Geräts; die IP-Adresse, aus der sich der ungefähre Standort ableiten lässt, und andere Netzwerkdaten; die Interaktionen mit der Anzeige sowie die Namen und Kategorien der zuletzt verwendeten Anwendungen.

Die App stellt diesen Unternehmen keinerlei Inhalte des Nutzers zur Verfügung: weder die E-Mails noch deren Empfänger oder Anhänge, die Passwörter, die Daten des Computers oder die Herzfrequenz. Die App zeigt weder beim Bestätigen noch in den Warnhinweisen Werbung. Der Anbieter erhält nicht die Daten der einzelnen Nutzer, sondern ausschließlich zusammengefasste Statistiken und Einnahmen.

Gemäß Artikel 13 der Verordnung (EU) 2016/679 des Europäischen Parlaments und des Rates vom 27. April 2016 (Datenschutz-Grundverordnung) werden folgende Informationen bereitgestellt:

- **Zweck:** Anzeige von je nach Wahl des Nutzers personalisierter oder nicht personalisierter Werbung, Messung ihres Erfolgs und Betrugsprävention.
- **Rechtsgrundlage:** die Einwilligung des Nutzers (Artikel 6 Absatz 1 Buchstabe a der Datenschutz-Grundverordnung und Artikel 22 Absatz 2 des spanischen Gesetzes 34/2002 vom 11. Juli 2002 über Dienste der Informationsgesellschaft und den elektronischen Geschäftsverkehr), die die App in den Ländern, in denen das Gesetz dies verlangt, vor der ersten Anzeige einholt. Einige Werbeanbieter stützen sich für bestimmte Verwendungen zudem auf ihr eigenes berechtigtes Interesse (Artikel 6 Absatz 1 Buchstabe f derselben Verordnung); in der Einwilligungsabfrage von Google sind diese Verwendungen deaktiviert und werden nur aktiviert, wenn der Nutzer einwilligt oder sie in den Optionen aktiviert.
- **Widerruf der Einwilligung:** Der Nutzer kann seine Wahl jederzeit über die Schaltfläche „Datenschutz bei Werbung“ der App ändern, ohne dass dies die Rechtmäßigkeit der vorherigen Verarbeitung berührt. Er kann außerdem die Werbe-ID in den Einstellungen seines Geräts löschen oder zurücksetzen.
- **Empfänger:** Google Ireland Limited für Nutzer im Europäischen Wirtschaftsraum und in der Schweiz und Aspiegel SE, ein Unternehmen der Huawei-Gruppe, für Nutzer im Europäischen Wirtschaftsraum; in den übrigen Ländern das jeweils zuständige Unternehmen der betreffenden Gruppe. Ferner die in der Einwilligungsabfrage aufgeführten Werbeanbieter, die in den Versionen für Google Play und ONE store von Google ausgewählt werden. Sie alle verarbeiten die Daten als Verantwortliche nach ihren eigenen Datenschutzerklärungen: https://policies.google.com/technologies/partner-sites und https://consumer.huawei.com/en/privacy/privacy-policy/.
- **Speicherdauer:** die von dem jeweiligen Unternehmen festgelegte Frist. Huawei gibt für Nutzer außerhalb von Festlandchina eine Frist von einem Jahr an. Der Anbieter speichert diese Daten nicht.
- **Internationale Übermittlungen:** Google kann die Daten außerhalb des Europäischen Wirtschaftsraums verarbeiten, und zwar mit den Garantien, die es unter https://policies.google.com/privacy/frameworks beschreibt. Huawei erklärt, die Daten der Nutzer in Spanien und in den übrigen Ländern des Europäischen Wirtschaftsraums in Deutschland zu speichern (https://developer.huawei.com/consumer/en/doc/monetize/policy4-0000001146675575), und beschreibt unter https://consumer.huawei.com/en/privacy/privacy-policy/ die Garantien, die es bei Übermittlungen außerhalb dieses Raums anwendet.

Die auf GitHub und F-Droid vertriebene Version der App enthält weder Werbung noch Käufe noch die Komponenten dieser Unternehmen.

## 8. Kaufdaten

Der einmalige und optionale Kauf „Werbung entfernen“ erfolgt über einen der Stores, der die Zahlung nach seinen eigenen Bedingungen und seiner eigenen Datenschutzerklärung abwickelt. Der Anbieter erhält die Zahlungsdaten des Nutzers nicht. Zu jeder Bestellung stellt der jeweilige Store dem Anbieter begrenzte Daten zur Verfügung, etwa die Bestellnummer, das Datum, den Betrag und das Land des Käufers. Bei jedem Öffnen fragt die App beim Store ab, ob der Kauf im Konto des Nutzers verzeichnet ist, und speichert die Antwort auf dem Gerät. Dieser Abschnitt gilt auch für Bestellungen, die aufgegeben wurden, als die App kostenpflichtig war.

Gemäß Artikel 13 der Verordnung (EU) 2016/679 des Europäischen Parlaments und des Rates vom 27. April 2016 (Datenschutz-Grundverordnung) werden folgende Informationen bereitgestellt:

- **Zweck:** Abwicklung von Bestellungen und Erstattungen sowie Erfüllung der buchhalterischen und steuerlichen Pflichten des Anbieters.
- **Rechtsgrundlage:** die Erfüllung des Kaufvertrags (Artikel 6 Absatz 1 Buchstabe b der Datenschutz-Grundverordnung) und die Erfüllung der rechtlichen Verpflichtungen des Anbieters (Artikel 6 Absatz 1 Buchstabe c).
- **Speicherdauer:** die steuerrechtlich vorgeschriebene Frist; in der Regel vier Jahre (Artikel 66 des spanischen Allgemeinen Abgabengesetzes). Nach Ablauf dieser Frist werden die Daten gelöscht.
- **Empfänger:** Die Daten werden nicht an Dritte weitergegeben, sofern dies nicht gesetzlich vorgeschrieben ist.

## 9. Rechte des Nutzers

Der Nutzer kann die Rechte auf Auskunft, Berichtigung, Löschung, Einschränkung der Verarbeitung, Widerspruch und Datenübertragbarkeit gemäß den Artikeln 15 bis 22 der Datenschutz-Grundverordnung ausüben, indem er sich unter jotacomyn@gmail.com an den Anbieter wendet. Der Nutzer kann außerdem eine Beschwerde bei der spanischen Datenschutzbehörde (www.aepd.es) einreichen.

## 10. Kontakt

Anfragen zu dieser Datenschutzerklärung können unter jotacomyn@gmail.com an den Anbieter gerichtet oder durch Eröffnen eines Issues unter https://github.com/javimentallab/DeadManShot/issues gestellt werden.
