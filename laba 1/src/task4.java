import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        String shopName = "Магазин 'Продукты 24'";
        String[] products = {"хлеб", "молоко", "курица", "картошка", "сок", "сосиски"};
        double[] prices = {45.50, 89.90, 320.00, 55.00, 120.75, 280.30};
        var bought = new int[products.length];

        double balance = 1000.0;
        final double MAX_TOP_UP = 99999999;
        boolean isRunning = true;
        System.out.println(shopName);

        menu:
        while (isRunning) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Проверить баланс");
            System.out.println("2 - Купить товар");
            System.out.println("3 - Осмотреть товар");
            System.out.println("4 - Выйти из магазина");
            System.out.println("5 - Показать покупки");
            System.out.println("6 - Пополнить баланс");
            System.out.print("Введите номер меню: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: нужно ввести число.");
                scanner.next();
                continue menu;
            }
            int menu = scanner.nextInt();

            switch (menu) {
                case 1:
                    System.out.printf("Ваш текущий баланс: %.2f руб.%n", balance);
                    break;

                case 2:
                    System.out.println("Доступные товары для покупки:");
                    for (int i = 0; i < products.length; i++) {
                        System.out.printf("%d. %s - %.2f руб.%n", (i + 1), products[i], prices[i]);
                    }

                    System.out.print("Введите номер товара для покупки: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Ошибка: нужно ввести число.");
                        scanner.next();
                        continue menu;
                    }
                    int productChoice = scanner.nextInt();

                    if (productChoice >= 1 && productChoice <= products.length) {
                        int index = productChoice - 1;

                        System.out.print("Введите количество: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("Ошибка: нужно ввести число.");
                            scanner.next();
                            continue menu;
                        }
                        int quantity = scanner.nextInt();

                        if (quantity > 0) {
                            double totalCost = prices[index] * quantity;

                            if (balance >= totalCost) {
                                balance -= totalCost;
                                bought[index] += quantity;
                                System.out.printf("Вы купили: %s x %d%n", products[index], quantity);
                                System.out.printf("Стоимость покупки: %.2f руб.%n", totalCost);
                                System.out.printf("Остаток на балансе: %.2f руб.%n", balance);
                            } else {
                                System.out.println("Ошибка: недостаточно средств!");
                                System.out.printf("Требуется: %.2f руб., у вас: %.2f руб.%n", totalCost, balance);
                            }
                        } else {
                            System.out.println("Количество должно быть больше нуля.");
                        }
                    } else {
                        System.out.println("Неверный номер товара.");
                    }
                    break;

                case 3:
                    System.out.println("Осмотр товаров:");
                    for (int i = 0; i < products.length; i++) {
                        System.out.printf("- %s (%.2f руб.)%n", products[i], prices[i]);
                    }
                    break;

                case 4:
                    isRunning = false;
                    System.out.println("Выход из магазина. До свидания!");
                    break menu;

                case 5:
                    System.out.println("Ваши покупки:");
                    double spent = 0;
                    int number = 0;
                    for (int amount : bought) {
                        number++;
                        if (amount == 0) {
                            continue;
                        }
                        double cost = prices[number - 1] * amount;
                        spent += cost;
                        System.out.printf("- %s x %d = %.2f руб.%n", products[number - 1], amount, cost);
                    }
                    if (spent == 0) {
                        System.out.println("Вы пока ничего не купили.");
                    } else {
                        System.out.printf("Всего потрачено: %.2f руб.%n", spent);
                    }
                    break;

                case 6:
                    double money;
                    do {
                        System.out.print("Введите сумму пополнения: ");
                        while (!scanner.hasNextDouble()) {
                            System.out.print("Ошибка: нужно ввести число. Повторите: ");
                            scanner.next();
                        }
                        money = scanner.nextDouble();
                        if (!(money > 0)) {
                            System.out.println("Сумма должна быть больше нуля.");
                        } else if (money > MAX_TOP_UP) {
                            System.out.println("Слишком большая сумма");
                        }
                    } while (!(money > 0 && money <= MAX_TOP_UP));
                    balance += money;
                    System.out.printf("Баланс пополнен. Теперь на счету: %.2f руб.%n", balance);
                    break;

                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
        scanner.close();
    }
}