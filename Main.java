import serv.Service;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Дерево Фенвика");

        byte[] buffer = new byte[100];
        System.out.print("Введите размер массива: ");
        System.in.read(buffer);
        int n = Integer.parseInt(new String(buffer).trim());

        int[] a = new int[n];
        System.out.println("Введите " + n + " чисел:");

        for (int i = 0; i < n; i++) {
            System.in.read(buffer);
            a[i] = Integer.parseInt(new String(buffer).trim());
        }

        tree.Fenwick fw = new tree.Fenwick(n);

        Service.demonstrateFunctions(fw, a);
    }
}