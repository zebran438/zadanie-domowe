package pl.edu.wszib.java.strumienie;

import pl.edu.wszib.java.strumienie.model.Product;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Zadanie2 {
    // mam listę produktów
    // chcę produkty z kategorii "Elektronika" droższe niż 1000 zł
    // posortowane po cenie malejąco
    // w wyniku mają być tylko nazwy
    static void main() {
        List<Product> products = Arrays.asList(
                new Product("Laptop Dell", "Elektronika", 3500.00),
                new Product("Mysz Logitech", "Elektronika", 150.00),
                new Product("Monitor Samsung", "Elektronika", 1200.00),
                new Product("Klawiatura Razer", "Elektronika", 450.00),
                new Product("Smartfon iPhone", "Elektronika", 4500.00),
                new Product("Krzesło biurowe", "Meble", 800.00),
                new Product("Słuchawki Sony", "Elektronika", 350.00),
                new Product("Tablet Samsung", "Elektronika", 2200.00),
                new Product("Biurko", "Meble", 1500.00),
                new Product("Drukarka HP", "Elektronika", 900.00)
        );

        Zadanie2 zadanie = new Zadanie2();
        List<String> result = zadanie.getExpensiveElectronics(products);

        System.out.println(result);
    }

    public List<String> getExpensiveElectronics(List<Product> products) {
        return products.stream()
                .filter(p -> p.getCategory().equals("Elektronika"))
                .filter(p -> p.getPrice() > 1000)
                .sorted(Comparator.comparing(Product::getPrice).reversed())
                .map(Product::getName)
                .toList();
    }
}
