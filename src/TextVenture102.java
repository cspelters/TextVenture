import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//======================================= SPIELSTEUERUNG =================================================
public class TextVenture102 {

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


    private static void spielStarten(String name) {
        //Spieler für jeden Spieldurchlauf neu erstellen
        spieler = new Spieler(name);
        //Räume zurücksetzen und neu initialisieren
        raeume = Raumverwaltung.raeumeInitialisieren();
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

//========================================= AKTIONSSTEUERUNG ==================================================
    private static boolean aktionAusfuehren(String raumId, int wahl) {
        //Universelle Aktionen (für alle Räume)
        if (wahl == 8) {
            spieler.statusAnzeigen();
            return false;
        } else if (wahl == 9) {
            System.out.println("*** Danke fürs Spielen, " + spieler.getName() + "! Bis zum nächsten Mal! ***");
            return true;
        } //Spiel beenden


        return switch (raumId) {
            case "ruinen" -> ruinenAktion(wahl);
            case "bunker" -> bunkerAktion(wahl);
            case "lagerfeuer" -> lagerfeuerAktion(wahl);
            case "supermarkt" -> supermarktAktion(wahl);
            case "krankenhaus" -> krankenhausAktion(wahl);
            case "tankstelle" -> tankstelleAktion(wahl);
            case "schule" -> schuleAktion(wahl);
            default -> false;
        };
    }


    //Raum-Spezifische Aktionen
    //------------------ RUINEN ------------------
    private static boolean ruinenAktion(int wahl) {
        switch (wahl) {
            case 1: //Umgebung durchsuchen
                bunkerEntdecken();
                break;
        }
        return false;
    }

    //------------------ BUNKER ------------------
    private static boolean bunkerAktion(int wahl) {
        switch (wahl) {
            case 1: //Vorratskisten durchsuchen
                vorratskistenDurchsuchen();
                break;
            case 2: //Generator untersuchen
                generatorUntersuchen();
                break;
        }
        return false;
    }

    //------------------ LAGERFEUER ------------------
    private static boolean lagerfeuerAktion(int wahl) {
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
        return false;
    }

    //------------------ SUPERMARKT ------------------
    private static boolean supermarktAktion(int wahl) {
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
        return false;
    }

    //------------------ KRANKENHAUS ------------------
    private static boolean krankenhausAktion(int wahl) {
        switch (wahl) {
            case 1: //Notaufnahme durchsuchen
                notaufnahmeDurchsuchen();
                break;
            case 2: //Apotheke untersuchen
                apothekeUntersuchen();
                break;
        }
        return false;
    }

    //------------------ TANKSTELLE ------------------
    private static boolean tankstelleAktion(int wahl) {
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
        }
        return false;
    }

