package laba5;

public class Exersice3 {
    int a;
    int b;

    Exersice3() {
        a = 0;
        b = 0;
    }

    Exersice3(int x) {
        a = x;
        b = 0;
    }

    Exersice3(int x, int y) {
        a = x;
        b = y;
    }
 // метод main добавил, чтобы продемонстрировать работу
    public static void main(String[] args) {
    	Exersice3 obj1 = new Exersice3();
        Exersice3 obj2 = new Exersice3(5);
        Exersice3 obj3 = new Exersice3(3, 7);

        System.out.println(obj1.a + " " + obj1.b);
        System.out.println(obj2.a + " " + obj2.b);
        System.out.println(obj3.a + " " + obj3.b);
    }
}

