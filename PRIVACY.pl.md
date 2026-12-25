# Polityka prywatności — DeadManShot

*Ostatnia aktualizacja: 25 grudnia 2026 r.*

*[English](PRIVACY.md) · [Español](PRIVACY.es.md) · [Deutsch](PRIVACY.de.md) · [Français](PRIVACY.fr.md) · [Italiano](PRIVACY.it.md) · [Nederlands](PRIVACY.nl.md) · [Polski](PRIVACY.pl.md) · [Português](PRIVACY.pt.md) · [Русский](PRIVACY.ru.md) · [Українська](PRIVACY.uk.md) · [简体中文](PRIVACY.zh-CN.md) · [日本語](PRIVACY.ja.md) · [한국어](PRIVACY.ko.md) · [ไทย](PRIVACY.th.md) · [हिन्दी](PRIVACY.hi.md) · [Català](PRIVACY.ca.md) · [Galego](PRIVACY.gl.md) · [Euskara](PRIVACY.eu.md)*

## 1. Administrator danych

Wydawcą aplikacji DeadManShot („Aplikacja”) w Google Play, Huawei AppGallery i ONE store (łącznie „Sklepy”) jest Javier Comyn Pérez, adres: calle Olivos, número 36, 28670 Villaviciosa de Odón, Madrid, España („Dostawca”), działający pod nazwą dewelopera javimentallab. Dostawca jest administratorem danych osobowych, o których mowa w punktach 7 i 8, a Użytkownik może skontaktować się z Dostawcą pod adresem jotacomyn@gmail.com.

## 2. Przetwarzanie danych osobowych w Aplikacji

Funkcje Aplikacji nie wysyłają żadnych danych do Dostawcy ani na żaden jego serwer. Aplikacja nie posiada kont użytkowników ani własnych narzędzi analitycznych. Wyświetlane w niej reklamy i zakup, który je usuwa, opisano w punktach 7 i 8.

## 3. Dane przekazywane przez Aplikację i ich odbiorcy

Poza reklamami i zakupem Aplikacja łączy się wyłącznie z serwerami skonfigurowanymi przez Użytkownika i wyłącznie w celu wykonania działań skonfigurowanych przez Użytkownika:

- **Serwer poczty Użytkownika (SMTP):** w celu wysłania wiadomości e-mail napisanej przez Użytkownika, wraz z załącznikami, do wybranych przez niego odbiorców, gdy upłynie termin lub gdy Użytkownik wyśle test. Połączenie jest zawsze szyfrowane (TLS), a certyfikat serwera jest sprawdzany.
- **Komputer Użytkownika:** za pomocą Wake on LAN i SSH, w celu wykonania działań włączonych przez Użytkownika: jego własnego polecenia, zniszczenia klucza, zniszczenia folderu i wyłączenia komputera.

Aplikacja nie wybiera tych serwerów, których operatorzy przetwarzają dane na podstawie własnych warunków. Odbiorcy wiadomości e-mail otrzymują to, co Użytkownik napisał i załączył. Dostawca nie uzyskuje dostępu do tych danych ani nie uczestniczy w ich przetwarzaniu.

## 4. Tętno

Jeżeli Użytkownik włączy funkcję *Tętno*, Aplikacja odczytuje ostatnie pomiary tętna z eksportu bazy danych aplikacji Gadgetbridge wybranego przez Użytkownika. Pomiary są odczytywane na samym urządzeniu, nie są nigdzie wysyłane, a przechowywane są wyłącznie ostatnia wartość i jej godzina, aby można je było wyświetlić Użytkownikowi. Dostawca nie uzyskuje dostępu do tych danych.

## 5. Dane przechowywane na urządzeniu

Aplikacja przechowuje w prywatnej pamięci urządzenia: ustawienia terminu; wiadomość e-mail (odbiorców, temat, tekst i listę załączonych plików); konto nadawcze; wynik ostatniej wysyłki wraz z jej datą, rodzajem (test lub wiadomość e-mail z ostrzeżeniem), informacją, czy zakończyła się powodzeniem, a w przeciwnym razie przyczyną błędu; dane komputera (adresy, ścieżki, polecenie i użytkownika SSH); odcisk cyfrowy serwera SSH; ostatni pomiar tętna oraz informację, czy Użytkownikowi mają być wyświetlane reklamy, jego wybór dotyczący reklam i dane, których komponenty reklamowe i zakupowe potrzebują do działania. Hasła do poczty i SSH są przechowywane w postaci zaszyfrowanej kluczem, który nigdy nie opuszcza Android Keystore. Załączone pliki nie są kopiowane: Aplikacja zachowuje wyłącznie uprawnienie do ich odczytu w miejscu, w którym się znajdują. Kopia zapasowa Aplikacji jest wyłączona i nie zostanie włączona, w związku z czym żadne z tych danych nie opuszczają urządzenia w kopiach zapasowych systemu Android. Odinstalowanie Aplikacji powoduje usunięcie ich wszystkich.