    //------------------ SCHULE  ------------------
    private static boolean schuleAktion(int wahl) {
        switch (wahl) {
            case 1: //Klassenzimmer durchsuchen
                klassenzimmerDurchsuchen();
                break;
            case 2: //Zur Cafeteria
                cafeteriaDurchsuchen();
                break;
            case 3: //Sporthalle untersuchen
                sporthalleUntersuchen();
                break;
        }
        return false;
    }

//========================================== STORY-METHODEN ====================================================
    //------------------ RUINEN ------------------
    private static void bunkerEntdecken() {
        System.out.println("""
                Du durchsuchst die Umgebung gründlich...
                Zwischen den Trümmern bemerkst du etwas Merkwürdiges - eine schwere 
                Metalltür, halb von Geröll bedeckt. Ein versteckter Bunker!
                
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


    //------------------ BUNKER ------------------
    private static void vorratskistenDurchsuchen() {
        Raum bunker = raeume.get("bunker");
        if (!bunker.wurdeAktionAbgeschlossen(1)) {
            System.out.println("""
                    Du öffnest die staubigen Kisten... Jackpot! Konserven und Wasserflaschen!
                    """);
            spieler.getInventar().essenHinzufuegen(3);
            spieler.getInventar().wasserHinzufuegen(2);
            bunker.aktionAbschliessen(1);
        } else {
            System.out.println("""
                    Du untersuchst die Vorratskisten erneut... Aber du hast bereits 
                    alles Brauchbare mitgenommen.""");
        }
    }

    private static void generatorUntersuchen() {
        System.out.println("""
                Der Generator ist alt, aber du könntest ihn reparieren...
                Du brauchst Werkzeug und Ersatzteile.""");
    }

    //------------------ LAGERFEUER ------------------
    private static boolean begegnungMitGruppe() {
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
                        Du entscheidest dich, deinen Weg alleine fortzusetzen.
                        Die Fremden wünschen dir viel Glück bevor du dich verabschiedest.
                        Du kehrst zu den Ruinen zurück.
                        """);
                spieler.setAktuellerRaum("ruinen");
                return false;
            default:
                System.out.println("Ungültige Eingabe! Bitte wähle 1 oder 2.");
                return false;
        }
    }

    private static void inDeckungGehen() {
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
                    Du beobachtest den verlassenen Lagerplatz. Die Gestalten sind längst 
                    verschwunden. Hier gibt es nichts mehr zu finden.""");
        }
    }

    private static void zurueckZiehen() {
        System.out.println("""
                
                Du ziehst dich zurück. Vielleicht war das die richtige Entscheidung.
                Vertrauen ist selten in dieser Welt...
                """);
    }

    //------------------ SUPERMARKT ------------------
    private static void hundeAngriff() {
        Raum supermarkt = raeume.get("supermarkt");
        if (!supermarkt.wurdeAktionAbgeschlossen(1)) {
            System.out.println("""
                    Deine Stimme hallt durch den leeren Laden. Stille. Dann ein Knurren.
                    Ein mutierter Hund springt aus dem Schatten!
                    """);
            spieler.schadenNehmen(30);
            System.out.println("""
                    *** Du wurdest verletzt! -30 HP ***
                    
                    Du rennst schnell zurück zu den Ruinen!""");
            supermarkt.aktionAbschliessen(1);
            spieler.setAktuellerRaum("ruinen");
        } else {
            System.out.println("""
                    Du erinnerst dich an den mutierten Hund. Lieber nicht noch einmal 
                    laut auf dich aufmerksam machen!""");
        }
    }

    private static void verletzterMann() {
        Raum supermarkt = raeume.get("supermarkt");

        //Prüfen, ob dem Mann bereits geholfen wurde
        if (supermarkt.wurdeAktionAbgeschlossen(2)) {
            System.out.println("""
                    Du schleichst erneut in den hinteren Teil des Supermarkts. Der 
                    verletzte Mann ist inzwischen verschwunden. Nur ein paar blutige 
                    Verbände erinnern an eure Begegnung.""");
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
                        "Danke... ich schulde dir was. Nimm das." Er gibt dir eine Karte.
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
                    Du durchsuchst schnell die vorderen Regale. Glück! Du findest zwei
                    Konservendosen und eine Flasche Wasser!
                    """);
            spieler.getInventar().essenHinzufuegen(2);
            spieler.getInventar().wasserHinzufuegen(1);
            supermarkt.aktionAbschliessen(3);
        } else {
            System.out.println("""
                    Du durchsuchst die Regale erneut... Doch hier gibt es nichts mehr zu
                    holen.""");
        }
    }
    //------------------ SCHULE ------------------
    private static void klassenzimmerDurchsuchen() {
        Raum schule = raeume.get("schule");
        if (!schule.wurdeAktionAbgeschlossen(1)) {
            System.out.println("""
                    Du durchsuchst die verlassenen Klassenzimmer. Zwischen verstaubten
                    Schulbüchern und alten Heften entdeckst du eine zusammengefaltete
                    Stadtkarte. Einige Straßen sind kaum noch zu erkennen. Doch jemand hat
                    mehrere Orte mit roter Tinte markiert.
                    """);
            spieler.getInventar().stadtkarteErhalten();
            schule.aktionAbschliessen(1);
        } else {
            System.out.println("""
                    Du durchsuchst die Klassenzimmer erneut. Doch außer alten Schulbüchern
                    und verstaubten Heften findest du nichts mehr von Bedeutung.
                    """);
        }
    }

    private static void cafeteriaDurchsuchen() {
        Raum schule = raeume.get("schule");
        if (!schule.wurdeAktionAbgeschlossen(2)) {
            System.out.println("""
                    Du betrittst die verlassene Cafeteria. Zwischen umgestürzten Tischen
                    und zerbrochenem Geschirr entdeckst du einen verschlossenen Vorratsschrank.
                    Mit etwas Mühe bekommst du ihn auf. Darin findest du eine Konservendose!
                    """);
            spieler.getInventar().essenHinzufuegen(1);
            schule.aktionAbschliessen(2);
        } else {
            System.out.println("""
                    Du durchsuchst die Cafeteria erneut. Doch der Vorratsschrank ist inzwischen
                    leer.
                    """);
        }
    }

    private static void sporthalleUntersuchen() {
        Raum schule = raeume.get("schule");
        if (!schule.wurdeAktionAbgeschlossen(3)) {
            System.out.println("""
                    Vorsichtig betrittst du die dunkle Sporthalle. Durch die zerbrochenen
                    Fenster fällt kaum noch Licht. Du tastest dich langsam vorwärts, doch
                    plötzlich stolperst du über ein umgestürztes Sportgerät. Du stürzt zu 
                    Boden und verletzt dich am Bein!
                    """);
            spieler.schadenNehmen(15);
            System.out.println("*** -15 HP ***");
            schule.aktionAbschliessen(3);
        } else {
            System.out.println("""
                    Du betrittst wieder die Sporthalle. Diesmal erinnerst du dich an das 
                    Hindernis und gehst vorsichtig daran vorbei.""");
        }
    }
    //------------------ TANKSTELLE ------------------

    //------------------ KRANKENHAUS ------------------
    private static void notaufnahmeDurchsuchen() {
        Raum krankenhaus = raeume.get("krankenhaus");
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
                    Du durchsuchst die Notaufnahme erneut. Doch den einzigen brauchbaren
                    Erste-Hilfe-Kasten hast du bereits mitgenommen.""");
        }
    }


    private static void apothekeUntersuchen() {
        Raum krankenhaus = raeume.get("krankenhaus");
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
                    Du untersuchst die Apotheke erneut. Das versteckte Fach ist leer.
                    Weitere Medikamente findest du nicht.""");
        }
    }

//====================================== ALLGEMEINE HILFS-METHODEN ===============================================
    private static void zeigeIntro() {
        System.out.println("""
                
                ========================== Ashes of Tomorrow ==============================
                Das Jahr 2157...
                Die Welt, wie du sie kanntest, existiert nicht mehr.
                """);
    }

    private static void warteAufEnter() {
        System.out.println("--- Drücke Enter um fortzufahren ---");
        scanner.nextLine();
    } //wartet auf Enter
}