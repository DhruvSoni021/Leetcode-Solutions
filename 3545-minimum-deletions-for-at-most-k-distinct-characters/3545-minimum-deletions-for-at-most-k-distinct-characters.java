class Solution {
    public int minDeletion(String s, int k) {
        int [] freq = new int[26];
        int distinct =0;
        for(int i=0;i<s.length();i++)
        {
            if(freq[s.charAt(i)-'a']==0) distinct++;
            freq[s.charAt(i)-'a']++;
        }
        int toRemove = distinct - k;
        if(toRemove<=0) return 0;

        Arrays.sort(freq);
        int deletion = 0;
        int start  = 26-distinct;
        for(int i=0;i<toRemove;i++)
        {
            deletion +=freq[start+i];
        }
        return deletion;
    }
}