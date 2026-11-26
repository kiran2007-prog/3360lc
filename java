class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
        if(n>=10 && n<19) return true;
        if(n>26 && n<=30) return true;
        if(n>30 &&n<34) return true;
        if(n>=40 && n<=44) return true;
        if(n>48 && n<=53) return true;
        else return false;

    }
}
