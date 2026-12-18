public class swap {
    public static void swapCounts(int[] counts, int a, int max) {
            int temp = counts[a];
            counts[a] = counts[max];
            counts[max] = temp;
    }


 public static void swapIds(int[] ids, int a, int max) {
            int temp = ids[a];
            ids[a] = ids[max];
            ids[max] = temp;
    }

}
