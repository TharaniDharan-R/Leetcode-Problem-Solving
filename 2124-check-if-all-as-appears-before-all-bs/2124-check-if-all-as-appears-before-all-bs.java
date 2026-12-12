class Solution {
    public boolean checkString(String s) {
        char c[]=s.toCharArray();
        int a=0;
        for(int i=0;i<c.length;i++){
            if(c[i]=='a'){
                a++;
            }
        }
        for(int i=0;i<c.length;i++){
            if(a>0 && c[i]=='b'){
                return false;
            }
            a--;
        }
        return true;
    }
}