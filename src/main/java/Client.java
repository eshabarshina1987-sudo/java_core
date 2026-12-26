import java.util.Objects;

public final class Client {
    final long clientId;
    String name;

    public Client(long clientId, String name) {
        this.clientId = clientId;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return clientId == client.clientId ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientId);
    }
}
