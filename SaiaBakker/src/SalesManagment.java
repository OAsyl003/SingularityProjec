import java.util.ArrayList;
import java.util.Scanner;

public class SalesManagment {
    private  ArrayList<Product> products = new ArrayList<>();
    private  ArrayList<User> users = new ArrayList<>();
    private  ArrayList<Order> orders = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
    public void addUser(){
        System.out.println("1.OrdinaryUser\n2.PrimeUser\n3.LoyalUser");
        int input = sc.nextInt();
        User[] users1 = new User[100];
        switch (input){
            case 1 -> {
                System.out.print("how many Ordinary users do you want to add: ");
                int n = sc.nextInt();
                    for(int i = 0; i < n; i++ ) {
                        users1[i] = new OrdinaryUser();
                        System.out.print("ID: ");
                        users1[i].setId(sc.nextInt());
                        System.out.print("Name: ");
                        users1[i].setName(sc.next());
                        System.out.print("SurName: ");
                        users1[i].setSurname(sc.next());
                        System.out.print("Balance: ");
                        users1[i].setBalance(sc.nextDouble());
                        users.add(users1[i]);
                    }
            }
            case 2-> {
                System.out.print("how many Prime users do you want to add: ");
                int n = sc.nextInt();
                for(int i = 0; i < n; i++ ) {
                    users1[i] = new PrimeUser();
                    System.out.print("ID: ");
                    users1[i].setId(sc.nextInt());
                    System.out.print("Name: ");
                    users1[i].setName(sc.next());
                    System.out.print("SurName: ");
                    users1[i].setSurname(sc.next());
                    System.out.print("Balance: ");
                    users1[i].setBalance(sc.nextDouble());
                    users.add(users1[i]);
                }


            }
            case 3-> {
                System.out.print("how many Loyal users do you want to add: ");
                int n = sc.nextInt();
                for(int i = 0; i < n; i++ ) {
                    users1[i] = new LoyalUser();
                    System.out.print("ID: ");
                    users1[i].setId(sc.nextInt());
                    System.out.print("Name: ");
                    users1[i].setName(sc.next());
                    System.out.print("SurName: ");
                    users1[i].setSurname(sc.next());
                    System.out.print("Balance: ");
                    users1[i].setBalance(sc.nextDouble());
                    users.add(users1[i]);
                }
            }
        }
    }

    public void addOrder(){
        System.out.println("how many Orders do you want to add: ");
        int n = sc.nextInt();
       Order[] orders1 = new Order[n];
       for(int i =0; i< n; i++){
           orders1[i] = new Order();
           System.out.print("UserId: ");
           orders1[i].setUserId(sc.nextInt());
           System.out.print("ProductName: ");
           orders1[i].setProductName(sc.next());
           System.out.print("Quantity: ");
           orders1[i].setQuantity(sc.nextInt());
           orders.add(orders1[i]);
          for(Order order : orders) {
              for (User user : users) {
                  for (Product product : products) {
                      if (user.getId() == orders1[i].getUserId() && product.getName().contains(orders1[i].getProductName())) {
                          if (orders1[i].getQuantity() <= product.getQuantity()) {
                              double bal;
                              bal = user.sum(orders1[i].getQuantity(), product.getPrice());

                              if (user.getBalance() >= bal) {
                                  user.setBalance(user.getBalance() - bal);
                                  user.OrderHistory(order);
                                  product.setQuantity(product.getQuantity() - orders1[i].getQuantity());
                              } else {
                                  System.out.println("You don't have enough balance");
                              }
                          } else {
                              System.out.println("the quantity is less than or equal to 0");
                          }
                      }

                  }
              }
          }
       }


    }
       public void addProduct (){
           System.out.println("how many Products do you want to add: ");
           int n = sc.nextInt();
           Product[] products1 = new Product[n];
           for(int i = 0; i < n; i++){
               products1[i] = new Product();
               System.out.println("Id: ");
               products1[i].setId(sc.nextInt());
               System.out.println("Name: ");
               products1[i].setName(sc.next());
               System.out.println("Quantity: ");
               products1[i].setQuantity(sc.nextInt());
               System.out.println("Price: ");
               products1[i].setPrice(sc.nextDouble());
               products.add(products1[i]);
           }
       }

       public void User(){
           System.out.println("Enter user's name: ");
           String name = sc.next();
        for(User user : users){
            if(user.getName().contains(name)){
                System.out.println(user);
            }
        }
       }
       public void printProduct(){
           System.out.println("Enter product's name: ");
           String name = sc.next();
           for(Product product : products){
               if(product.getName().contains(name)){
                   System.out.println(product);
               }
           }
       }

       public void shipments(){
           System.out.println("1.Regular\n2.Express\n3.SuperExpress");
           int input = sc.nextInt();
           System.out.print("User name: ");
           String nameUser = sc.next();
           System.out.print("Product name: ");
           String nameProduct = sc.next();
           System.out.print("Order name: ");
           String nameOrder = sc.next();

                    for(User user:users){
                        for(Product product : products){
                            for(Order order : orders){
                                if(user.getName().contains(nameUser) && product.getName().contains(nameProduct) && order.getProductName().contains(nameOrder)){
                                   switch (input){
                                       case 1-> {
                                           System.out.println("Delivery will arrive in 7 days");
                                       }
                                       case 2->{
                                           double x;
                                           x = user.sum(product.getPrice(), order.getQuantity()) * 0.5;
                                           user.setBalance(user.getBalance() - x);
                                           System.out.println("Delivery will arrive in 3 days shipping costs " + x);
                                       }
                                       case 3->{
                                           double a;
                                            a= user.sum(product.getPrice(), order.getQuantity()) * 0.8;
                                           user.setBalance(user.getBalance() - a);
                                           System.out.println("Your delivery will arrive in a day shipping costs " + a);
                                       }
                                   }
                                }
                            }
                        }
                    }


       }

}
