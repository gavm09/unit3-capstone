public class Rulebook {
      private String Rules;
      public Rulebook(String rules) {
      Rules = rules;
      }
      public void setrules(String rules) {
      Rules = rules;
      }
      public String getrules() {
      return Rules;
      }
      public String toString() {
      return "The rules of the rulebook are: " + Rules;
      }
}