class Solution {
    public long appealSum(String s) {
        long a=0,b=0;
        int[] c=new int[26];
        Arrays.fill(c,-1);
        for(int d=0;d<s.length();d++){
            int e=s.charAt(d)-'a';
            b+=d-c[e];
            a+=b;
            c[e]=d;
        }
        return a;
    }
}