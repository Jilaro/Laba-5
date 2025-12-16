package laba5;

public class Exersice4 {
    char ch;
    int num;

    Exersice4(int n, char c) {
        num = n;
        ch = c;
    }

    Exersice4(double d) {
        ch = (char) ((int) d);
        num = (int) ((d - (int) d) * 100);
    }
 // метод main добавил чтобы продемонстрировать работу
    public static void main(String[] args) {
    	Exersice4 obj1 = new Exersice4(10, 'B');
    	Exersice4 obj2 = new Exersice4(65.12);

        System.out.println("obj1: " + obj1.ch + " " + obj1.num);
        System.out.println("obj2: " + obj2.ch + " " + obj2.num);
    }
}

