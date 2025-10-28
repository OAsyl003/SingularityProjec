import java.util.ArrayList;

public abstract class User {
        private int id;
        private String name;
        private String surname;
        private String group;
        private ArrayList<Book> borrowedBook = new ArrayList<>();

        public int getId() {
                return id;
        }

        public void setId(int id) {
                this.id = id;
        }

        public String getName() {
                return name;
        }

        public void setName(String name) {
                this.name = name;
        }

        public String getSurname() {
                return surname;
        }

        public void setSurname(String surname) {
                this.surname = surname;
        }

        public String getGroup() {
                return group;
        }

        public void setGroup(String group) {
                this.group = group;
        }

        public ArrayList<Book> getBorrowedBook() {
                return borrowedBook;
        }

        public void setBorrowedBook(Book book) {
                borrowedBook = new ArrayList<>();
                borrowedBook.add(book);
        }
        public abstract String check();

        @Override
        public String toString() {
                return "User{" +
                        "id=" + id +
                        ", name='" + name + '\'' +
                        ", surname='" + surname + '\'' +
                        ", group='" + group + '\'' +
                        ", borrowedBook=" + borrowedBook +
                        '}';
        }
}
