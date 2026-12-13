class Solution {
    public String replaceDigits(String s) {
      String ans ="";
      for(int i=0;i<s.length();i++){
        if(!Character.isDigit(s.charAt(i))){
            ans+=s.charAt(i);
        }
        else{
          //  int c=s.charAt(i);
        ans += (char)(s.charAt(i-1) + (s.charAt(i) - '0')); 
       // ans+=(char)('a'+1);   
           }
      }
      return ans;  
    }
}