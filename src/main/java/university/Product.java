package university;

public class Product {
    String name;
    double cost;
    int total;
    static int count;

    public Product(String name, double cost, int total) {
        this.name = name;
        this.cost = cost;
        this.total = total;
        count += total;
    }

    void printProduct ( String name, double cost) {
        System.out.println(name +" "+ cost);
    }
    void printCountProduct () {
        System.out.println("Количество товаров: "+ count);
    }
}
