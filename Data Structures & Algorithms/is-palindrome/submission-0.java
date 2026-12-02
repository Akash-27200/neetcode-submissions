class Solution {
    public boolean isPalindrome(String s) {
        String[] sa=s.split(" ");
        String sas=String.join("",sa);
        String lower=s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int l=lower.length();
        for(int i=0;i<l/2;i++)
        {
            if(lower.charAt(i)!=lower.charAt(l-i-1))
            {
                return false;
            }
        }
        return true;
    }
}
