import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    SalesManagment management = new SalesManagment();
            while (true)
            {
                System.out.println("1.Add user\n2.Add Product\n3.Order\n4.Print User\n5.Print Product\n5.Shipments");
                int input = sc.nextInt();
                switch (input) {
                    case 1->{
                        management.addUser();
                    }
                    case 2->{
                        management.addProduct();
                    }
                    case 3->{
                        management.addOrder();
                    }
                    case 4->{
                        management.User();
                    }
                    case 5-> {
                        management.printProduct();
                    }
                    case 6->{
                        System.out.println("choose the type of delivery");
                        management.shipments();
                    }
                }
            }
    }
}