public class task2 {
    public static void main(String[] args) {
        final String SHOP_NAME = "Магазин 'Продукты 24'";
        String[] products = {"хлеб", "молоко", "курица", "картошка", "сок", "сосиски"};
        double[] prices = {45.50, 89.90, 320.00, 55.00, 120.75, 280.30};
        int[] bought = new int[products.length];
        int productCount = products.length;
        double balance = 1000.0;
        boolean isRunning = true;

        var total = 0.0;
        var visitors = 0;
        var isOpen = true;

        System.out.println(SHOP_NAME);
        System.out.println("Количество товаров: " + productCount);
        System.out.println("Баланс: " + balance);
        System.out.println("Покупатель в магазине: " + isRunning + ", магазин открыт: " + isOpen);
        for (int i = 0; i < productCount; i++) {
            System.out.println((i + 1) + ". " + products[i] + " - " + prices[i] + " руб.");
        }
        System.out.println("Покупок: " + bought.length + ", сумма: " + total + ", посетителей: " + visitors);
    }
}
