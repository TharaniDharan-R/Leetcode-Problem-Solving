class Solution {
    public boolean canConstruct(String a, String b) {
        HashMap<Character,Integer> hm= new HashMap<>();
        for(char c:b.toCharArray()){
            hm.put(c,hm.getOrDefault(c,0)+1);
        }
        for(int i=0;i<a.length();i++){
           char c= a.charAt(i);
           int count=hm.getOrDefault(c,0);
           if(count==0){
            return false;
           }
           hm.put(c,count-1);
        }
        return true;
    }
}