## 6. Uprawnienia

Aplikacja prosi Użytkownika o uprawnienie do powiadomień, począwszy od systemu Android 13, na potrzeby przypomnień, alarmów i wyników, oraz o uprawnienie do dokładnych alarmów („Alarmy i przypomnienia”), aby termin był dotrzymany punktualnie. Pozostałe uprawnienia używane przez Aplikację są przyznawane podczas jej instalacji i wymienione na jej stronie w każdym ze Sklepów.

## 7. Reklamy

Aplikacja jest bezpłatna i finansowana z reklam. Wyświetla reklamę pełnoekranową, gdy Użytkownik otwiera ją za pomocą jej ikony, chyba że dokonał zakupu „Usuń reklamy” lub miał zainstalowaną Aplikację, gdy była płatna. W tych dwóch przypadkach Aplikacja nie żąda reklam.

Reklamy dostarcza Google (AdMob) w wersji z Google Play i w wersji z ONE store oraz Huawei (Petal Ads) w wersji z Huawei AppGallery. W tym celu komponent reklamowy każdej z tych firm, zintegrowany z Aplikacją, zbiera z urządzenia i wysyła do danej firmy następujące dane:

- **Google:** adres IP, na podstawie którego można oszacować przybliżoną lokalizację; identyfikator reklamowy Androida i inne identyfikatory aplikacji lub konta; interakcje z Aplikacją i z reklamą oraz informacje diagnostyczne i dotyczące wydajności.
- **Huawei:** identyfikator reklamowy urządzenia (OAID lub, jeżeli zainstalowane są usługi Google, identyfikator Google); markę, model, system, język i inne cechy urządzenia; adres IP, na podstawie którego można oszacować przybliżoną lokalizację, i inne dane sieciowe; interakcje z reklamą oraz nazwy i kategorie ostatnio używanych aplikacji.

Aplikacja nie udostępnia tym firmom żadnych treści Użytkownika: ani wiadomości e-mail, ani ich odbiorców lub załączników, ani haseł, ani danych komputera, ani tętna. Aplikacja nie wyświetla reklam przy potwierdzaniu ani w ostrzeżeniach. Dostawca nie otrzymuje danych poszczególnych Użytkowników, lecz wyłącznie zbiorcze statystyki i przychody.

Zgodnie z art. 13 rozporządzenia Parlamentu Europejskiego i Rady (UE) 2016/679 z dnia 27 kwietnia 2016 r. (ogólne rozporządzenie o ochronie danych) podaje się następujące informacje:

