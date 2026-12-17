public class Sport {

   //instance variables
   private String name;
   private boolean hasContact;
   private int numPlayers;
   private double pointsToWin;
   private Rulebook officialRulebook;
   
   //no argument constructor
   public Sport() {
   name = "Soccer";
   hasContact = true;
   numPlayers = 11;
   pointsToWin = 10;
   officialRulebook = new Rulebook("you must try to score a goal to win");
   }
   
   public Sport (String name, boolean hasContact, int numPlayers, double pointsToWin, Rulebook officialRulebook){
   this.name = name;
   this.hasContact = hasContact;
   this.numPlayers = numPlayers;
   this.pointsToWin = pointsToWin;
   this.officialRulebook = officialRulebook;
   }
   
   public Sport (String name, double pointsToWin) {
   this.name = name;
   hasContact = false;
   numPlayers = 2;
   this.pointsToWin = pointsToWin;
   officialRulebook = null;
   }
   
   public String getname() {
   return name;
   }
   
   public void setname(String name) {
   this.name = name;
   }
   
   public boolean ishasContact() {
   return hasContact;
   }
   
   public void sethasContact(boolean hasContact) {
   this.hasContact = hasContact;
   }
   
   public int getNumPlayers() {
   return numPlayers;
   }
   
   public void setnumPlayers(int numPlayers) {
   this.numPlayers = numPlayers;
   }
   
   public double pointsToWin() {
   return pointsToWin;
   }
   
   public void SetPointsToWin(double pointsToWin) {
   this.pointsToWin = pointsToWin;
   }
   
   public Rulebook getOfficialRulebook() {
   return officialRulebook;
   }
   
   public void setOfficialRulebook(Rulebook initialRulebook) {
   officialRulebook = initialRulebook;
   }
}