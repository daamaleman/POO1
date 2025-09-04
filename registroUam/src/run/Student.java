package run;

public class Student {
    // Atributos privados (encapsulación)
    private String name;
    private String career;
    private String id;

    // Constructor
    public Student(String name, String career, String id) {
        setName(name);
        setCareer(career);
        setId(id);
    }

    // Getter y Setter con validaciones
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
    }

    public String getCareer() {
        return career;
    }

    public void setCareer(String career) {
        if (career != null && !career.trim().isEmpty()) {
            this.career = career;
        } else {
            throw new IllegalArgumentException("La carrera no puede estar vacía.");
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && id.matches("\\d{8}")) { // exactamente 8 dígitos
            this.id = id;
        } else {
            throw new IllegalArgumentException("El ID debe tener exactamente 8 dígitos.");
        }
    }

    // Método para mostrar los datos del estudiante
    public String getInfo() {
        return "Estudiante: " + name + " | Carrera: " + career + " | ID: " + id;
    }
}