- **Cel:** wyświetlanie reklam, spersonalizowanych lub nie, zależnie od wyboru Użytkownika, pomiar ich wyników i zapobieganie oszustwom.
- **Podstawa prawna:** zgoda Użytkownika (art. 6 ust. 1 lit. a) ogólnego rozporządzenia o ochronie danych oraz art. 22 ust. 2 hiszpańskiej ustawy 34/2002 z dnia 11 lipca 2002 r. o usługach społeczeństwa informacyjnego i handlu elektronicznym), o którą Aplikacja prosi przed wyświetleniem pierwszej reklamy w krajach, w których wymaga tego prawo. Niektórzy dostawcy reklam powołują się ponadto, w odniesieniu do określonych zastosowań, na własny prawnie uzasadniony interes (art. 6 ust. 1 lit. f) tego samego rozporządzenia); w prośbie o zgodę Google zastosowania te są wyłączone i zostają włączone tylko wtedy, gdy Użytkownik wyrazi zgodę lub włączy je w opcjach.
- **Wycofanie zgody:** Użytkownik może w każdej chwili zmienić swój wybór za pomocą przycisku „Prywatność reklam” w Aplikacji, bez wpływu na zgodność z prawem wcześniejszego przetwarzania. Może również usunąć lub zresetować identyfikator reklamowy w ustawieniach swojego urządzenia.
- **Odbiorcy:** Google Ireland Limited w przypadku użytkowników z Europejskiego Obszaru Gospodarczego i Szwajcarii oraz Aspiegel SE, spółka z grupy Huawei, w przypadku użytkowników z Europejskiego Obszaru Gospodarczego; w pozostałych krajach właściwa spółka każdej z grup. Także dostawcy reklam wymienieni w prośbie o zgodę, wybrani przez Google w wersjach z Google Play i ONE store. Wszyscy oni przetwarzają dane jako administratorzy, zgodnie z własnymi politykami: https://policies.google.com/technologies/partner-sites i https://consumer.huawei.com/en/privacy/privacy-policy/.
- **Okres przechowywania:** okres ustalony przez każdą z tych firm. Huawei deklaruje okres jednego roku w przypadku użytkowników spoza Chin kontynentalnych. Dostawca nie przechowuje tych danych.
- **Przekazywanie międzynarodowe:** Google może przetwarzać dane poza Europejskim Obszarem Gospodarczym, z zastosowaniem zabezpieczeń opisanych na stronie https://policies.google.com/privacy/frameworks. Huawei oświadcza, że przechowuje w Niemczech dane użytkowników z Hiszpanii i z pozostałych krajów Europejskiego Obszaru Gospodarczego (https://developer.huawei.com/consumer/en/doc/monetize/policy4-0000001146675575), oraz opisuje na stronie https://consumer.huawei.com/en/privacy/privacy-policy/ zabezpieczenia stosowane przy przekazywaniu danych poza ten Obszar.

Wersja Aplikacji rozpowszechniana w GitHub i F-Droid nie zawiera reklam ani zakupów, ani komponentów tych firm.

## 8. Dane dotyczące zakupu

Zakupu „Usuń reklamy”, jednorazowego i opcjonalnego, dokonuje się za pośrednictwem jednego ze Sklepów, który obsługuje płatność na podstawie własnych warunków i własnej polityki prywatności. Dostawca nie otrzymuje danych płatniczych Użytkownika. W odniesieniu do każdego zamówienia właściwy Sklep przekazuje Dostawcy ograniczony zakres danych, takich jak numer zamówienia, data, kwota i kraj nabywcy. Przy każdym otwarciu Aplikacja sprawdza w Sklepie, czy zakup jest odnotowany na koncie Użytkownika, i zapisuje odpowiedź na urządzeniu. Niniejszy punkt ma zastosowanie również do zamówień złożonych, gdy Aplikacja była płatna.

Zgodnie z art. 13 rozporządzenia Parlamentu Europejskiego i Rady (UE) 2016/679 z dnia 27 kwietnia 2016 r. (ogólne rozporządzenie o ochronie danych) podaje się następujące informacje:

- **Cel:** obsługa zamówień i zwrotów oraz wypełnianie obowiązków księgowych i podatkowych Dostawcy.
- **Podstawa prawna:** wykonanie umowy zakupu (art. 6 ust. 1 lit. b) ogólnego rozporządzenia o ochronie danych) oraz wypełnienie obowiązków prawnych ciążących na Dostawcy (art. 6 ust. 1 lit. c)).
- **Okres przechowywania:** okres wymagany przepisami prawa podatkowego, co do zasady cztery lata (art. 66 hiszpańskiej ogólnej ustawy podatkowej). Po upływie tego okresu dane są usuwane.
- **Odbiorcy:** dane nie są ujawniane podmiotom trzecim, z wyjątkiem przypadków wymaganych przez prawo.

## 9. Prawa Użytkownika

Użytkownik może wykonywać prawa dostępu, sprostowania, usunięcia, ograniczenia przetwarzania, sprzeciwu i przenoszenia danych, na podstawie art. 15–22 ogólnego rozporządzenia o ochronie danych, kontaktując się z Dostawcą pod adresem jotacomyn@gmail.com. Użytkownik może również wnieść skargę do Hiszpańskiej Agencji Ochrony Danych (www.aepd.es).

## 10. Kontakt

Zapytania dotyczące niniejszej polityki można kierować do Dostawcy pod adresem jotacomyn@gmail.com lub poprzez utworzenie zgłoszenia na stronie https://github.com/javimentallab/DeadManShot/issues.
