package run;

public class Book {
    private String title;
    private Author author; // Asociación

    public Book(String title, Author author) {
        setTitle(title);
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        } else {
            throw new IllegalArgumentException("❌ El título no puede estar vacío.");
        }
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        if (author != null) {
            this.author = author;
        } else {
            throw new IllegalArgumentException("❌ El libro debe tener un autor.");
        }
    }

    public String getInfo() {
        return "Libro: \"" + title + "\" | Autor: " + author.getName();
    }
}
