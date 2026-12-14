import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Catalog {
    private final Map<String, Product> items = new HashMap<>();

    public void add(Product x) {
        if (x == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        if (items.containsKey(x.getSku())) {
            throw new IllegalArgumentException("Товар с артикулом уже существует: " + x.getSku());
        }
        items.put(x.getSku(), x);
    }

    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(items.get(sku));
    }

    public boolean remove(String sku) {
        return items.remove(sku) != null;
    }

    public List<Product> getAll() {
        return new ArrayList<>(items.values());
    }

    public List<String> namesInStock(String category) {
        return items.values().stream()
                .filter(p -> p.getCategory().equals(category) && p.getQuantity() > 0)
                .sorted(Comparator.comparingLong(Product::getPriceKopecks))
                .map(Product::getName)
                .toList();
    }

    public Map<String, List<Product>> groupByCategory() {
        return items.values().stream()
                .collect(Collectors.groupingBy(Product::getCategory));
    }
}