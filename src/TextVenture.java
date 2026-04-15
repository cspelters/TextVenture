import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

//======================================= KLASSE: INVENTAR =========================================================
class Inventar {
    private int wasser;
    private int essen;
    private boolean hatKarte;

    //Konstruktor
    public Inventar(int wasser, int essen) {
        this.wasser = wasser;
        this.essen = essen;
        this.hatKarte = false;
    }
    //Getter-Methoden
    public int getWasser() {
        return wasser;
    }
    public int getEssen() {
        return essen;
    }
    public boolean hatKarte() {
        return hatKarte;
    }
    //Methoden zum Hinzufügen
    public void wasserHinzufuegen(int menge) {
        wasser += menge;
        System.out.println("*** +" + menge + " Wasser gewonnen! ***");
    }
    public void essenHinzufuegen(int menge) {
        essen += menge;
        System.out.println("*** +" + menge + " Essen gewonnen! ***");
    }
    public void karteErhalten() {
        hatKarte = true;
        System.out.println("*** +1 Karte zu einem sicheren Bunker erhalten! ***");
    }
    //Inventar anzeigen
    public void anzeigen() {
        System.out.println("\n--------------- Inventar ---------------\n" +
                           "💧  Wasser:          " + wasser +
                           "\n🍞  Essen:           " + essen);
        if (hatKarte) System.out.println("🗺️  Bunkerkarte:     Ja");
        System.out.println("----------------------------------------");
    }
}
//======================================= KLASSE: SPIELER =========================================================
class Spieler {
    private String name;
    private Inventar inventar;
    private boolean inGruppe;
    private int leben;
    private String aktuellerRaum;

    //Konstruktor
    public Spieler(String name) {
        this.name = name;
        this.inventar = new Inventar(1, 0); //Start mit 1 Wasser, 0 Essen
        this.inGruppe = false;
        this.leben = 100;
        this.aktuellerRaum = "ruinen"; //Startposition
    }
    //Getter-Methoden
    public String getName() {
        return name;
    }
    public Inventar getInventar() {
        return inventar;
    }
    public boolean istInGruppe() {
        return inGruppe;
    }
    public int getLeben() {
        return leben;
    }
    public String getAktuellerRaum() {
        return aktuellerRaum;
    }
    //Setter/Aktionen
    public void setAktuellerRaum(String raumId) {
        this.aktuellerRaum = raumId;
    }
    public void gruppeBetreten() {
        inGruppe = true;
    }
    public void schadenNehmen(int schaden) {
        leben -= schaden;
        if (leben < 0) leben = 0;
    }
    public void heilen(int heilung) {
        leben += heilung;
        if (leben > 100) leben = 100;
    }
    //Status anzeigen
    public void statusAnzeigen() {
        System.out.println("\n------------ Spieler-Status ------------\n" +
                "\uD83D\uDC64  Name:            " + name +
                "\n❤️  Leben:           " + leben + "/100");
        if (inGruppe) System.out.println("👥  Status:          In Gruppe");
//        System.out.println("----------------------------------------");
        inventar.anzeigen();
    }
}
//============================================= KLASSE: RAUM =======================================================
class Raum {
    private String id;
    private String name;
    private String beschreibung;
    private Map<Integer, String> ausgaenge; //z.B. "1" -> "Lagerfeuer"
    private Map<Integer, String> aktionen; //verfügbare Aktionen in diesem Raum
    private boolean besucht;

    public Raum(String id, String name, String beschreibung) {
        this.id = id;
        this.name = name;
        this.beschreibung = beschreibung;
        this.ausgaenge = new HashMap<>();
        this.aktionen = new HashMap<>();
        this.besucht = false;
    }
    //Ausgang mit Nummer hinzufügen
    public void ausgangHinzufuegen(int nummer, String beschreibung, String zielRaumId) {
        ausgaenge.put(nummer, zielRaumId);
        aktionen.put(nummer, beschreibung);
    }
    //Aktion ohne Raumwechsel hinzufügen
    public void aktionHinzufuegen(int nummer, String beschreibung) {
        aktionen.put(nummer, beschreibung);
    }
    //Raum mit Menü anzeigen
    public void anzeigenMitMenue() {
        System.out.println("\n========================" + name + "============================");
        System.out.println(beschreibung);
        System.out.println("============================================================================");
        System.out.println("""
                Was möchtest du tun?
                ============================================================================""");
        //Menü anzeigen

        //Aktionen sortiert anzeigen
        List<Integer> nummern = new ArrayList<>(aktionen.keySet());
        nummern.sort(Integer::compareTo);

        for (int nummer : nummern) {
            System.out.println(nummer + " - " + aktionen.get(nummer));
        }
        System.out.println("""
                ============================================================================
                Deine Wahl:""");

        if (!besucht) {
            besucht = true;
        }
    }
//        //verfügbare Ausgänge anzeigen
//        if (!ausgaenge.isEmpty()) {
//            System.out.println("\n--- Ausgänge ---");
//            for (String richtung : ausgaenge.keySet()) {
//                System.out.println("→ " + richtung);
//            }
//        }
//        //verfügbare Aktionen zeigen
//        if (!aktionen.isEmpty()) {
//            System.out.println("\n--- Aktionen ---");
//            for (int i = 0; i < aktionen.size(); i++) {
//                System.out.println((i + 1) + " - " + aktionen.get(i));
//            }
//        }
//        System.out.println("============================================================================");
//}
    //Getter
    public String getId() {
    return id;
    }
    public String getName() {
        return name;
    }
    public Map<Integer, String> getAusgaenge() {
        return ausgaenge;
    }
    public Map<Integer, String> getAktionen() {
        return aktionen;
    }
    public boolean wurdeBesucht() {
        return besucht;
    }
    //Prüft ob Nummer ein Ausgang ist
    public boolean istAusgang(int nummer) {
        return ausgaenge.containsKey(nummer);
    }
    //Gibt Zielraum für Nummer zurück
    public String getZielraum(int nummer) {
        return ausgaenge.get(nummer);
    }
}
//======================================= HAUPTKLASSE: TEXTVENTURE =================================================
public class TextVenture {
    private static Scanner scanner = new Scanner(System.in);
    private static Spieler spieler;
    private static Map<String, Raum> raeume = new HashMap<>();

