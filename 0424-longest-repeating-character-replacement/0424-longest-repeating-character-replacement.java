class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int n = s.length();
        int i =0 ;
        int j = i;
        int ans =0;
        int maxfreq = 0;
        while(j<n){
            char ch =s.charAt(j);
            map.put(ch , map.getOrDefault(ch, 0)+1);
            maxfreq = Math.max(maxfreq , map.get(ch));
            while((j-i+1) - maxfreq > k){
                char left = s.charAt(i);
                map.put(left , map.get(left) -1);
                i++;
            }
            ans = Math.max(ans , (j-i+1));
            j++;
            
        }
        return ans;
    }
}