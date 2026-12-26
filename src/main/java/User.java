import java.util.Objects;

public class User {
    private long id;
    private String name;

    User(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }
    @Override
    public boolean equals (Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User u)) {
            return false;
        }

        return id == u.id && name.equals(u);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id)+Objects.hash(name);
    }
}
