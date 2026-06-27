import java.util.ArrayList;

public class PatternFinder {

    public static ArrayList<Integer> findPatternWithinText(String text) {
        int textLength;
        int position;
        int state;
        ArrayList<Integer> listOfLocations;
        int[][] table;

        table = new int[6][4];
        table[0][3] = 1;
        table[3][3] = 4;
        table[1][0] = 2;
        table[2][0] = 3;
        table[4][0] = 5;
        table[1][3] = 1;
        table[2][3] = 1;
        table[4][3] = 1;
        table[5][0] = 3;
        table[5][3] = 1;

        listOfLocations = new ArrayList<>();
        textLength = text.length();

        state = 0;
        for (position = 0; position < textLength; position++) {
            if (text.charAt(position) == 'A') { state = table[state][0]; }
            else if (text.charAt(position) == 'T') { state = table[state][3]; }
            else state = 0;
            if (5 == state) {
                listOfLocations.add(position-4);
            }
        }

        return listOfLocations;
    }

    public static void main(String[] args) {
        String text = "AGTAATACTATAGGTAATAATA";
        ArrayList<Integer> locations = findPatternWithinText(text);
        System.out.println("Pattern found in text starting at the following indices: " + locations);
    }
}
