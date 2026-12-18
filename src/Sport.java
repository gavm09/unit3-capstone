public class Sport {

   //instance variables
   private String name;
   private boolean hasContact;
   private int numPlayers;
   private double pointsToWin;
   private Rulebook officialRulebook;
   private static int objectCounter;
   
   //no argument constructor
   public Sport() {
   name = "Soccer";
   hasContact = true;
   numPlayers = 11;
   pointsToWin = 10;
   officialRulebook = new Rulebook("you must try to score a goal to win");
   objectCounter++;
   }
   
   public Sport (String name, boolean hasContact, int numPlayers, double pointsToWin, Rulebook officialRulebook){
   this.name = name;
   this.hasContact = hasContact;
   this.numPlayers = numPlayers;
   this.pointsToWin = pointsToWin;
   this.officialRulebook = officialRulebook;
   objectCounter++;
   }
   
   public Sport (String name, double pointsToWin) {
   this.name = name;
   hasContact = false;
   numPlayers = 2;
   this.pointsToWin = pointsToWin;
   officialRulebook = null;
   objectCounter++;
   }
   
   public String getName() {
   return name;
   }
   
   public void setName(String name) {
   this.name = name;
   }
   
   public boolean isHasContact() {
   return hasContact;
   }
   
   public void setHasContact(boolean hasContact) {
   this.hasContact = hasContact;
   }
   
   public int getNumPlayers() {
   return numPlayers;
   }
   
   public void setNumPlayers(int numPlayers) {
   this.numPlayers = numPlayers;
   }
   
   public double getPointsToWin() {
   return pointsToWin;
   }
   
   public void setPointsToWin(double pointsToWin) {
   this.pointsToWin = pointsToWin;
   }
   
   public Rulebook getOfficialRulebook() {
   return officialRulebook;
   }
   
   public void setOfficialRulebook(Rulebook initialRulebook) {
   officialRulebook = initialRulebook;
   }
   public static int getObjectCounter() {
   return objectCounter;
   }
   public String toString() {
   return "Your sports name is: " + name + "\n" + "Does your sport have contact: "+ hasContact + "\n" + "the number of player and points to win are: " + numPlayers +" and " + pointsToWin + "\n" + officialRulebook.toString();
   }
}