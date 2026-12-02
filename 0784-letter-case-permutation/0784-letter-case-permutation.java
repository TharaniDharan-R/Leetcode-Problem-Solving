class Solution {
    public static void rec(char arr[],List<String> l,int idx)
    {
        l.add(new String(arr));

        for(int i=idx;i<arr.length;i++)
        {
            if(Character.isLetter(arr[i]))
            {
                char temp=arr[i];
                if(Character.isUpperCase(arr[i]))
                {
                    arr[i]=Character.toLowerCase(arr[i]);
                }
                else
                {
                    arr[i]=Character.toUpperCase(arr[i]);
                }

                rec(arr,l,i+1);
                arr[i]=temp;
            }
        }
    }
    public List<String> letterCasePermutation(String s) {
        List<String> l=new ArrayList<>();
        rec(s.toCharArray(),l,0);
        return l;
    }
}