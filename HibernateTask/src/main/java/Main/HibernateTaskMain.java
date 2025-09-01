package Main;



import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import Model.Customer;
import Model.Reservation;
import Model.Tables;
import Model.Order;
import Model.OrderItem;
import Model.MenuItem;


public class HibernateTaskMain {
    public static void main(String[] args) {
        
    	SessionFactory sf=new Configuration().addAnnotatedClass(Model.Customer.class)
    			.addAnnotatedClass(Model.MenuItem.class).addAnnotatedClass(Model.Order.class)
    			.addAnnotatedClass(Model.OrderItem.class).addAnnotatedClass(Model.Reservation.class)
    			.addAnnotatedClass(Model.Tables.class).configure().buildSessionFactory();
	
    	Scanner sc = new Scanner(System.in);

    	 Session session = sf.openSession();
         Transaction tx = session.beginTransaction();
         System.out.println("WELCOME TO OUR RESTAURANT!!!!!");
         System.out.println("1.Book Table"); 
         System.out.println("2.view Menu");
         System.out.println("3.Place order");
         System.out.println("Enter your choice: ");
         int choice = sc.nextInt();
         sc.nextLine();
         
         switch(choice) {
         
         case 1:
        	 System.out.print("Enter customer name: ");
             String name = sc.nextLine();
             System.out.print("Enter email: ");
             String email = sc.nextLine();
             System.out.print("Enter phone: ");
             String phone = sc.nextLine();

            Customer customer = new Customer();
            customer.setName(name);
            customer.setEmail(email);
            customer.setPhone(phone);
            session.save(customer);

            
            Tables table = new Tables();
            table.setTableId(5);
            table.setCapacity(6);
            table.setLocation("A/C");
            session.save(table);

            
            Reservation reservation = new Reservation();
            reservation.setCustomer(customer);
            reservation.setTable(table);
            reservation.setDate("2025-09-02");
            reservation.setTime("17:00");
            session.save(reservation);
            
            System.out.println("Table booked successfully!");
            break;

         case 2:
        	 Query<MenuItem> menuQuery = session.createQuery("from MenuItem", MenuItem.class);
             List<MenuItem> menuItems = menuQuery.getResultList();
             System.out.println("📋 Menu Items:");
             for (MenuItem item : menuItems) {
                 System.out.println(item.getItemId() + " - " + item.getName() + " ₹" + item.getPrice());
             }
             break;
         
         case 3: 
                
                 System.out.print("Enter customer ID: ");
                 int custId = sc.nextInt();
                 Customer cust = session.get(Customer.class, custId);

                 if (cust == null) {
                     System.out.println("Customer not found.");
                 } 
                 else {
                	 Order order = new Order();
                     order.setCustomer(cust);
                     order.setOrderId(10);
                     order.setDate("2025-09-02");
                     session.save(order);

                     System.out.print("How many items to order? ");
                     int count = sc.nextInt();

                    
                         System.out.print("Enter MenuItem ID: ");
                         int itemId = sc.nextInt();
                         MenuItem item = session.get(MenuItem.class, itemId);

                         System.out.print("Enter quantity: ");
                         int qty = sc.nextInt();

                         OrderItem orderItem = new OrderItem();
                         orderItem.setOrder(order);
                         orderItem.setQuantity(2);
                         orderItem.setOrderItemId(1);
                         session.save(orderItem);
                     
                     System.out.println("Order placed successfully!!!");
            
                 }
         }
         tx.commit();
         session.close();
         sf.close();
    }
}
         /*
          List of items.....

         MenuItem item = new MenuItem();
         item.setName("mutton Briyani");
         item.setPrice(300.0);
         item.setCategory("South-Indian");
         session.save(item);           
         
     
         Order order = new Order();
         order.setCustomer(customer);
         order.setOrderId(10);
         order.setDate("2025-09-02");
         session.save(order);

        
         OrderItem orderItem = new OrderItem();
         orderItem.setOrder(order);
         orderItem.setQuantity(2);
         orderItem.setOrderItemId(1);
         session.save(orderItem);
   

*/