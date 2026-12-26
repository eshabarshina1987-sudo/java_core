public class HomeWork13 {
    public static void main(String[] args) {
        Student13 s1 = new Student13(1, "Test");
        Student13 s2 = new Student13(1, "Test");
        Student13 s3 = new Student13(2, "Test2");
        System.out.println("Результат сравнения одиннаковых объектов: " + s1.equals(s2));
        System.out.println("Результат сравнения разных объектов: " + s1.equals(s3));

        System.out.println("HashCode первого объекта: " + s1.hashCode());
        System.out.println("HashCode второго объекта: " + s2.hashCode());
        System.out.println("HashCode третьего объекта: " + s3.hashCode());
    }
}
