package pl.edu.wszib.java.strumienie;

import pl.edu.wszib.java.strumienie.model.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Zadanie3 {
    // mam listę pracowników
    // chcę policzyć średnią pensję w każdym dziale
    // zostawić tylko działy ze średnią powyżej 5000 zł
    // i zaokrąglić średnią do 2 miejsc po przecinku
    static void main() {
        List<Employee> employees = Arrays.asList(
                new Employee("Anna Kowalska", "IT", 8000.00),
                new Employee("Jan Nowak", "IT", 7500.00),
                new Employee("Maria Wiśniewska", "HR", 4500.00),
                new Employee("Piotr Zieliński", "IT", 9000.00),
                new Employee("Katarzyna Lewandowska", "HR", 4800.00),
                new Employee("Tomasz Kamiński", "Sprzedaż", 5500.00),
                new Employee("Agnieszka Wójcik", "Sprzedaż", 6000.00),
                new Employee("Michał Kowalczyk", "IT", 8500.00),
                new Employee("Ewa Szymańska", "HR", 5000.00),
                new Employee("Paweł Dąbrowski", "Sprzedaż", 5800.00),
                new Employee("Magdalena Król", "Marketing", 6500.00),
                new Employee("Krzysztof Piotrowski", "Marketing", 7000.00),
                new Employee("Joanna Grabowska", "HR", 4200.00),
                new Employee("Adam Pawlak", "Sprzedaż", 6200.00)
        );

        Zadanie3 zadanie = new Zadanie3();
        Map<String, Double> result = zadanie.getHighPayingDepartments(employees);

        System.out.println(result);
    }

    public Map<String, Double> getHighPayingDepartments(List<Employee> employees) {
        // dział -> średnia pensja
        Map<String, Double> averages = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));

        // mapa nie ma metody stream(), dlatego biorę entrySet() czyli pary klucz-wartość
        return averages.entrySet().stream()
                .filter(e -> e.getValue() > 5000)
                .collect(Collectors.toMap(
                        e -> e.getKey(),
                        e -> Math.round(e.getValue() * 100.0) / 100.0
                ));
    }
}
