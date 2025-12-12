public class KillCilantro{ //cilantro 8 letters    parsley 7letters
   public static String killCilantro(String sentence){
      for(int i = 0; i<sentence.length()-7; i++){
         String egithLetters = sentence.substring(i, i+8);
         //System.out.println(egithLetters);
         if(egithLetters.equals("cilantro")){
            sentence = sentence.substring(0, i) + "pasley" + sentence.substring(i+8, sentence.length());
            //System.out.println("went tru");
         }
      }
      return sentence;
   }
   public static void main(String[] args){
      System.out.println(killCilantro("cilantro"));
      System.out.println(killCilantro("love cilantro"));
      System.out.println(killCilantro("cilantro put cilantro mix cilantro bake cilantro"));
      System.out.println(killCilantro("cilantrocilantrocilantrocilantro"));
      System.out.println(killCilantro("cilantro cilantro cilantro cilantro"));
   }
}