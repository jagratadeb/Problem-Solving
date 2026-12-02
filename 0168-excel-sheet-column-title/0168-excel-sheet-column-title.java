class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder str = new StringBuilder();

        while(columnNumber > 0){
            int row = (columnNumber - 1) % 26;
            str.append((char)(row + 'A'));
            columnNumber = (columnNumber - 1)/26;
        }

        return str.reverse().toString();
    }
}