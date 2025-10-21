public class Book {
    String title;
    String author;
    int pages;
    boolean isAvailable;

    public static void main(String[] args) {
        Book book1 = new Book();
        Book book2 = new Book();

        book1.author = " Leo Tolstoy";
        book1.title = "Resurrection";
        book1.pages = 200;
        book1.isAvailable = true;

        book2.author = "Alexandre Dumas";
        book2.title =  "THE COUNT OF MONTE CRISTO";
        book2.pages = 300;
        book2.isAvailable = false;


book1.displayInfo();
//book1.borrowBook();
book1.returenBook();
System.out.println("-----------------------------------------------------------");
book2.displayInfo();
book2.borrowBook();
//book2.returenBook();


    }


    public void displayInfo(){
        System.out.println("Book title: "+title);
        System.out.println("Book author: "+author);
        System.out.println("Book pages: "+pages);
        System.out.println("Book availability: "+isAvailable);
    }

   public void borrowBook(){
       isAvailable = false;
       System.out.println(title + " has been borrowed.");

    }

   public void returenBook(){
       isAvailable = true;
       System.out.println(title + " is available.");

    }




}
