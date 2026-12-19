class Solution {
    public String shortestCompletingWord(String lp, String[] words) {
        String k = "";
        for (int i = 0; i < lp.length(); i++) {
            char c = lp.charAt(i);
            if (Character.isLetter(c)) {
                k += Character.toLowerCase(c);
            }
        }
        Map<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i < k.length(); i++) {
            char c = k.charAt(i);
            hm.put(c, hm.getOrDefault(c, 0) + 1);
        }
        String ans = "";

        for (int i = 0; i < words.length; i++) {

            String r = words[i].toLowerCase();
            HashMap<Character, Integer> temp = new HashMap<>(hm);

            for (char c : r.toCharArray()) {

                if (temp.getOrDefault(c, 0) > 0) {
                    temp.put(c, temp.get(c) - 1);
                }
            }

            boolean valid = true;

            for (int val : temp.values()) {
                if (val > 0) {
                    valid = false;
                    break;
                }
            }

            if (valid && (ans.equals("") || words[i].length() < ans.length())) {
                ans = words[i];
            }
        }

        return ans;

    }
}