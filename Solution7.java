class Solution {
    public int firstUniqChar(String s) {
        for(int i=0;i<s.length();i++){
            int j;
            for( j=s.length()-1;j>=0;j--){
                if(i!=j && s.charAt(i)==s.charAt(j)){
                    break;
                }
                
        
            }
            if(j==-1)
                return i;
        }
        return -1;
    }
}
