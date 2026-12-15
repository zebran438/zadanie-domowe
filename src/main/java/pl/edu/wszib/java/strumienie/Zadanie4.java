package pl.edu.wszib.java.strumienie;

import pl.edu.wszib.java.strumienie.model.Order;
import pl.edu.wszib.java.strumienie.model.OrderItem;
import pl.edu.wszib.java.strumienie.model.ProductStats;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Zadanie4 {
    // mam listę zamówień, każde zamówienie ma listę produktów
    // biorę tylko zamówienia "ZREALIZOWANE"
    // dla każdej kategorii chcę 3 najczęściej zamawiane produkty
    // razem z liczbą zamówień
    static void main() {
        List<Order> orders = Arrays.asList(
                new Order("ORD001", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Mysz Logitech", "Elektronika", 2, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD002", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD003", "W TRAKCIE", Arrays.asList(
                        new OrderItem("Smartfon iPhone", "Elektronika", 1, 4500)
                )),
                new Order("ORD004", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 2, 1200),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Lampa LED", "Oświetlenie", 3, 120)
                )),
                new Order("ORD005", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800),
                        new OrderItem("Lampa LED", "Oświetlenie", 2, 120)
                )),
                new Order("ORD006", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 1, 150),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD007", "ANULOWANE", Arrays.asList(
                        new OrderItem("Tablet Samsung", "Elektronika", 1, 2200)
                )),
                new Order("ORD008", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Lampa LED", "Oświetlenie", 1, 120),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                )),
                new Order("ORD009", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 3, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD010", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                ))
        );

        Zadanie4 zadanie = new Zadanie4();
        Map<String, List<ProductStats>> result = zadanie.getTopProductsByCategory(orders);

        result.forEach((category, products) ->
                System.out.println(category + " = " + products));
    }

    public Map<String, List<ProductStats>> getTopProductsByCategory(List<Order> orders) {
        // kategoria -> (nazwa produktu -> liczba wystąpień)
        // LinkedHashMap pamięta kolejność dodania, więc przy remisie wygrywa produkt,
        // który pojawił się wcześniej w zamówieniach
        Map<String, Map<String, Long>> counted = orders.stream()
                .filter(o -> o.getStatus().equals("ZREALIZOWANE"))
                .flatMap(o -> o.getItems().stream())
                .collect(Collectors.groupingBy(
                        OrderItem::getCategory,
                        Collectors.groupingBy(
                                OrderItem::getProductName,
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                ));

        return counted.entrySet().stream()
                .collect(Collectors.toMap(
                        e -> e.getKey(),
                        e -> getTop3(e.getValue())
                ));
    }

    private List<ProductStats> getTop3(Map<String, Long> products) {
        return products.entrySet().stream()
                .map(e -> new ProductStats(e.getKey(), e.getValue()))
                .sorted(Comparator.comparing(ProductStats::getOrderCount).reversed())
                .limit(3)
                .toList();
    }
}
