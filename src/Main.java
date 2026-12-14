import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();

        catalog.add(new Product("sku-01", "Клавиатура", "Электроника", 450_000, 10));
        catalog.add(new Product("sku-02", "Мышь", "Электроника", 150_000, 25));
        catalog.add(new Product("sku-03", "Монитор", "Электроника", 2_500_000, 0));
        catalog.add(new Product("sku-04", "Кофе в зёрнах", "Продукты", 120_000, 15));
        catalog.add(new Product("sku-05", "Китайский чай", "Продукты", 200_000, 30));
        catalog.add(new Product("sku-06", "Кружка", "Посуда", 60_000, 8));

        List<Product> all = catalog.getAll();
        System.out.println("Все товары (" + all.size() + "):");
        all.forEach(System.out::println);

        System.out.println("\nПоиск sku-02: " + catalog.findBySku("sku-02"));
        System.out.println("Поиск sku-99: " + catalog.findBySku("sku-99"));

        System.out.println("\nЭлектроника в наличии (по возрастанию цены): "
                + catalog.namesInStock("Электроника"));

        System.out.println("\nГруппировка по категориям:");
        Map<String, List<Product>> grouped = catalog.groupByCategory();
        grouped.forEach((cat, list) -> System.out.println(cat + " -> " + list));

        System.out.println("\nУдаление sku-06: " + catalog.remove("sku-06"));
        System.out.println("Повторное удаление sku-06: " + catalog.remove("sku-06"));

        try {
            new Product("sku-07", "Брак", "Электроника", -100, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("\nПоймана ошибка конструктора: " + e.getMessage());
        }

        try {
            catalog.add(new Product("sku-01", "Другая клавиатура", "Электроника", 300_000, 2));
        } catch (IllegalArgumentException e) {
            System.out.println("Поймана ошибка дубликата: " + e.getMessage());
        }
    }
}