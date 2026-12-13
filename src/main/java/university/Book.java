package university;

public class Book {
    String title;
    String author;
    int pages;
    Book (String title, String author, int pages){
        this.title = title;
        this.author = author;
        this.pages = pages;
    }
    void printInfo() {
        System.out.println("Информация по книге: Наименование: " + title + ", Автор: "
                + author + ", Количество страниц: " + pages);
    }
}
