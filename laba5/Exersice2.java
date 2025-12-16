package laba5;

public class Exersice2 {
    char start;
    char end;

    public void printRange() {
        for (char c = start; c <= end; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
 // метод main добавил, чтобы продемонстрировать работу
    public static void main(String[] args) {
    	Exersice2 range = new Exersice2();
        range.start = 'A';
        range.end = 'D';
        range.printRange();
    }
}

