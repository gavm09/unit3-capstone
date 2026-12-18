public class SportCreator {
   public static void main(String[] args) {
   //Constructors
   Sport soccer = new Sport();
   Sport bucketball = new Sport("Bucketball", true, 10, 20.0, new Rulebook("You have to get the ball in the bucket"));
   Sport s3 = new Sport("S3", 25.0);
   Rulebook a1 = new Rulebook("try to win");
   //Setters
   soccer.setName("SoccerIsCool");
   soccer.setHasContact(false);
   soccer.setNumPlayers(10);
   soccer.setPointsToWin(200);
   soccer.setOfficialRulebook(new Rulebook("try to put the ball in your own goal"));
   
   //getters
   System.out.println(soccer.getName());
   System.out.println(soccer.isHasContact());
   System.out.println(soccer.getNumPlayers());
   System.out.println(soccer.getPointsToWin());
   System.out.println(soccer.getOfficialRulebook());
   
   //Creation Counter
   System.out.println(Sport.getObjectCounter());
   
   //to String
   System.out.println(soccer.toString());
 
   
   
   }
}