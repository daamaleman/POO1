package run;

public class Author {
    private String name;

    public Author(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("❌ El nombre del autor no puede estar vacío.");
        }
    }

    @Override
    public String toString() {
        return name;
    }
}