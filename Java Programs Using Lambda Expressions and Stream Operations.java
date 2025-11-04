import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.util.Comparator;

// =================== PART A: Employee Sorting Using Lambda ===================
class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Salary: " + salary + ")";
    }
}

// =================== PART B: Student Filtering Using Streams ===================
class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + "%)";
    }
}

// =================== PART C: Product Dataset Using Stream Operations ===================
class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " - " + category + " ($" + price + ")";
    }
}

// =================== MAIN CLASS ===================
public class LambdaStreamDemo {

    public static void main(String[] args) {

        System.out.println("========== PART A: Sorting Employees ==========");
        sortEmployees();

        System.out.println("\n========== PART B: Filtering & Sorting Students ==========");
        filterStudents();

        System.out.println("\n========== PART C: Stream Operations on Products ==========");
        processProducts();
    }

    // ------------------ Part A ------------------
    public static void sortEmployees() {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 30, 55000),
            new Employee("Bob", 25, 40000),
            new Employee("Charlie", 28, 60000),
            new Employee("David", 35, 45000)
        );

        System.out.println("\nOriginal List:");
        employees.forEach(System.out::println);

        // Sort by name
        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        System.out.println("\nSorted by Name:");
        employees.forEach(System.out::println);

        // Sort by age (ascending)
        employees.sort((e1, e2) -> Integer.compare(e1.age, e2.age));
        System.out.println("\nSorted by Age:");
        employees.forEach(System.out::println);

        // Sort by salary (descending)
        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("\nSorted by Salary (Descending):");
        employees.forEach(System.out::println);
    }

    // ------------------ Part B ------------------
    public static void filterStudents() {
        List<Student> students = Arrays.asList(
            new Student("Riya", 85),
            new Student("Arjun", 70),
            new Student("Meera", 90),
            new Student("Kabir", 65),
            new Student("Sneha", 78)
        );

        System.out.println("\nAll Students:");
        students.forEach(System.out::println);

        // Filter students with marks > 75, sort by marks ascending
        List<Student> filtered = students.stream()
                .filter(s -> s.marks > 75) // Filter condition
                .sorted(Comparator.comparingDouble(s -> s.marks)) // Sort by marks
                .collect(Collectors.toList());

        System.out.println("\nFiltered Students (Marks > 75, Sorted by Marks):");
        filtered.forEach(System.out::println);

        // Display only names using map()
        System.out.println("\nNames of Filtered Students:");
        filtered.stream()
                .map(s -> s.name)
                .forEach(System.out::println);
    }

    // ------------------ Part C ------------------
    public static void processProducts() {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 75000, "Electronics"),
            new Product("Smartphone", 50000, "Electronics"),
            new Product("Table", 12000, "Furniture"),
            new Product("Chair", 5000, "Furniture"),
            new Product("Book", 400, "Stationery"),
            new Product("Pen", 50, "Stationery")
        );

        System.out.println("\nAll Products:");
        products.forEach(System.out::println);

        // Group products by category
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));

        System.out.println("\nGrouped Products by Category:");
        grouped.forEach((cat, list) -> {
            System.out.println(cat + ": " + list);
        });

        // Find the most expensive product in each category
        Map<String, Optional<Product>> maxPrice = products.stream()
                .collect(Collectors.groupingBy(
                    p -> p.category,
                    Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));

        System.out.println("\nMost Expensive Product in Each Category:");
        maxPrice.forEach((cat, prod) -> {
            System.out.println(cat + ": " + prod.get());
        });

        // Calculate the average price of all products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));

        System.out.println("\nAverage Price of All Products: " + avgPrice);
    }
}
