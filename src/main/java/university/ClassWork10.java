package university;

public class ClassWork10 {
    public static void main(String[] args) {
//        Student1 aibek = new Student1("Айбек", 20, 'M');
//        Student1 ulukbek = new Student1("Улукбек", 25, 'M');
//        aibek.printInfo();
//        ulukbek.printInfo();
//        Student1.printUniversity();

//        Book java = new Book("Java", "Author1", 234);
//        Book git = new Book("Git", "Author2", 321);
//
//        java.printInfo();
//        git.printInfo();
//        Student1[] student1s = {
//                new Student1("Айбек", 20, 'M', 95),
//                new Student1("Улукбек", 25, 'M', 98),
//                new Student1("Улукбек1", 25, 'M', 57),
//                new Student1("Улукбек2", 25, 'M', 100)
//        };
//        Student1 bestStudent = new Student1();
//
//        for (Student1 s : student1s) {
//            if (bestStudent.avgScore < s.avgScore) {
//                bestStudent = s;
//            }
//        }
//        bestStudent.printInfo();

        Account[] accounts = {
                new Account(111222333,211111111,1),
                new Account(111222333,211111111,0),
                new Account(111222333,211111111,0),
                new Account(111222333,211111111,1)
        };
        for (Account a : accounts) {
//            if(a.flag > 0) {
//                System.out.println(a.accDt);
//            } else {
//                System.out.println(a.accKt);
//            }
            System.out.println(a.accDt*a.flag + a.accKt*(1-a.flag));
        }

    }
}
