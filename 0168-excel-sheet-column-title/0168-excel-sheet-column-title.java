class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder result = new StringBuilder();

        while (columnNumber > 0) {
            // Find the current letter (0 -> A, ..., 25 -> Z)
            int letterIndex = (columnNumber - 1) % 26;
            result.append((char) ('A' + letterIndex));
            columnNumber = (columnNumber - 1) / 26;
        }

        return result.reverse().toString();
    }
}