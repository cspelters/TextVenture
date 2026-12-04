import java.util.HashMap;
import java.util.Map;

public class Raumverwaltung {

    public static Map<String, Raum> raeumeInitialisieren() {

        Map<String, Raum> raeume = new HashMap<>();
//======================================= RÄUME INITIALISIEREN =================================================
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
        Raum krankenhaus = new Raum("krankenhaus", "==== Altes Krankenhaus =",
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
        tankstelle.ausgangHinzufuegen(4, "Zurück zur Straße", "strasse");
        tankstelle.aktionHinzufuegen(1, "Lagerraum durchsuchen");
        tankstelle.aktionHinzufuegen(2, "Werkstatt untersuchen");
        tankstelle.aktionHinzufuegen(3, "Auto-Wrack untersuchen");
        raeume.put("tankstelle", tankstelle);

        //Raum 7: Verlassene Schule
        Raum schule = new Raum("schule", "=== Alte Grundschule ===",
                "Ein dreistöckiges Schulgebäude, überwuchert von Pflanzen. Durch zerbrochene\n" +
                        "Fenster siehst du umgestürzte Tische und Stühle. An der Wand hängt noch eine\n" +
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

        return raeume;
    }
}
//ruinen.ausgangHinzufuegen(4, "Versteckter Bunker", "bunker");

//Raum hinzufügen
//Raum neuerRaum = new Raum("id", "Name", "Beschreibung");
//neuerRaum.ausgangHinzufuegen(1, "Wohin gehen", "zielraum");
//neuerRaum.aktionHinzufuegen(2, "Etwas tun");
//raeume.put("id", neuerRaum);

