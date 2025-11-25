package serv;

import tree.Fenwick;

public class Service {

    public static void demonstrateFunctions(Fenwick fw, int[] array) throws Exception {
        byte[] buffer = new byte[100];

        System.out.println("\n--- void build(int[] arr) - построение по массиву ---");
        fw.build(array);

        System.out.print("Массив: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("\nint prefixSum(int index) - сумма от 0 до index");
        for (int i = 0; i < array.length; i++) {
            System.out.println("prefixSum(" + i + ") = " + fw.prefixSum(i) + " (сумма от 0 до " + i + ")");
        }

        System.out.println("\nint rangeSum(int left, int right) - сумма на отрезке");
        System.out.println("rangeSum(0, " + (array.length-1) + ") = " + fw.rangeSum(0, array.length-1) + " (вся сумма)");
        if (array.length > 1) {
            System.out.println("rangeSum(1, " + (array.length-1) + ") = " + fw.rangeSum(1, array.length-1) + " (без первого)");
        }


        System.out.print("\nХотите ввести свой отрезок? (1-да, 0-нет): ");
        System.in.read(buffer);
        if ("1".equals(new String(buffer).trim())) {
            System.out.print("Введите левую границу: ");
            System.in.read(buffer);
            int left = Integer.parseInt(new String(buffer).trim());

            System.out.print("Введите правую границу: ");
            System.in.read(buffer);
            int right = Integer.parseInt(new String(buffer).trim());

            System.out.println("rangeSum(" + left + ", " + right + ") = " + fw.rangeSum(left, right));
        }

        System.out.println("\nvoid update(int index, int delta) - обновление элемента");
        System.out.print("Введите индекс элемента для обновления: ");
        System.in.read(buffer);
        int index = Integer.parseInt(new String(buffer).trim());

        System.out.print("Введите значение для добавления (delta): ");
        System.in.read(buffer);
        int delta = Integer.parseInt(new String(buffer).trim());

        System.out.println("Выполняем: update(" + index + ", " + delta + ")");
        fw.update(index, delta);

        System.out.println("После обновления:");
        System.out.println("prefixSum(" + index + ") = " + fw.prefixSum(index));
        System.out.println("rangeSum(0, " + (array.length-1) + ") = " + fw.rangeSum(0, array.length-1));
    }
}