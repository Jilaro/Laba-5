package laba5;

public class Exersice5 {
    private int value;

    Exersice5() {
        value = 0;
    }

    Exersice5(int v) {
        setValue(v);
    }

    public void setValue() {
        value = 0;
    }

    public void setValue(int v) {
        value = Math.min(v, 100);
    }

    public int getValue() {
        return value;
    }
 // метод main добавил, чтобы продемонстрировать работу
    public static void main(String[] args) {
    	Exersice5 obj = new Exersice5(150);
        System.out.println("Значение: " + obj.getValue());

        obj.setValue(80);
        System.out.println("Значение: " + obj.getValue());

        obj.setValue();
        System.out.println("Значение: " + obj.getValue());
    }
}
