class Solution {
    public boolean canAliceWin(int n) {
        int alice=10;
        int bob=alice--;
        int a=0;
        int b=0;
       while(n!=0 || n>0){
        if(n>alice){
        n=n-alice;
        a++;
        }
        else
        break;
        alice-=2;
        if(n>=bob){
        n=n-bob;
        b++;
        }
        else
        break;
        bob-=2;
       }
       if(a>b)
       return true;
       return false;
    }
}