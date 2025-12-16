package laba5;

public class Exersice6 {
    private int min;
    private int max;

    Exersice6(int a, int b) {
        min = Math.min(a, b);
        max = Math.max(a, b);
    }

    public void update(int a) {
        update(a, a);
    }

    public void update(int a, int b) {
        min = Math.min(min, Math.min(a, b));
        max = Math.max(max, Math.max(a, b));
    }

    public void print() {
        System.out.println("Min: " + min + ", Max: " + max);
    }
 // метод main добавил, чтобы продемонстрировать работу
    public static void main(String[] args) {
    	Exersice6 obj = new Exersice6(5, 10);
        obj.print();

        obj.update(3);
        obj.print();

        obj.update(20, 1);
        obj.print();
    }
}

