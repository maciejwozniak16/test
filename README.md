# Kompletacja – aplikacja na Androida

Aplikacja działa bez internetu. Cały program jest w pliku `app/src/main/assets/index.html`,
czyli tym samym, który otwierasz w przeglądarce na komputerze. Aplikacja wyświetla go
w oknie Androida i dodaje do niego trzy rzeczy:

- dostęp do aparatu (do skanowania kodów),
- zapis kopii danych do pliku (Ustawienia → Eksportuj),
- przycisk Wstecz, który zamyka aparat albo panel regału.

Wymagania: Android 8.0 lub nowszy.

## Sposób 1: Android Studio (na komputerze)

1. Zainstaluj Android Studio: https://developer.android.com/studio
2. Rozpakuj ten folder i otwórz go w Android Studio (File → Open → folder `Kompletacja`).
3. Poczekaj, aż Android Studio pobierze potrzebne składniki (pasek na dole ekranu).
   Jeśli zaproponuje aktualizację wersji Gradle lub wtyczki Androida, możesz się zgodzić.
4. Wybierz **Build → Build App Bundle(s) / APK(s) → Build APK(s)**.
5. Gotowy plik znajdziesz w `app/build/outputs/apk/debug/app-debug.apk`
   (Android Studio pokaże link „locate”).
6. Skopiuj plik na telefon i otwórz go. Telefon poprosi o zgodę
   na instalację z nieznanego źródła – zezwól dla aplikacji, którą otwierasz plik.

Możesz też podłączyć telefon kablem USB (z włączonym debugowaniem USB) i kliknąć ▶ Run.

## Sposób 2: GitHub (bez instalowania niczego)

1. Załóż prywatne repozytorium na GitHubie i wgraj do niego zawartość tego folderu
   (razem z ukrytym katalogiem `.github`).
2. Wejdź w zakładkę **Actions** – budowanie uruchomi się samo (ok. 3–5 minut).
3. Po zakończeniu otwórz przebieg i pobierz plik **Kompletacja-apk** (zip z plikiem APK).

## Aktualizacja programu

Gdy zmienisz program, podmień plik `app/src/main/assets/index.html`, zwiększ
`versionCode` w `app/build.gradle.kts` o 1 i zbuduj APK jeszcze raz.
Zainstaluj go na stary – dane w telefonie zostaną.

Uwaga: odinstalowanie aplikacji usuwa dane z telefonu. Przed tym zrób eksport
w zakładce Ustawienia.