    public static void main(String[] args) {
        zeigeIntro();

        //Spieler erstellen
        System.out.println("Wie ist dein Name, Überlebender? ");
        String name = scanner.nextLine();
        spieler = new Spieler(name);
        System.out.println("Willkommen " + name + ". Möge das Glück mit dir sein...");

        //Räume erstellen
        raeumeInitialisieren();

        boolean spielLaeuft = true; //Schleife für weiterspielen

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
            else if (aktuellerRaum.getAktionen().containsKey(wahl)) {
                boolean beenden = aktionAusfuehren(aktuellerRaum.getId(), wahl);
                if (beenden) {
                    spielLaeuft = false;
                }
            } else {
                System.out.println("Ungültige Eingabe! Bitte wähle eine der angezeigten Optionen.");
            }
        }
        scanner.close();
    }
//======================================= RÄUME INITIALISIEREN =====================================================
private static void raeumeInitialisieren() {
    //Raum 1: Ruinen der Stadt (Startpunkt)
    Raum ruinen = new Raum("ruinen", "=== Ruinen der Stadt ===",
            "Du stehst zwischen Ruinen einer einst großen Stadt. Dein Wasser wird knapp.\n" +
            "In der Ferne siehst du Rauch aufsteigen - andere Überlebende? Oder Gefahr?\n" +
            "Du könntest auch in einem nahegelegenen Supermarkt nach Vorräten suchen...");
    ruinen.aktionHinzufuegen(1, "Umgebung durchsuchen");
    ruinen.ausgangHinzufuegen(2, "Zum Rauch gehen", "lagerfeuer");
    ruinen.ausgangHinzufuegen(3, "Supermarkt durchsuchen", "supermarkt");
    ruinen.aktionHinzufuegen(4, "Status & Inventar anzeigen");
    ruinen.aktionHinzufuegen(5, "Spiel beenden");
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
            "Du betrittst den Supermarkt... Die zerbrochenen Glastüren knirschen unter\n" +
                    "deinen Füßen. Der Supermarkt wurde schon geplündert - Regale umgeworfen,\n" +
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
}
//ruinen.ausgangHinzufuegen(4, "Versteckter Bunker", "bunker");

