import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//======================================= HAUPTKLASSE: TEXTVENTURE =================================================
public class TextVentureEinsNullEins {
    private static Scanner scanner = new Scanner(System.in);
    private static Spieler spieler;
    private static Map<String, Raum> raeume = new HashMap<>();

    public static void main(String[] args) {
        zeigeIntro();

        //Spielername einmalig abfragen
        System.out.println("Wie ist dein Name, Überlebender? ");
        String name = scanner.nextLine();

        System.out.println("Willkommen " + name + ". Möge das Glück mit dir sein...");

        boolean erneutSpielen = true;

        //äußere Schleife für mehrere Spieldurchläufe
        while (erneutSpielen) {
            spielStarten(name);

            System.out.println("""
                    ========================================
                    Was möchtest du tun?
                    1 - Neues Spiel starten
                    2 - Spiel beenden
                    ========================================
                    Deine Wahl:""");
            String wahl = scanner.nextLine();
            if (wahl.equals("1")) {
                System.out.println("Ein neues Abenteuer beginnt...");
            } else {
                erneutSpielen = false;
                System.out.println("Danke für's Spielen! Bis zum nächsten Mal.");
            }
        }
        scanner.close();
    }


    //======================================= SPIEL STARTEN ====================================================
    private static void spielStarten(String name) {
        //Spieler für jeden Spieldurchlauf neu erstellen
        spieler = new Spieler(name);
        //Räume zurücksetzen und neu initialisieren
        raeume.clear();
        raeumeInitialisieren();
        boolean spielLaeuft = true;

        //Hauptschleife des Spiels
        while (spielLaeuft) {
            Raum aktuellerRaum = raeume.get(spieler.getAktuellerRaum());
            aktuellerRaum.anzeigenMitMenue();

            int wahl = scanner.nextInt();
            scanner.nextLine(); //Buffer leeren

            //Prüfen, ob es ein Ausgang ist
            if (aktuellerRaum.istAusgang(wahl)) {
                String neuerRaum = aktuellerRaum.getZielraum(wahl);
                spieler.setAktuellerRaum(neuerRaum);
                System.out.println("Du bewegst dich weiter...");
            }
            //Prüfen, ob es eine gültige Aktion ist
            else if (wahl == 8 || wahl == 9 || aktuellerRaum.getAktionen().containsKey(wahl)) {
                boolean beenden = aktionAusfuehren(aktuellerRaum.getId(), wahl);
                if (beenden) {
                    spielLaeuft = false;
                }
            } else {
                System.out.println("Ungültige Eingabe! Bitte wähle eine der angezeigten Optionen.");
            }
        }
    }

//======================================= RÄUME INITIALISIEREN =================================================
private static void raeumeInitialisieren() {
    //Raum 1: Ruinen der Stadt (Startpunkt)
    Raum ruinen = new Raum("ruinen", "=== Ruinen der Stadt ===",
            "Du stehst zwischen Ruinen einer einst großen Stadt. Dein Wasser wird knapp.\n" +
            "In der Ferne siehst du Rauch aufsteigen - andere Überlebende? Oder Gefahr?\n" +
            "Du könntest auch in einem nahegelegenen Supermarkt nach Vorräten suchen...");
    ruinen.aktionHinzufuegen(1, "Umgebung durchsuchen");
    ruinen.ausgangHinzufuegen(2, "Zum Rauch gehen", "lagerfeuer");
    ruinen.ausgangHinzufuegen(3, "Supermarkt durchsuchen", "supermarkt");
    ruinen.ausgangHinzufuegen(4, "Weiter die Straße entlang gehen", "strasse");
    raeume.put("ruinen", ruinen);

    //Raum 2: Lagerfeuer
    Raum lagerfeuer = new Raum("lagerfeuer", "====== Lagerfeuer ======",
            "Vorsichtig näherst du dich der Rauchsäule. Zwischen eingestürzten Gebäuden\n" +
                    "entdeckst du ein Lagerfeuer. Drei vermummte Gestalten sitzen darum herum.\n" +
                    "Eine dreht sich zu dir um - ihre Hand wandert langsam zu einer Waffe.");
    lagerfeuer.ausgangHinzufuegen(3, "Umdrehen & zurück zu den Ruinen", "ruinen");
    lagerfeuer.aktionHinzufuegen(1, "Hände heben & friedlich nähern");
    lagerfeuer.aktionHinzufuegen(2, "Schnell in Deckung gehen & beobachten");
    raeume.put("lagerfeuer", lagerfeuer);

    //Raum 3: Supermarkt
    Raum supermarkt = new Raum("supermarkt", " Verlassener Supermarkt ",
            "Der verlassene Supermarkt liegt düster vor dir. Zerbrochenes Glas bedeckt\n" +
                    "den Boden. Der Supermarkt wurde schon geplündert - Regale umgeworfen,\n" +
                    "Waren verstreut... Plötzlich hörst du ein Geräusch aus dem hinteren Teil\n" +
                    "des Ladens. Etwas bewegt sich dort...");
    supermarkt.ausgangHinzufuegen(4, "Zurück zu den Ruinen", "ruinen");
    supermarkt.aktionHinzufuegen(1, "Laut rufen 'Ist da jemand?'");
    supermarkt.aktionHinzufuegen(2, "Leise zum Geräusch schleichen");
    supermarkt.aktionHinzufuegen(3, "Schnell die vorderen Regale durchsuchen");
    raeume.put("supermarkt", supermarkt);

    //Raum 4: Bunker
    Raum bunker = new Raum("bunker", "== Versteckter Bunker ==",
            "Der Bunker ist dunkel und kühl. An den Wänden hängen alte Vorratskisten.");
    bunker.ausgangHinzufuegen(3, "Bunker verlassen", "ruinen");
    bunker.aktionHinzufuegen(1, "Vorratskisten durchsuchen");
    bunker.aktionHinzufuegen(2, "Generatorraum durchsuchen");
    raeume.put("bunker", bunker);

    //Raum 5: Krankenhaus
    Raum krankenhaus =  new Raum("krankenhaus", "==== Altes Krankenhaus =",
            "Du stehst vor einem verfallenen Krankenhaus. Die Fenster sind zerbrochen, und\n" +
                    "Ranken wachsen an den Wänden hoch. Ein rostiges Schild zeigt zur Notaufnahme.\n" +
                    "Vielleicht findest du hier Medikamente oder Verbandsmaterial?");
    krankenhaus.ausgangHinzufuegen(3, "Zurück zur Straße", "strasse");
    krankenhaus.aktionHinzufuegen(1, "Notaufnahme durchsuchen");
    krankenhaus.aktionHinzufuegen(2, "Apotheke untersuchen");
    raeume.put("krankenhaus", krankenhaus);

    //Raum 6: Tankstelle
    Raum tankstelle = new Raum("tankstelle", "= Verlassene Tankstelle ",
            "Eine alte Tankstelle an der Straßenecke. Die Zapfsäulen sind verrostet und\n" +
                    "leer. Das kleine Shop-Gebäude steht noch, die Tür hängt schief in den Angeln.\n" +
                    "Vielleicht gibt es noch etwas Nützliches im Lagerraum?");
    tankstelle.ausgangHinzufuegen(4,"Zurück zur Straße", "strasse");
    tankstelle.aktionHinzufuegen(1, "Lagerraum durchsuchen");
    tankstelle.aktionHinzufuegen(2, "Werkstatt untersuchen");
    tankstelle.aktionHinzufuegen(3, "Auto-Wrack untersuchen");
    raeume.put("tankstelle", tankstelle);

    //Raum 7: Verlassene Schule
    Raum schule = new Raum("schule", "=== Alte Grundschule ===",
            "Ein dreistöckiges Schulgebäude, überwuchert von Pflanzen. Durch zerbrochene\n" +
                    "Fenster siehst du umgestürzte Tische und Stühle. An der Wand hängt noch eine\n"+
                    "verblasste Weltkarte. Der Pausenhof ist mit Schutt übersät.");
    schule.ausgangHinzufuegen(4, "Zurück zur Straße", "strasse");
    schule.aktionHinzufuegen(1, "Klassenzimmer durchsuchen");
    schule.aktionHinzufuegen(2, "Zur Cafeteria gehen");
    schule.aktionHinzufuegen(3, "Sporthalle untersuchen");
    raeume.put("schule", schule);

    //Raum 8: Straße entlang
    Raum strasse = new Raum("strasse", "== Verlassene Straßen ==",
            "Ein verfallenes Haus reiht sich an das Nächste. Nur hier und da sieht es aus,\n" +
                    "als könne man eines betreten. Die alte Grundschule befindet sich zu deiner\n" +
                    "Rechten. An der Ecke könntest du auch die verlassene Tankstelle durchsuchen.\n" +
                    "In der Ferne siehst du ein großes Gebäude... Es muss ein Krankenhaus sein...");
    strasse.ausgangHinzufuegen(4, "Zurück zu den Ruinen", "ruinen");
    strasse.ausgangHinzufuegen(1, "Zur alten Grundschule gehen", "schule");
    strasse.ausgangHinzufuegen(2, "Die Tankstelle aufsuchen", "tankstelle");
    strasse.ausgangHinzufuegen(3, "Zum Krankenhaus gehen", "krankenhaus");
    raeume.put("strasse", strasse);


}
//ruinen.ausgangHinzufuegen(4, "Versteckter Bunker", "bunker");

//Raum hinzufügen
//Raum neuerRaum = new Raum("id", "Name", "Beschreibung");
//neuerRaum.ausgangHinzufuegen(1, "Wohin gehen", "zielraum");
//neuerRaum.aktionHinzufuegen(2, "Etwas tun");
//raeume.put("id", neuerRaum);
//========================================= AKTION AUSFÜHREN ==================================================
private static boolean aktionAusfuehren(String raumId, int wahl) {

    //Universelle Aktionen (für alle Räume)
    if (wahl == 8) {
        spieler.statusAnzeigen();
        return false;
    }
    else if (wahl == 9) {
        System.out.println("*** Danke fürs Spielen, " + spieler.getName() + "! Bis zum nächsten Mal! ***");
        return true; //Spiel beenden
    }
    //Raum-Spezifische Aktionen
    switch (raumId) {
        case "ruinen":
            switch (wahl) {
                case 1: //Umgebung durchsuchen
                    bunkerEntdecken();
                    break;
            }
            break;

        case "lagerfeuer":
            switch (wahl) {
                case 1: //Friedlich nähern
                    return begegnungMitGruppe();
                case 2: //In Deckung gehen
                    inDeckungGehen();
                    break;
                case 3: //Zurückziehen
                    zurueckZiehen();
                    spieler.setAktuellerRaum("ruinen");
                    break;
            }
            break;

        case "supermarkt":
            switch (wahl) {
                case 1: //Laut rufen
                    hundeAngriff();
                    break;
                case 2: //Schleichen
                    verletzterMann();
                    break;
                case 3: //Regale durchsuchen
                    regaleUntersuchen();
                    break;
            }
            break;

        case "bunker":
            switch (wahl) {
                case 1: //Vorratskisten durchsuchen
                    Raum bunker = raeume.get("bunker");
                    if (!bunker.wurdeAktionAbgeschlossen(1)) {

                        System.out.println("""
                                Du öffnest die staubigen Kisten...
                                Jackpot! Konserven und Wasserflaschen!
                                """);
                        spieler.getInventar().essenHinzufuegen(3);
                        spieler.getInventar().wasserHinzufuegen(2);
                        bunker.aktionAbschliessen(1);
                    } else {
                        System.out.println("""
                                Du untersuchst die Vorratskisten erneut...
                                Aber du hast bereits alles Brauchbare mitgenommen.""");
                    }
                    break;
                case 2: //Generator untersuchen
                    System.out.println("""
                            Der Generator ist alt, aber du könntest ihn reparieren...
                            Du brauchst Werkzeug und Ersatzteile.""");
                    break;
            }
            break;

        case "krankenhaus":
            Raum krankenhaus = raeume.get("krankenhaus");
            switch (wahl) {
            case 1: //Notaufnahme durchsuchen
                if (!krankenhaus.wurdeAktionAbgeschlossen(1)) {
                    System.out.println("""
                        Du durchsuchst die Notaufnahme...
                        Zwischen umgestürzten Liegen findest du einen Erste-Hilfe-Kasten!
                        """);
                    spieler.heilen(20);
                    System.out.println("*** +20 HP (maximal 100 HP) ***");
                    krankenhaus.aktionAbschliessen(1);
                } else {
                    System.out.println("""
                            Du durchsuchst die Notaufnahme erneut.
                            Doch den einzigen brauchbaren Erste-Hilfe-Kasten
                            hast du bereits mitgenommen.""");
                }
                break;
            case 2: //Apotheke untersuchen
                if (!krankenhaus.wurdeAktionAbgeschlossen(2)) {
                    System.out.println("""
                        Die Apotheke wurde bereits geplündert...
                        Aber du findest noch einige Schmerztabletten in einem versteckten Fach.
                        """);
                    spieler.heilen(10);
                    System.out.println("*** +10 HP (maximal 100 HP) ***");
                    krankenhaus.aktionAbschliessen(2);
                } else {
                    System.out.println("""
                            Du untersuchst die Apotheke erneut.
                            Das versteckte Fach ist leer.
                            Weitere Medikamente findest du nicht.""");
                }
                break;
        }
        break;

        case "tankstelle":
            switch (wahl) {
                case 1: //Lagerraum durchsuchen
                    System.out.println("Du findest nichts.");
                    break;
                case 2:
                    System.out.println("Du findest nichts.");
                    break;
                case 3:
                    System.out.println("Du findest nichts.");
                    break;



//          Lagerraum durchsuchen, Werkstatt untersuchen, Auto-Wrack durchsuchen
                    // Teile für die Reparatur
            }
            break;
    }
    return false; //Spiel läuft weiter
}
//========================================== STORY-METHODEN ====================================================
private static void zeigeIntro () {
    System.out.println("""
                    
                    ========================== Ashes of Tomorrow ==============================
                    Das Jahr 2157...
                    Die Welt, wie du sie kanntest, existiert nicht mehr.
                    """);
}
private static boolean begegnungMitGruppe () {
    System.out.println("""
                    Die Gestalten entspannen sich. "Noch ein Überlebender", sagt eine Frau
                    mit rauer Stimme. "Wir haben eine sichere Zone, 5 km nördlich. Aber der
                    Weg ist gefährlich - mutierte Kreaturen... Willst du mitkommen?"
                    """);
    System.out.println("""
                    ============================================================================
                    Entscheide dich:
                    ============================================================================
                    1 - Mit der Gruppe mitgehen
                    2 - Alleine weitermachen
                    ============================================================================
                    Deine Wahl:""");
    int wahl = scanner.nextInt();
    scanner.nextLine();

    switch (wahl) {
        case 1:
            System.out.println("""
                        Du schließt dich der Gruppe an. Gemeinsam seid ihr stärker.
                        *** ENDE (vorerst - Geschichte wird fortgesetzt...) ***
                        """);
                spieler.gruppeBetreten();
                return true;
            case 2:
                System.out.println("""
                            Du gehst alleine weiter. Der Weg wird hart, aber du bist frei.
                            *** ENDE (vorerst - Geschichte wird fortgesetzt...) ***
                            """);
                return true;
            default:
                System.out.println("Ungültige Eingabe! Bitte wähle 1 oder 2.");
                return false;}
    }
private static void inDeckungGehen () {
        Raum lagerfeuer = raeume.get("lagerfeuer");
        if (!lagerfeuer.wurdeAktionAbgeschlossen(2)) {
            System.out.println("""
                Du gehst in Deckung. Nach einer Weile packen die Gestalten zusammen
                und verschwinden. Du findest am Lagerplatz eine halb volle Wasserflasche!
                """);
            spieler.getInventar().wasserHinzufuegen(1);
            lagerfeuer.aktionAbschliessen(2);
        } else {
            System.out.println("""
                    Du beobachtest den verlassenen Lagerplatz.
                    Die Gestalten sind längst verschwunden.
                    Hier gibt es nichts mehr zu finden.""");
        }
}
private static void zurueckZiehen () {
    System.out.println("""
                
                Du ziehst dich zurück. Vielleicht war das die richtige Entscheidung.
                Vertrauen ist selten in dieser Welt...
                """);
}
private static boolean hundeAngriff () {
    System.out.println("""
            Deine Stimme hallt durch den leeren Laden. Stille. Dann ein Knurren.
            Ein mutierter Hund springt aus dem Schatten!
            """);
    spieler.schadenNehmen(30);
    System.out.println("""
            *** Du wurdest verletzt! -30 Leben ***
            
            Du rennst schnell zurück zu den Ruinen!""");
    spieler.setAktuellerRaum("ruinen");
    return true;
}
private static void verletzterMann() {
        Raum supermarkt = raeume.get("supermarkt");

        //Prüfen, ob dem Mann bereits geholfen wurde
        if (supermarkt.wurdeAktionAbgeschlossen(2)) {
            System.out.println("""
                    Du schleichst erneut in den hinteren Teil des Supermarkts.
                    Der verletzte Mann ist inzwischen verschwunden.
                    Nur ein paar blutige Verbände erinnern an eure Begegnung.""");
            return;
        }
        System.out.println("""
                Du schleichst nach hinten. Hinter einem umgekippten Regal findest du
                einen verletzten Mann. "Hilf mir...", flüstert er. "Sie haben mich 
                überfallen... mein Rucksack... Medikamente..." Er zeigt schwach zu 
                einem Gang. Du hörst Stimmen - die Räuber könnten noch da sein.
                """);
        System.out.println("""
                =========================== Supermarkt =====================================
                Wähle:
                ============================================================================
                1 - Dem Mann helfen & nach Medikamenten suchen
                2 - Leise verschwinden
                ============================================================================
                Deine Wahl:""");
        int wahl = scanner.nextInt();
        scanner.nextLine();

        switch (wahl) {
            case 1:
                System.out.println("""
                        Du findest die Medikamente! Der Mann erholt sich langsam.
                        Danke... ich schulde dir was. Nimm das." Er gibt dir eine Karte.
                        """);
                spieler.getInventar().bunkerkarteErhalten();
                supermarkt.aktionAbschliessen(2);
                break;
            case 2:
                System.out.println("""
                        Du schleichst davon. Manchmal muss man an sich selbst denken.
                        "Das Überleben ist hart...""");
                spieler.setAktuellerRaum("ruinen");
                break;
            default:
                System.out.println("Ungültige Eingabe! Bitte wähle 1 oder 2.");
        }
    }
private static void regaleUntersuchen() {

        Raum supermarkt = raeume.get("supermarkt");
        if (!supermarkt.wurdeAktionAbgeschlossen(3)) {

            System.out.println("""
            Du durchsuchst schnell die vorderen Regale. Glück!
            Du findest 2 Konservendosen und eine Flasche Wasser!
            """);
            spieler.getInventar().essenHinzufuegen(2);
            spieler.getInventar().wasserHinzufuegen(1);
            supermarkt.aktionAbschliessen(3);
        } else {
            System.out.println("""
                    Du durchsuchst die Regale erneut...
                    Doch hier gibt es nichts mehr zu holen.""");
        }
    }
private static void bunkerEntdecken() {
    System.out.println("""
            Du durchsuchst die Umgebung gründlich...
            Zwischen den Trümmern bemerkst du etwas Merkwürdiges - eine schwere Metalltür,
            halb von Geröll bedeckt. Ein versteckter Bunker!
            
            ============================================================================
            Was möchtest du tun?
            ============================================================================
            1 - Bunker betreten
            2 - Lieber nicht - weiter in den Ruinen bleiben
            ============================================================================
            Deine Wahl:""");
    int wahl = scanner.nextInt();
    scanner.nextLine();

    switch (wahl) {
        case 1:
            System.out.println("Du räumst das Geröll beiseite und öffnest die schwere Tür...");
            spieler.setAktuellerRaum("bunker");
            break;
        case 2:
            System.out.println("""
                    Du entscheidest dich, vorsichtig zu sein. Der Bunker bleibt verschlossen.
                    Du merkst dir die Position für später.
                    """);
            break;
        default:
            System.out.println("Ungültige Eingabe! Du bleibst in den Ruinen.");
    }
}

private static void warteAufEnter() {
    System.out.println("--- Drücke Enter um fortzufahren ---");
    scanner.nextLine(); //wartet auf Enter
    }
}
