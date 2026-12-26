import java.util.Objects;

public final class Student13 {
    final long studentId;
    String name;

    public Student13(long studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student13 student = (Student13) o;
        return studentId == student.studentId ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
