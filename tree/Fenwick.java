package tree;

public class Fenwick {
    private int[] t;
    private int n;

    public Fenwick(int size) {
        n = size;
        t = new int[n + 1];
    }

    public void build(int[] a) {
        for (int i = 0; i < a.length; i++) {
            update(i, a[i]);
        }
    }

    public void update(int idx, int x) {
        int i = idx + 1;
        while (i <= n) {
            t[i] += x;
            i += i & -i;
        }
    }

    public int prefixSum(int idx) {
        int sum = 0;
        int i = idx + 1;
        while (i > 0) {
            sum += t[i];
            i -= i & -i;
        }
        return sum;
    }

    public int rangeSum(int l, int r) {
        if (l == 0) {
            return prefixSum(r);
        }
        return prefixSum(r) - prefixSum(l - 1);
    }
}
