                    <<interface>>
                     Beobachter
                  + aktualisieren()

                           ▲
                           │
                           │
                     Anzeige
          + setText(String)
          + aktualisieren(int)

                           ▲
                           │ beobachtet
                           │
                 0..*      │
Wertebasis ----------------+
---------------------------
- wert : int
- beobachter : List<Beobachter>

+ getWert()
+ setWert(int)
+ einsHoch()
+ einsRunter()
+ beobachterAnmelden()
+ beobachterAbmelden()

        ▲
        │ benutzt
        │
  Bedienfeld
---------------------------
- wertebasis : Wertebasis

+ verarbeitePlusAktion()
+ verarbeiteMinusAktion()

        ▲
        │ erstellt
        │
AnzeigeAnwendung
---------------------------
+ main()
+ zaehleWertebasisHoch()