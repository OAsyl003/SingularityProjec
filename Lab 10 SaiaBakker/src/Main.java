import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();


        while (true) {
            System.out.println("1.Add User\n2.Book\n3.BookToSTudent\n4.All user\n5.All Book\n6.Solo user\n7.Solo book\n8.Print BookToStudent\n9.Write book in txt\n10.Booktxt");
            int input = sc.nextInt();
            switch (input) {
                case 1 -> {
                    library.addUser();
                }
                case 2 -> {
                    library.addBook();

                }
                case 3 -> {
                    library.bookToStudent();
                }
                case 4 -> {
                    library.printUser();
                }
                case 5 ->{
                    library.printBook();
                }
                case 6->{
                    library.soloUser();
                }
                case 7->{
                    library.soloBook();
                }
                case 8->{
                    library.printBookToStudent();
                }
                case 9->{
                    library.writeBookToTxt();
                }
                case 10->{
                    library.readTxt();
                }
            }
        }

    }
}