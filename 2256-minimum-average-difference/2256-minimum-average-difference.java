class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long minavg=Integer.MAX_VALUE;
        int c=0;
        // if(n==1)
        // return 0;
        //int c=0
        long p[]=new long[n];
        p[0]=nums[0];
        for(int i=1;i<n;i++){
            p[i]=p[i-1]+nums[i];
        }
        long s[]=new long[n];
        s[n-1]=0;
        for(int i=n-2;i>=0;i--){
            s[i]=s[i+1]+nums[i+1];
        }
            long pavg=0;
            long savg=0;
        for(int i=0;i<n;i++){
            long avg=0;
           pavg=p[i]/(i+1);
           if(i!=n-1)
           savg=s[i]/(n-(i+1));
           else
           savg=0;
           
            avg =Math.abs(pavg-savg);
            if(avg<minavg){
            minavg=avg;
            c=i;
            }
        }
        System.out.print(minavg);
        return c;
    }
}