# Privacy policy — DeadManShot

*Last updated: 27 December 2026*

*[English](PRIVACY.md) · [Español](PRIVACY.es.md) · [Deutsch](PRIVACY.de.md) · [Français](PRIVACY.fr.md) · [Italiano](PRIVACY.it.md) · [Nederlands](PRIVACY.nl.md) · [Polski](PRIVACY.pl.md) · [Português](PRIVACY.pt.md) · [Русский](PRIVACY.ru.md) · [Українська](PRIVACY.uk.md) · [简体中文](PRIVACY.zh-CN.md) · [日本語](PRIVACY.ja.md) · [한국어](PRIVACY.ko.md) · [ไทย](PRIVACY.th.md) · [हिन्दी](PRIVACY.hi.md) · [Català](PRIVACY.ca.md) · [Galego](PRIVACY.gl.md) · [Euskara](PRIVACY.eu.md)*

## 1. Data controller

The DeadManShot application (the "App") is published on Google Play, Huawei AppGallery and ONE store (collectively, the "Stores") by Javier Comyn Pérez, with address at calle Olivos, número 36, 28670 Villaviciosa de Odón, Madrid, España (the "Provider"), under the developer name javimentallab. The Provider is the controller of the personal data referred to in sections 7 and 8, and the User may contact the Provider at jotacomyn@gmail.com.

## 2. Processing of personal data in the App

The functions of the App send no data to the Provider or to any server of the Provider. The App has no user accounts or analytics tools of its own. The advertising it displays and the purchase that removes it are described in sections 7 and 8.

## 3. Data transmitted by the App and their recipients

Apart from advertising and the purchase, the App connects only to the servers that the User configures, and only to carry out the actions that the User configures:

- **The User's mail server (SMTP):** to send the email written by the User, with its attachments, to the recipients chosen by the User, when the deadline expires or when the User sends a test. The connection is always encrypted (TLS) and the server's certificate is checked.
- **The User's computer:** by Wake on LAN and SSH, to run the actions that the User has enabled: the User's own command, destroying a key, destroying a folder and shutting the computer down.

The App does not choose these servers, whose operators process the data under their own terms. The recipients of the email receive what the User has written and attached. The Provider has no access to these data and takes no part in their processing.

## 4. Heart rate

If the User enables the *Pulse* function, the App reads the latest heart-rate readings from the database export of the Gadgetbridge application chosen by the User. The readings are read on the device itself, are not sent anywhere, and only the latest value and its time are kept, to show them to the User. The Provider has no access to these data.

## 5. Data stored on the device

The App stores in the device's private storage: the deadline settings; the email (recipients, subject, text and the list of attached files); the sending account; the result of the last send, with its date, its type (test or alert email), whether it succeeded and, if not, the reason for the error; the computer details (addresses, paths, command and SSH user); the fingerprint of the SSH server; the latest heart-rate reading; and whether ads are to be shown to the User, the User's choice regarding advertising and the data that the advertising and purchase components need in order to work. The mail and SSH passwords are stored encrypted with a key that never leaves the Android Keystore. Attached files are not copied: the App only keeps permission to read them where they are. The App's backup is disabled and will not be enabled, so none of these data leave the device in Android backups. Uninstalling the App deletes them all.

## 6. Permissions

The App asks the User for the notifications permission, from Android 13 onwards, for reminders, alarms and results, and for the exact alarms permission ("Alarms & reminders"), so that the deadline is kept on time. The other permissions used by the App are granted when it is installed and are listed on its page in each of the Stores.

## 7. Advertising

The App is free of charge and is funded by advertising. It displays a full-screen ad when the User opens it from its icon, unless the User has made the "Remove ads" purchase or had the App installed when it was a paid app. In those two cases, the App does not request ads.

The ads are served by Google (AdMob) in the Google Play and ONE store versions, and by Huawei (Petal Ads) in the Huawei AppGallery version. To that end, the advertising component of each of these companies, which is integrated in the App, collects the following data from the device and sends them to that company:

