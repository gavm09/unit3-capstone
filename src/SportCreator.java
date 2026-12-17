public class SportCreator {
   public static void main(String[] args) {
   Sport soccer = new Sport();
   Rulebook a1 = new Rulebook("try to win");
   System.out.println(soccer.setOfficialRulebook(a1));
   }
}