class Solution {
    public String reverseWords(String s) {
       String[] words = s.trim().split("\\s+");
       String result = "";
        for(String word:words)
        {
            for(int i=word.length()-1;i>=0;i--)
            {
              result+= word.charAt(i);
            }
              result += " ";
              
            
        }
        result=result.trim();
        return result;
        
    }
}