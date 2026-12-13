class Solution {
    public String shiftingLetters(String s, int[] shifts) {
       // StringBuilder sb= new StringBuilder(s);
       int n=shifts.length;
       long suf[]=new long[shifts.length];
       suf[n-1]=shifts[n-1];
       for(int i=n-2;i>=0;i--){
        suf[i]+=shifts[i]+suf[i+1];
        System.out.println(suf[i]);
       }
       char c[]=s.toCharArray();
        for(int i=0;i<shifts.length;i++){
           // for(int j=0;j<=i;j++){
               
                long v=(c[i]-'a');
                // v=
                v=(v+suf[i])%26;
         //   System.out.println(v);
                c[i]=(char)('a'+v);
            //}
        }
        String ans="";
        for( char a:c){
            ans+=a;
        }
        return ans;
    }
}