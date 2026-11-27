class Inventar {
   private int wasser;
   private int essen;
   private boolean hatKarte;

   public Inventar(int var1, int var2) {
      this.wasser = var1;
      this.essen = var2;
      this.hatKarte = false;
   }

   public int getWasser() {
      return this.wasser;
   }

   public int getEssen() {
      return this.essen;
   }

   public boolean hatKarte() {
      return this.hatKarte;
   }

   public void wasserHinzufuegen(int var1) {
      this.wasser += var1;
      System.out.println("*** +" + var1 + " Wasser gewonnen! ***");
   }

   public void essenHinzufuegen(int var1) {
      this.essen += var1;
      System.out.println("*** +" + var1 + " Essen gewonnen! ***");
   }

   public void karteErhalten() {
      this.hatKarte = true;
      System.out.println("*** +1 Karte zu einem sicheren Bunker erhalten! ***");
   }

   public void anzeigen() {
      System.out.println("\n--------------- Inventar ---------------\n\ud83d\udca7  Wasser:          " + this.wasser + "\n\ud83c\udf5e  Essen:           " + this.essen);
      if (this.hatKarte) {
         System.out.println("\ud83d\uddfa️  Bunkerkarte:     Ja");
      }

      System.out.println("----------------------------------------");
   }
}