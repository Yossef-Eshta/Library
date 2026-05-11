public class display {
        public static void main(String[] args) throws Exception {
            LIBRARY mylibrary = new LIBRARY("AOU LIBRARY");

            Book b1 = new Book ("111 ", "JAVA ", "HISHAM");
            Book b2 = new Book ("222", "OOP ", "HISHAM");
            mylibrary.addBook(b1);
            mylibrary.addBook(b2);
            System.out.println(mylibrary.countBooks("HISHAM"));
            mylibrary.saveintoFile("book.txt");

        }
    }
