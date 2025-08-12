import java.util.*;

public class SegmentTreeMin {
    static int n;
    static long[] arr;
    static long[] segmentTree;

    public static void buildTree(int idx, int l, int h) {
        if (l == h) {
            segmentTree[idx] = arr[l];
            return;
        }

        int mid = l + (h - l) / 2;
        buildTree(2 * idx + 1, l, mid);
        buildTree(2 * idx + 2, mid + 1, h);
        segmentTree[idx] = Math.min(segmentTree[2 * idx + 1], segmentTree[2 * idx + 2]);
    }

    public static long evaluate(int idx, int low, int high, int left, int right) {
        if (left <= low && high <= right) {
            return segmentTree[idx];
        } else if (high < left || low > right) {
            return Long.MAX_VALUE;
        } else {
            int mid = low + (high - low) / 2;
            return Math.min(
                evaluate(2 * idx + 1, low, mid, left, right),
                evaluate(2 * idx + 2, mid + 1, high, left, right)
            );
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int q = sc.nextInt();
        arr = new long[n];
        segmentTree = new long[10 * n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }

        buildTree(0, 0, n - 1);

        for (int i = 0; i < q; i++) {
            int l = sc.nextInt();
            int h = sc.nextInt();
            System.out.println(evaluate(0, 0, n - 1, l - 1, h - 1));
        }

        sc.close();
    }
}