class Spieler {
   private String name;
   private Inventar inventar;
   private boolean inGruppe;
   private int leben;
   private String aktuellerRaum;

   public Spieler(String var1) {
      this.name = var1;
      this.inventar = new Inventar(1, 0);
      this.inGruppe = false;
      this.leben = 100;
      this.aktuellerRaum = "ruinen";
   }

   public String getName() {
      return this.name;
   }

   public Inventar getInventar() {
      return this.inventar;
   }

   public boolean istInGruppe() {
      return this.inGruppe;
   }

   public int getLeben() {
      return this.leben;
   }

   public String getAktuellerRaum() {
      return this.aktuellerRaum;
   }

   public void setAktuellerRaum(String var1) {
      this.aktuellerRaum = var1;
   }

   public void gruppeBetreten() {
      this.inGruppe = true;
   }

   public void schadenNehmen(int var1) {
      this.leben -= var1;
      if (this.leben < 0) {
         this.leben = 0;
      }

   }

   public void heilen(int var1) {
      this.leben += var1;
      if (this.leben > 100) {
         this.leben = 100;
      }

   }

   public void statusAnzeigen() {
      System.out.println("\n------------ Spieler-Status ------------\n\ud83d\udc64  Name:            " + this.name + "\n❤️  Leben:           " + this.leben + "/100");
      if (this.inGruppe) {
         System.out.println("\ud83d\udc65  Status:          In Gruppe");
      }

      this.inventar.anzeigen();
   }
}