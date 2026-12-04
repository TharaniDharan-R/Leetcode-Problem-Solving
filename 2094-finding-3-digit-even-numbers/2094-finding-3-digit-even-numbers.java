class Solution {
    public int[] findEvenNumbers(int[] digits) {
       HashSet<Integer> hs=new HashSet<>();
       int n=digits.length;
       for(int i=0;i<n;i++){
        if(digits[i]!=0){
        for(int j=0;j<n;j++){
            if(i==j)
            {
                continue;
            }
            for(int k=0;k<n;k++){
                if(i==k||j==k)
                {
                    continue;
                }
                if(digits[k]%2==0)
                {
                    int nums = digits[i]*100+digits[j]*10+digits[k];
                    hs.add(nums);
                    
                }
            }
        }
     }
    } 
        int ans[]=new int[hs.size()];
        int index = 0;
for (Integer val : hs) { 
    ans[index++] = val;
}
        Arrays.sort(ans);
        return ans;
    }
}