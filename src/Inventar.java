class Inventar {
   private int wasser;
   private int essen;
   private boolean hatBunkerkarte;
   private boolean hatStadtkarte;

   public Inventar(int wasser, int essen) {
      this.wasser = wasser;
      this.essen = essen;
      this.hatBunkerkarte = false;
      this.hatStadtkarte = false;
   }

   public int getWasser() {
      return this.wasser;
   }

   public void wasserHinzufuegen(int var1) {
      this.wasser += var1;
      System.out.println("*** +" + var1 + " Wasser gewonnen! ***");
   }

   public int getEssen() {
      return this.essen;
   }

   public void essenHinzufuegen(int var1) {
      this.essen += var1;
      System.out.println("*** +" + var1 + " Essen gewonnen! ***");
   }

   public boolean hatBunkerkarte() {
      return this.hatBunkerkarte;
   }

   public void bunkerkarteErhalten() {
      this.hatBunkerkarte = true;
      System.out.println("*** +1 Zugangskarte zu einem sicheren Bunker erhalten! ***");
   }

   public boolean hatStadtkarte() {
      return this.hatStadtkarte;
   }
   public void stadtkarteErhalten() {
      this.hatStadtkarte = true;
      System.out.println("*** +1 Stadtkarte erhalten! ***");
   }

   public void anzeigen() {
      System.out.printf("""
         --------------- Inventar ---------------
         \ud83d\udca7 %-30s %d
         \ud83c\udf5e %-30s %d
         """, "Wasser:", wasser, "Essen", essen);

      if (hatBunkerkarte) {
         System.out.printf("\uD83D\uDDDD\uFE0F️ %-30s %s%n", "Bunkerkarte:", "Ja");
      }
      if (hatStadtkarte) {
         System.out.printf("\uD83D\uDDFA\uFE0F %-30s %s%n", "Stadtkarte:", "Ja");
      }
      System.out.println("----------------------------------------");
   }
}