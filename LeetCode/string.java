class Solution {
    public String reverseWords(String s) {

        ArrayList<String> list = new ArrayList<>();

        int i = 0;
        int n = s.length();

        // Skip spaces at beginning
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Extract words
        while (i < n) {

            StringBuilder word = new StringBuilder();

            while (i < n && s.charAt(i) != ' ') {
                word.append(s.charAt(i));
                i++;
            }

            list.add(word.toString());

            // Skip extra spaces
            while (i < n && s.charAt(i) == ' ') {
                i++;
            }
        }

        // Traverse ArrayList backwards
        StringBuilder ans = new StringBuilder();

        for (int j = list.size() - 1; j >= 0; j--) {
            ans.append(list.get(j));

            if (j != 0) {
                ans.append(" ");
            }
        }

        return ans.toString();
    }
}
