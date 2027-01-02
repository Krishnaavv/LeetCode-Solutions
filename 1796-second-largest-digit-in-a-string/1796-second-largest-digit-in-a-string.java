class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secondMax = -1;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int num = ch - '0';

                if (num > max) {
                    secondMax = max;
                    max = num;
                } 
                else if (num < max && num > secondMax) {
                    secondMax = num;
                }
            }
        }

        return secondMax;
    }
}