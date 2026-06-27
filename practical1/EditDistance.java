public class EditDistance {

    private static void printRow(int[] row) {
        System.out.print("[" + row[0]);
        for (int j = 1; j < row.length; j++) System.out.print("," + row[j]);
        System.out.println("]");
    }

    // Space-optimized edit distance using only 2 rows of length (n+1)
    public static int editDistance(String a, String b, boolean showTable) {
        String aExtended = "_" + (a == null ? "" : a);
        String bExtended = "_" + (b == null ? "" : b);

        int numberOfRows = aExtended.length();
        int numberOfColumns = bExtended.length();

        int[] prev = new int[numberOfColumns];
        int[] curr = new int[numberOfColumns];

        // Base row: DP[0][j] = j
        for (int j = 0; j < numberOfColumns; j++) prev[j] = j;
        if (showTable) printRow(prev);

        for (int i = 1; i < numberOfRows; i++) {
            curr[0] = i;
            char ca = aExtended.charAt(i);
            for (int j = 1; j < numberOfColumns; j++) {
                char cb = bExtended.charAt(j);
                int north     = prev[j] + 1;
                int west      = curr[j - 1] + 1;
                int northwest = prev[j - 1] + ((ca == cb) ? 0 : 1);
                curr[j] = Math.min(north, Math.min(west, northwest));
            }
            if (showTable) printRow(curr);
            // Rotate rows
            int[] tmp = prev; prev = curr; curr = tmp;
        }

        return prev[numberOfColumns - 1];
    }

    public static void main(String[] args) {
        String word1 = "book";
        String word2 = "loot";
        int ed = editDistance(word1, word2, true);
        System.out.println("ed(" + word1 + "," + word2 + ") = " + ed);
    }
}
