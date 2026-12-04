import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

class Raum {
   private String id;
   private String name;
   private String beschreibung;
   private Map<Integer, String> ausgaenge;
   private Map<Integer, String> aktionen;
   private boolean besucht;
   private Set<Integer> abgeschlosseneAktionen;

   public Raum(String id, String name, String beschreibung) {
      this.id = id;
      this.name = name;
      this.beschreibung = beschreibung;
      this.ausgaenge = new HashMap();
      this.aktionen = new HashMap();
      this.besucht = false;
      this.abgeschlosseneAktionen = new HashSet<>();
   }

   public void ausgangHinzufuegen(int nummer, String beschreibung, String zielRaumId) {
      this.ausgaenge.put(nummer, zielRaumId);
      this.aktionen.put(nummer, beschreibung);
   }

   public void aktionHinzufuegen(int nummer, String beschreibung) {
      this.aktionen.put(nummer, beschreibung);
   }

   public void anzeigenMitMenue() {
      System.out.println("\n========================" + this.name + "============================");
      System.out.println(this.beschreibung);
      System.out.println("============================================================================");
      System.out.println("Was möchtest du tun?\n============================================================================");
      List<Integer> nummern = new ArrayList(this.aktionen.keySet());
      nummern.sort(Integer::compareTo);

      for(int nummer : nummern) {
         System.out.println(nummer + " - " + (String)this.aktionen.get(nummer));
      }
      System.out.println("8 - Status & Inventar anzzeigen");
      System.out.println("9 - Spiel beenden");

      System.out.println("============================================================================\nDeine Wahl:");
      if (!this.besucht) {
         this.besucht = true;
      }

   }

   public String getId() {return this.id;}

   public String getName() {return this.name;}

   public Map<Integer, String> getAusgaenge() {return this.ausgaenge;}

   public Map<Integer, String> getAktionen() {return this.aktionen;}

   public boolean wurdeBesucht() {return this.besucht;}

   public boolean istAusgang(int nummer) {return this.ausgaenge.containsKey(nummer);}

   public String getZielraum(int nummer) {return (String)this.ausgaenge.get(nummer);}

   public boolean wurdeAktionAbgeschlossen(int nummer) {
      return abgeschlosseneAktionen.contains(nummer);
   }
   public void aktionAbschliessen(int nummer) {
      abgeschlosseneAktionen.add(nummer);
   }
}
