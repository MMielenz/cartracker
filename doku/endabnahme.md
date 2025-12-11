Endabnahme
==========

1. App-Start / Einstieg:

- App-Icon für bessere Wiedererkennbarkeit.
- Splash-Screen mit automatischem Login, wenn der User bereits angemeldet ist.
- Falls kein Auto-Login: Anmelde-/Registrierungsseite erscheint.


2. Anmeldung & Registrierung:

- Login:
  - Eingabe von E-Mail und Passwort.
  - Automatisches Wechseln ins Passwortfeld nach Eingabe der E-Mail.
  - Mindestanforderungen für E-Mail.
  - Fehlermeldung bei falschem Passwort.

- Registrierung:
  - Eingabe von E-Mail und Passwort (2-fach) (Jeweils mit Mindesanforderungen).
  - Erfolgreiche Registrierung öffnet die App.

- Zurücksetzen des Passworts:
  - User erhält Einmal-Passwort per Mail.
  - Danach Weiterleitung auf Seite zum Festlegen eines neuen Passworts.

3. Hauptnavigation:

- Tankbeleg
- Statistiken
- Einstellungen

4. Tankbeleg-Erfassung:

- Anzeige Eingabefelder:
  - Auto (über eine ChoiceBox)
  - Datum (aktuelles Datum, DatePicker)
  - Kosten (Kommazahl)
  - Menge (Kommazahl)
  - Kilometerstand (Ganze Zahl)
  - Checkbox: vollgetankt ja/nein.
- Hinzufügen-Button sendet Datensatz an API und setzt alle Felder zurück und gibt eine Rückmeldung.

5. Statistiken:
- Anzeige aller Tankbelege des Users.
- Filtermöglichkeit über ChoiceBox nach Fahrzeug.


6. Einstellungen:
- Anzeige der vorhandenen Autos eines Users.
- Möglichkeit, neue Autos zu erfassen.
- Abmelden