- **Google:** the IP address, from which the approximate location can be estimated; the Android advertising identifier and other app or account identifiers; interactions with the App and with the ad; and diagnostic and performance information.
- **Huawei:** the advertising identifier of the device (OAID or, if Google services are installed, that of Google); the make, model, system, language and other characteristics of the device; the IP address, from which the approximate location can be estimated, and other network data; interactions with the ad; and the names and categories of recently used applications.

The App does not provide these companies with any of the User's content: neither the emails, nor their recipients or attachments, nor the passwords, nor the computer details, nor the heart rate. The App does not display ads when the User confirms or in its alerts. The Provider does not receive the data of individual Users, but only aggregate statistics and revenue.

As required by Article 13 of Regulation (EU) 2016/679 of the European Parliament and of the Council of 27 April 2016 (General Data Protection Regulation), the following information is provided:

- **Purpose:** to display ads, personalised or not according to the User's choice, to measure their performance and to prevent fraud.
- **Legal basis:** the User's consent (Article 6(1)(a) of the General Data Protection Regulation and Article 22(2) of Spanish Law 34/2002 of 11 July 2002 on information society services and electronic commerce), which the App requests before displaying the first ad in the countries where the law so requires. Some advertising providers also rely, for certain uses, on their own legitimate interests (Article 6(1)(f) of the same Regulation); in Google's consent request, those uses are switched off and are activated only if the User consents or switches them on in the options.
- **Withdrawal of consent:** the User may change their choice at any time with the "Ad privacy choices" button in the App, without affecting the lawfulness of prior processing. The User may also delete or reset the advertising identifier in the device's settings.
- **Recipients:** Google Ireland Limited, for users in the European Economic Area and Switzerland, and Aspiegel SE, a company of the Huawei group, for users in the European Economic Area; in other countries, the relevant company of each group. Also the advertising providers listed in the consent request, chosen by Google in the Google Play and ONE store versions. All of them process the data as controllers, under their own policies: https://policies.google.com/technologies/partner-sites and https://consumer.huawei.com/en/privacy/privacy-policy/.
- **Retention period:** the period set by each of these companies. Huawei states a period of one year for users outside mainland China. The Provider does not retain these data.
- **International transfers:** Google may process the data outside the European Economic Area, with the safeguards that it describes at https://policies.google.com/privacy/frameworks. Huawei states that it stores in Germany the data of users in Spain and in the other countries of the European Economic Area (https://developer.huawei.com/consumer/en/doc/monetize/policy4-0000001146675575), and describes at https://consumer.huawei.com/en/privacy/privacy-policy/ the safeguards that it applies to transfers outside that Area.

The version of the App distributed on GitHub and F-Droid contains no advertising or purchases, nor the components of these companies.

## 8. Purchase data

The "Remove ads" purchase, which is one-off and optional, is made through one of the Stores, which handles the payment under its own terms and privacy policy. The Provider does not receive the User's payment details. For each order, the relevant Store provides the Provider with limited data, such as the order number, the date, the amount and the buyer's country. Each time it is opened, the App asks the Store whether the purchase is recorded in the User's account and stores the answer on the device. This section also applies to orders placed when the App was a paid app.

As required by Article 13 of Regulation (EU) 2016/679 of the European Parliament and of the Council of 27 April 2016 (General Data Protection Regulation), the following information is provided:

- **Purpose:** to manage orders and refunds and to comply with the Provider's accounting and tax obligations.
- **Legal basis:** the performance of the purchase contract (Article 6(1)(b) of the General Data Protection Regulation) and compliance with the Provider's legal obligations (Article 6(1)(c)).
- **Retention period:** the period required by tax law; as a general rule, four years (Article 66 of the Spanish General Taxation Act). After that period, the data are deleted.
- **Recipients:** the data are not disclosed to third parties, except where required by law.

## 9. User's rights

The User may exercise the rights of access, rectification, erasure, restriction of processing, objection and portability, under Articles 15 to 22 of the General Data Protection Regulation, by contacting the Provider at jotacomyn@gmail.com. The User may also lodge a complaint with the Spanish Data Protection Agency (www.aepd.es).

## 10. Contact

Enquiries about this policy may be addressed to the Provider at jotacomyn@gmail.com or by opening an issue at https://github.com/javimentallab/DeadManShot/issues.
