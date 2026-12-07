class Solution {
    public int minimumBuckets(String hamsters) {
        int len=hamsters.length();
        char[] ham=new char[len];
        for(int i=0;i<len;i++){
            ham[i]=hamsters.charAt(i);
        }
        int min=0;
        for(int i=0;i<len;i++){
            if(ham[i]=='H'){
                if(i>0 &&ham[i-1]=='B'){
                   continue;
                }
                if(i+1<len && ham[i+1]=='.'){
                    ham[i+1]='B';
                    min++;
                }
                else if(i>0 && ham[i-1]=='.'){
                   ham[i-1]='B';
                   min++;
                }
                else{
                    return -1;
                }
            }
        }
        return min;
    }
}