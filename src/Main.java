import entities.Customer;
import entities.Order;
import entities.Product;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //LISTA DI PRODOTTI
        List<Product> productList = new ArrayList<>();

        productList.add(new Product(1, "Il Nome della Rosa", "Book", 65.00));
        productList.add(new Product(2, "Il Codice Da Vinci", "Book", 70.00));
        productList.add(new Product(3, "Il Silmarillion", "Book", 80.00));
        productList.add(new Product(4, "Harry Potter e la Pietra Filosofale", "Book", 75.00));
        productList.add(new Product(5, "Kit di Accessori per la Scuola", "Boy", 120.00));

        //LISTA DI CLIENTI
        List<Customer> customerList = new ArrayList<>();
        Customer customer1 = new Customer(1, "Luca Rossi", 2);
        Customer customer2 = new Customer(2, "Giulia Bianchi", 1);
        Customer customer3 = new Customer(3, "Marco Verdi", 3);

        customerList.add(customer1);
        customerList.add(customer2);
        customerList.add(customer3);

        //LISTA ORDINI
        List<Order> orderList = new ArrayList<>();

        orderList.add(new Order(1, "delivered", LocalDate.now(), LocalDate.now().plusDays(5), Collections.singletonList(productList.get(3)), customerList.get(2)));

        //FILTRI DELLE LISTE
        ////ES1
        List<Product> maxBookPrice = productList.stream()
                .filter(p -> p.getCategory().
                        equals("Book") && p.getPrice() >= 100).toList();

        ////ES2
        List<Product> babyProducts = productList.stream()
                .filter(p -> p.getCategory().equals("Baby"))
                .toList();

        System.out.println(maxBookPrice);


    }

}