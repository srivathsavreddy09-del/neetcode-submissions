class Solution {
    public String longestPalindrome(String s) {
        int []dp=new int[s.length()-1];
        String r="";
        for(int i=0;i<s.length();i++){
             for(int j = i; j < s.length(); j++) {
                String sub=s.substring(i,j+1);
                if(ispal(sub)&&sub.length()>r.length())r=sub;
             }
        }
        return r;
    }
    public static boolean ispal(String s){
         int left = 0;
        int right = s.length() - 1;

        while(left < right) {

            if(s.charAt(left) != s.charAt(right))
                return false;

            left++;
            right--;
        }

        return true;
    }
}
