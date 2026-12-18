public class task3 {
    public static void main(String[] args) {
        int price = 100;
        int count = 5;
        double discount = 30;
        boolean available = true;
        int sum = price * count;
        double finalPrice = sum - (sum * discount) / 100;

        System.out.println("=== Арифметические операции ===");
        System.out.println("cумма: " + sum);
        System.out.println("цена со скидкой: " + finalPrice);
        System.out.println("price + 50 = " + (price + 50));
        System.out.println("price - 20 = " + (price - 20));
        System.out.println("price * 2 = " + (price * 2));
        System.out.println("price / 2 = " + (price / 2));
        System.out.println("price % 3 = " + (price % 3));
        System.out.println("7 / 2 = " + (7 / 2) + ", 7 / 2.0 = " + (7 / 2.0));
        System.out.println("10.5 % 3 = " + (10.5 % 3));
        int refund = -price;
        int plus = +count;
        System.out.println("унарный минус: " + refund + ", унарный плюс: " + plus);

        System.out.println("\n=== Инкремент и декремент ===");
        int visitors = 5;
        System.out.println("visitors++ вернул " + visitors++ + ", теперь " + visitors);
        System.out.println("++visitors вернул " + ++visitors + ", теперь " + visitors);
        System.out.println("visitors-- вернул " + visitors-- + ", теперь " + visitors);
        System.out.println("--visitors вернул " + --visitors + ", теперь " + visitors);

        System.out.println("\n=== Операции отношения ===");
        System.out.println("price > 50: " + (price > 50));
        System.out.println("price < 50: " + (price < 50));
        System.out.println("price >= 100: " + (price >= 100));
        System.out.println("price <= 99: " + (price <= 99));
        System.out.println("price == 100: " + (price == 100));
        System.out.println("price != 200: " + (price != 200));

        System.out.println("\n=== Логические операции ===");
        boolean empty = count == 0;
        System.out.println("available && count > 0: " + (available && count > 0));
        System.out.println("available || count == 0: " + (available || count == 0));
        System.out.println("!available: " + !available);
        System.out.println("available & empty: " + (available & empty));
        System.out.println("available | empty: " + (available | empty));
        System.out.println("available ^ empty: " + (available ^ empty));
        int zero = 0;
        boolean safe = zero != 0 && 10 / zero > 1;
        System.out.println("zero != 0 && 10 / zero > 1: " + safe + " (деления на ноль нет)");

        System.out.println("\n=== Поразрядные операции ===");
        int a = 12; // 1100
        int b = 10; // 1010
        System.out.println("12 & 10 = " + (a & b) + " (" + Integer.toBinaryString(a & b) + ")");
        System.out.println("12 | 10 = " + (a | b) + " (" + Integer.toBinaryString(a | b) + ")");
        System.out.println("12 ^ 10 = " + (a ^ b) + " (" + Integer.toBinaryString(a ^ b) + ")");
        System.out.println("~12 = " + (~a));
        System.out.println("5 << 2 = " + (5 << 2));
        System.out.println("40 >> 3 = " + (40 >> 3));
        System.out.println("-16 >> 2 = " + (-16 >> 2));
        System.out.println("-16 >>> 28 = " + (-16 >>> 28));

        System.out.println("\n=== Присваивание и составные операции ===");
        int p1, p2, p3;
        p1 = p2 = p3 = price;
        System.out.println("p1 = " + p1 + ", p2 = " + p2 + ", p3 = " + p3);
        price += 50;
        System.out.println("price += 50 -> " + price);
        price -= 20;
        System.out.println("price -= 20 -> " + price);
        price *= 2;
        System.out.println("price *= 2 -> " + price);
        price /= 4;
        System.out.println("price /= 4 -> " + price);
        price %= 7;
        System.out.println("price %= 7 -> " + price);
        int bits = 6;
        bits &= 3;
        System.out.println("6 &= 3 -> " + bits);
        bits |= 8;
        System.out.println("|= 8 -> " + bits);
        bits ^= 5;
        System.out.println("^= 5 -> " + bits);
        bits <<= 2;
        System.out.println("<<= 2 -> " + bits);
        bits >>= 1;
        System.out.println(">>= 1 -> " + bits);
        int neg = -8;
        neg >>>= 28;
        System.out.println("-8 >>>= 28 -> " + neg);
        count++;
        System.out.println("кол-во: " + count);

        System.out.println("\n=== Приведение и продвижение типов ===");
        byte b1 = 50;
        byte b2 = 100;
        int mul = b1 * b2;
        byte cut = (byte) (b1 * b2);
        int whole = (int) 99.99;
        double half = (double) 5 / 2;
        System.out.println("byte * byte = " + mul + ", (byte) = " + cut);
        System.out.println("(int) 99.99 = " + whole + ", (double) 5 / 2 = " + half);

        System.out.println("\n=== Тернарная операция, приоритет, строки ===");
        String result = count > 0 ? "товар есть" : "товара нет";
        System.out.println(result);
        System.out.println("2 + 3 * 4 = " + (2 + 3 * 4));
        System.out.println("(2 + 3) * 4 = " + ((2 + 3) * 4));
        String check = "Чек: ";
        check += "товар x" + count + ", итого " + sum + " руб.";
        System.out.println(check);
    }
}