//Raum hinzufügen
//Raum neuerRaum = new Raum("id", "Name", "Beschreibung");
//neuerRaum.ausgangHinzufuegen(1, "Wohin gehen", "zielraum");
//neuerRaum.aktionHinzufuegen(2, "Etwas tun");
//raeume.put("id", neuerRaum);
//======================================= RÄUME INITIALISIEREN =====================================================
private static boolean aktionAusfuehren(String raumId, int wahl) {
    switch (raumId) {
        case "ruinen":
            switch (wahl) {
                case 1: //Umgebung durchsuchen
                    bunkerEntdecken();
                    break;
                case 4: //Inventar anzeigen
                    spieler.statusAnzeigen();
                    break;
                case 5: //Spiel beenden
                    System.out.println("*** Danke fürs Spielen, " + spieler.getName() + "! Bis zum nächsten Mal! ***");
                    return true; //Spiel beenden
            }
            break;

        case "lagerfeuer":
            switch (wahl) {
                case 1: //Friedlich nähern
                    begegnungMitGruppe();
                    break;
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
                    System.out.println("""
                            Du öffnest die staubigen Kisten...
                            Jackpot! Konserven und Wasserflaschen!""");
                    spieler.getInventar().essenHinzufuegen(3);
                    spieler.getInventar().wasserHinzufuegen(2);
                    break;
                case 2: //Generator untersuchen
                    System.out.println("""
                            Der Generator ist alt, aber du könntest ihn reparieren...
                            Du brauchst Werkzeug und Ersatzteile.""");
                    break;
            }
            break;
    }
    return false; //Spiel läuft weiter
}
//========================================== STORY-METHODEN ========================================================
private static void zeigeIntro () {
    System.out.println("""
                    
                    ========================== Ashes of Tomorrow ==============================
                    Das Jahr 2157...
                    Die Welt, wie du sie kanntest, existiert nicht mehr.
                    """);
}
private static void begegnungMitGruppe () {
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
                        *** ENDE (vorerst - Geschichte wird fortgesetzt...) ***""");
                spieler.gruppeBetreten();
                break;
            case 2:
                System.out.println("""
                            
                            Du gehst alleine weiter. Der Weg wird hart, aber du bist frei.
                            *** ENDE (vorerst - Geschichte wird fortgesetzt...) ***
                            """);
                break;
            default:
                System.out.println("Ungültige Eingabe! Bitte wähle 1 oder 2.");
        }
    }
private static void inDeckungGehen () {
    System.out.println("""
                
                Du gehst in Deckung. Nach einer Weile packen die Gestalten zusammen
                und verschwinden. Du findest am Lagerplatz eine halb volle Wasserflasche!""");
    spieler.getInventar().wasserHinzufuegen(1);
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
    System.out.println("""
            
            Du schleichst nach hinten. Hinter einem umgekippten Regal findest du
            einen verletzten Mann. "Hilf mir...", flüstert er. "Sie haben mich überfallen...
            mein Rucksack... Medikamente..." Er zeigt schwach zu einem Gang.
            Doch du hörst Stimmen - die Räuber könnten noch da sein.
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
            spieler.getInventar().karteErhalten();
            break;
        case 2:
            System.out.println("""
                    
                    Du schleichst davon. Manchmal muss man an sich selbst denken.
                    "Das Überleben ist hart...
                    """);
            break;
        default:
            System.out.println("Ungültige Eingabe! Bitte wähle 1 oder 2.");
        }
    }
private static void regaleUntersuchen() {
    System.out.println("""
            
            Du durchsuchst schnell die vorderen Regale. Glück!
            Du findest 2 Konservendosen und eine Flasche Wasser!""");
    spieler.getInventar().essenHinzufuegen(2);
    spieler.getInventar().wasserHinzufuegen(1);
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
                    System.out.println("Du merkst dir die Position für später.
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






//
//
//        //================================== INTRO & MENÜS =========================================================
//        private static int zeigeHauptmenue () {
//            System.out.println("""
//                    =========================== Ruinen der Stadt ===============================
//                    Was möchtest du tun?
//                    ============================================================================
//                    1 - zum Rauch gehen
//                    2 - Supermarkt durchsuchen
//                    3 - Status & Inventar anzeigen
//                    3 - Spiel beenden
//                    ============================================================================
//                    Deine Wahl: """);
//            return scanner.nextInt();
//        }
//        //================================== RAUCH-PFAD =========================================================
//        private static void rauchPfad () {
//            System.out.println("""
//
//                    Du gehst zum Rauch...
//                    """);
//            System.out.println("""
//                    =========================== Lagerfeuer =====================================
//                    Was tust du?
//                    ============================================================================
//                    1 - Hände heben & friedlich nähern
//                    2 - Schnell in Deckung gehen & beobachten
//                    3 - Umdrehen & zurück zu den Ruinen
//                    ============================================================================
//                    Deine Wahl: """);
//            int rauchWahl = scanner.nextInt();
//
//
//                default:
//                    System.out.println("Ungültige Eingabe! Bitte wähle 1, 2 oder 3.");
//            }
//            ruinenBesucht = true;



//        private static boolean supermarktPfad () {
//            System.out.println("""
//
//                    Du betrittst den Supermarkt... Die zerbrochenen Glastüren knirschen unter deinen Füßen.
//                    Der Supermarkt wurde schon geplündert - Regale umgeworfen, Waren verstreut...
//                    Plötzlich hörst du ein Geräusch aus dem hinteren Teil des Ladens.
//                    Etwas bewegt sich dort.
//                    """);
//            System.out.println("""
//                    =========================== Supermarkt =====================================
//                    Was tust du?
//                    ============================================================================
//                    1 - Laut rufen "Ist da jemand?"
//                    2 - Leise zum Geräusch schleichen
//                    3 - Schnell die vorderen Regale durchsuchen und verschwinden
//                    ============================================================================
//                    Deine Wahl: """);
//            int supermarktWahl = scanner.nextInt();
//            boolean gameOver = false;
//
//            switch (supermarktWahl) {
//
//                default:
//                    System.out.println("Ungültige Eingabe! Bitte wähle 1, 2 oder 3.");
//            }
//            supermarktBesucht = true;
//            return gameOver;
//        }
//
//        private static void mannHelfen() {
//            System.out.println();
//            spieler.getInventar().karteErhalten();
//        }
//
//
//
//

