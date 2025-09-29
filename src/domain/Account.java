package domain;

public class Account {
    private final String type;
    private final String owner;

    public Account(String type, String owner) {
        this.type = type;
        this.owner = owner;
    }

    public String getType() {
        return type;
    }

    public String getOwner() {
        return owner;
    }
}
