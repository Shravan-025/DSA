class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int max2 = -1;

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);

            if('0'<='c' && c<='9'){
                int n = c - '0'; 
                if(n>max){
                    max2 = max;
                    max = n;
                }
                else if(n>max2 && n<max){
                    max2 = n;
                }
                else continue;
            }
        }

        return max2;
    }
}