import java.util.ArrayList;
import java.util.Random;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        int[] sizes = {1_000, 10_000, 100_000};
        int k = 1_000_000;
        int runs = 10;
        Random random = new Random(42);
        Timer timer = new Timer();

        System.out.printf("%8s %15s %18s%n",
                "N", "BST avg (ms)", "TreeMap avg (ms)");

        for (int n : sizes) {
            long bstTotal = 0;
            long mapTotal = 0;

            for (int run = 0; run < runs; run++) {
                Integer[] numbers = new Integer[n];
                TreeMap<Integer, Integer> map = new TreeMap<>();
                ArrayList<Integer> queries = new ArrayList<>();
                BinarySearchTree bst = new BinarySearchTree();

                for (int i = 0; i < n; i++) {
                    numbers[i] = random.nextInt(k) + 1;
                    map.put(numbers[i], numbers[i]);
                }

                for (Integer number : numbers) {
                    queries.add(number);
                    bst.insert(number);
                }

                long nodesVisited = 0;
                timer.start();
                for (Integer number : queries) {
                    nodesVisited += bst.find(number);
                }
                bstTotal += timer.stop();

                int mapHits = 0;
                timer.start();
                for (Integer number : queries) {
                    if (map.get(number) != null) {
                        mapHits++;
                    }
                }
                mapTotal += timer.stop();

                if (nodesVisited < n || mapHits != n) {
                    throw new AssertionError("Unexpected lookup results.");
                }
            }

            double bstAverage = (double) bstTotal / runs;
            double mapAverage = (double) mapTotal / runs;

            System.out.printf("%8d %15.3f %18.3f%n",
                    n, bstAverage, mapAverage);
        }
    }
}