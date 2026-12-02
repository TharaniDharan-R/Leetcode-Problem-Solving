class Solution {
    public boolean mul(int n, long i){
       
        long sum=i*2;
        if(sum>n){
            return false;
        }
        if(sum==n){
            return true;
        }
      return mul(n,sum);
    }
    public boolean isPowerOfTwo(int n) {
         if(n==1 ){
            return true;
        }
        if(n<=0){
            return false;
        }
        return mul(n,1);
    }
}