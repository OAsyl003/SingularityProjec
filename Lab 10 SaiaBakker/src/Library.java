import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
        public void addUser(){
            System.out.println("1.AddStudent\n2.AddPupil");
            int input = sc.nextInt();
            User[] users1 = new User[100];

            switch (input){
                case 1->{
                    System.out.print("Student's number: ");
                    int n = sc.nextInt();
                        for (int i = 0; i < n; i++) {
                            users1[i] = new Student();
                            System.out.print("ID(id > 20000): ");
                            users1[i].setId(sc.nextInt());
                            if(users1[i].getId()>=20000){

                                System.out.print("Name: ");
                                users1[i].setName(sc.next());
                                System.out.print("Surname: ");
                                users1[i].setSurname(sc.next());
                                System.out.print("Group: ");
                                users1[i].setGroup(sc.next());
                                users.add(users1[i]);
                            }
                            else{
                                System.out.println("Ne vernyi id:");
                            }
                        }
                }
                case 2 ->{
                    System.out.print("Pupil's number: ");
                    int pup = sc.nextInt();

                        for (int i = 0; i < pup; i++) {
                            users1[i] = new Pupil();
                            System.out.print("ID (10000 < id < 20000 ): ");
                            users1[i].setId(sc.nextInt());
                            if (users1[i].getId() <20000 && users1[i].getId() >10000 ) {

                                System.out.print("Name: ");
                                users1[i].setName(sc.next());
                                System.out.print("Surname: ");
                                users1[i].setSurname(sc.next());
                                System.out.print("Group: ");
                                users1[i].setGroup(sc.next());
                                users.add(users1[i]);

                            } else {
                                System.out.println("Ne vernyi ID!!!");
                            }
                        }
                }
                default -> throw new RuntimeException();
            }
        }
        public void addBook(){
            System.out.print("Book : ");
            int pup = sc.nextInt();
            Book[] books1 = new Book[pup];
            for(int i = 0; i< pup;i++){
                books1[i] = new Book();
                System.out.print("Title: ");
                books1[i].setTitle(sc.next());
                System.out.print("Author: ");
                books1[i].setAuthor(sc.next());
                System.out.print("Isbn: ");
                books1[i].setIsbn(sc.next());
                System.out.print("Year: ");
                books1[i].setYear(sc.nextInt());
                System.out.print("Quantity: ");
                books1[i].setQuantity(sc.nextInt());
                System.out.print("Whom(Pup or All): ");
                books1[i].setWhom(sc.next());
                books.add(books1[i]);
            }
        }
        public void bookToStudent(){
            System.out.print("User name: ");
            String userName = sc.next();
            System.out.print("Book title: ");
            String bookName = sc.next();
            System.out.print("Quantity: ");
            int quantity = sc.nextInt();
            for(User user : users){
                for(Book book : books){
                    if(user.getName().contains(userName) && user.getId() > 20000 && book.getTitle().contains(bookName)){
                       if(book.getQuantity() > quantity){
                           Student student = (Student) user;
                           user.setBorrowedBook(book);
                       } else{
                           System.out.println("the number of books is not enough we have " + book.getQuantity());
                       }
                    }
                    if (user.getName().contains(userName) && user.getId() < 20000 &&user.getId() > 10000&& book.getTitle().contains(bookName) &&  book.getWhom().contains("Pup")){
                        if(book.getQuantity() > quantity){
                            Student student = (Student) user;
                            user.setBorrowedBook(book);
                        } else{
                            System.out.println("the number of books is not enough we have " + book.getQuantity());
                        }

                    }
                }
            }
        }

        public void printUser(){
            for(User user : users){
                System.out.println(user);

            }
        }
        public void printBook(){
            for(Book book : books){
                System.out.println(book);
            }
        }
        public void soloUser(){
            System.out.print("ID: ");
            int id = sc.nextInt();
            for(User user : users){
                if(user.getId() > 20000 && user.getId() == id){
                    Student student = (Student) user;
                    System.out.println("Student: " + user);
                }
                else if(user.getId() < 20000 && user.getId() == id && user.getId() > 10000){
                    System.out.println("Pupil: " + user);
                }
            }
        }
        public void soloBook(){
            System.out.print("Title: ");
            String title = sc.next();
            for(Book book : books){
                if(book.getTitle().contains(title)){
                    System.out.println(book);
                }
            }
        }
        public void printBookToStudent(){
            System.out.println("Id user: ");
            int id = sc.nextInt();
            for (User user : users){
                if(user.getId() == id){
                    System.out.println("User name: " + user.getName() + "    " + user.getBorrowedBook());
                }
            }
        }

        public void writeBookToTxt() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Writer.txt"))) {
                        for(Book book : books){
                            String line = book.getTitle() + "," + book.getAuthor() + "," + book.getIsbn() + ","
                                    + book.getYear() + "," + book.getQuantity() + "," + book.getWhom();
                            writer.write(line);
                            writer.newLine();
            }
            writer.close();
            System.out.println("Successfully wrote to the file.");

        }
        catch (IOException e){
            System.out.println("Error");
            e.printStackTrace();
        }
        }
        public void addNewBook(Book book){

            books.add(book);
        }

        public void readTxt(){
                        Book book = new Book();
            try (BufferedReader reader = new BufferedReader(new FileReader("D:\\Java\\Java EX\\books.txt"))){
                String line = reader.readLine();
                while (line !=null){
                    String[] parts  = line.split(",");


                    book.setTitle(parts[0]);
                    book.setAuthor(parts[1]);
                    book.setIsbn(parts[2]);
                    book.setYear(Integer.parseInt(parts[3]));
                    book.setQuantity(Integer.parseInt(parts[4]));
                    book.setWhom(parts[5]);
                    System.out.println(parts[1] + parts[2]);
                    addNewBook(book);
                    line = reader.readLine();


                }
            }
            catch (IOException e){
                System.out.println(e);
            }
        }
}
