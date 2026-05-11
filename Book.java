public class Book implements Comparable<Book>{
    String ISBN;
    String title;
    String author;

    public Book (){

    }
    public Book (String ISBN, String title, String author){
        this.ISBN =ISBN;
        this.title=title;
        this.author=author;
    }

    public String geTitle(){
        return title;
    }
    public String getAuthor (){
        return author;

    }
    public String toString(){
        return "THE TITLE IS: " + title + "THE AUTHOR IS : " + author + "THE ISBN IS: " + ISBN;
    }
    public boolean equals(Object o){
        Book B = (Book) o ;
        return ISBN.equals(B.ISBN);
    }
    public int  compareTo(Book B){
        return this.ISBN.compareTo(B.ISBN);
    }

}