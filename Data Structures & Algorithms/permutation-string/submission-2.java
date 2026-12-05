class Solution {

    public boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) return false;

        int[] arr = new int[26];
        int[] curr = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            arr[s1.charAt(i) - 'a']++;
            curr[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(arr, curr)) return true;

        for (int j = s1.length(); j < s2.length(); j++) {

            curr[s2.charAt(j) - 'a']++;

            curr[s2.charAt(j - s1.length()) - 'a']--;

            if (Arrays.equals(arr, curr)) return true;
        }

        return false;
    }
}