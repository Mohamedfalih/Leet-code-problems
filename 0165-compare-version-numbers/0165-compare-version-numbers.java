class Solution {
    public int compareVersion(String version1, String version2) {
        
        int v1 = 0;
        int v2 = 0;

        while(v1 < version1.length() || v2 < version2.length()){

            int n1 = 0;
            int n2 = 0;

            while(v1 < version1.length() && version1.charAt(v1) != '.'){
                n1 = n1 * 10 + (version1.charAt(v1) - '0');
                v1++;
            }

            while(v2 < version2.length() && version2.charAt(v2) != '.'){
                n2 = n2 * 10 + (version2.charAt(v2) - '0');
                v2++;
            }
            if(n1 < n2)
                return -1;
            
            if(n1 > n2)
                return 1;
            
            v1++;
            v2++;
        }
        return 0;
    }
}