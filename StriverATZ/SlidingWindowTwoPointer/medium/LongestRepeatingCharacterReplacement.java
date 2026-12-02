public class LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        int[] freq=new int[26];
        int countMax=0;
        int max=0;
        int left=0;
        int n=s.length();


        for (int i=0;i<n;i++){
            int idx=s.charAt(i)-'A';
            freq[idx]+=1;
            countMax=Math.max(countMax,freq[idx]);
            while((i-left+1)-countMax > k){
                char lc=s.charAt(left);
                int id=lc-'A';
                freq[id]-=1;
                left++;
            }
            max=Math.max(max,(i-left+1));
        }

        return max;
    }
}
