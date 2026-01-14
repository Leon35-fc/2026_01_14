import entities.Customer;
import entities.Order;
import entities.Product;

import java.util.ArrayList;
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
        Customer customer1 = Customer(1, "Luca Rossi", 2);
        Customer customer2 = Customer(2, "Giulia Bianchi", 1);
        Customer customer3 = Customer(3, "Marco Verdi", 3);

        customerList.add(customer1);
        customerList.add(customer2);
        customerList.add(customer3);

        //FILTRI DELLE LISTE
        List<Order> orderList = new ArrayList<>();
        
    }

}