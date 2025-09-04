package run;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student[] estudiantes = new Student[3]; // arreglo para 3 estudiantes

        for (int i = 0; i < estudiantes.length; i++) {
            System.out.println("\n📌 Registro del estudiante " + (i + 1));

            System.out.print("Ingrese el nombre: ");
            String name = sc.nextLine();

            System.out.print("Ingrese la carrera: ");
            String career = sc.nextLine();

            String id;
            while (true) { // bucle para validar ID
                System.out.print("Ingrese el ID (8 dígitos): ");
                id = sc.nextLine();
                if (id.matches("\\d{8}")) {
                    break;
                } else {
                    System.out.println("⚠️ ID inválido, debe tener 8 dígitos.");
                }
            }

            estudiantes[i] = new Student(name, career, id);
        }

        // Imprimir todos los estudiantes registrados
        System.out.println("\n✅ Estudiantes registrados en UAM:");
        for (Student s : estudiantes) {
            System.out.println(s.getInfo());
        }

        sc.close();
    }
}
