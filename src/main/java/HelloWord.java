import java.util.Objects;

public class HelloWord {
    public static void main(String[] args) {
//        User u1 = new User(1, "Test");
//        User u2 = new User(1, "Test");
//
//        System.out.println(u1.equals(u2));
//
//        System.out.println(Objects.hash("OK"));

//        Client c1 = new Client(7,"Lena");
//        Client c2 = new Client(7,"Elena");
//        Client c3 = new Client(8,"Helena");
//
//        System.out.println(c1 == c2);
//        System.out.println(c1.equals(c2));
//        System.out.println(c1.hashCode() == c2.hashCode());
//        System.out.println(c1.equals(c3));
//        System.out.println(c1.equals(null));

        record Point (int x, int y) {}

        Point p1 = new Point(3,5);
        Point p2 = new Point(3,5);

        System.out.println(p1.x);
        System.out.println(p1.equals(p2));
        System.out.println(p1);

    }
}
