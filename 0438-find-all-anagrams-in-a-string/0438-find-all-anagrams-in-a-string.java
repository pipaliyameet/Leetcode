class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        
        List<Integer> li = new ArrayList<>();

        int n = s.length(), m = p.length();

        if (m > n) return li;

        int[] a = new int[26];
        int[] b = new int[26];

        for (int i = 0; i < m; i++) {
            a[s.charAt(i) - 'a']++;
            b[p.charAt(i) - 'a']++;
        }

        for (int i = 0; i <= n - m; i++) {

            if (Arrays.equals(a, b)) li.add(i);

            if (i < n - m) {
                a[s.charAt(i) - 'a']--;
                a[s.charAt(i + m) - 'a']++;
            }
        }

        return li;
    }
}