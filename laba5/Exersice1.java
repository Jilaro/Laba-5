package laba5;

public class Exersice1 {
	
    static class SymbolInfo {
        private char symbol;

        public void setSymbol(char symbol) {
            this.symbol = symbol;
        }

        public int getSymbolCode() {
            return (int) symbol;
        }

        public void printSymbolInfo() {
            System.out.println("Символ: " + symbol);
            System.out.println("Код символа: " + (int) symbol);
        }
    }
// метод main добавил, чтобы продемонстрировать работу
    public static void main(String[] args) {
        SymbolInfo obj = new SymbolInfo();
        obj.setSymbol('G');
        obj.printSymbolInfo();
    }
}

