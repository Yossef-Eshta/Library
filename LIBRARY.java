import java.util.*;
import java.io.*;


public class LIBRARY {

    private String LibraryName;
    private Set<Book> Books;


    public LIBRARY(String LibraryName) {
        this.LibraryName = LibraryName;
        Books = new TreeSet<>();
    }

    public void addBook(Book B) {
        if (Books.add(B))
            System.out.println("BOOK ADDED ");
        else
            System.out.println(("BOOK ALREADY EXIST"));
    }

    public int countBooks(String author) {
        int count = 0;
        for (Book B : Books) {
            if (B.getAuthor().equals(author))
                count++;
        }
        return count;
    }
    public void saveintoFile (String fileName ) throws Exception{
        PrintWriter pw =new PrintWriter(fileName );
        pw.print(LibraryName);
        for (Book B : Books )
            pw.println(B);
        pw.close();
    }
}

