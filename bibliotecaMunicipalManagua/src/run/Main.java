package run;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos libros desea registrar?: ");
        int n = Integer.parseInt(sc.nextLine());

        Book[] libros = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n📚 Registro del libro " + (i + 1));

            System.out.print("Ingrese el título del libro: ");
            String title = sc.nextLine();

            System.out.print("Ingrese el nombre del autor: ");
            String authorName = sc.nextLine();

            Author author = new Author(authorName);
            libros[i] = new Book(title, author);
        }

        // Mostrar libros registrados
        System.out.println("\n✅ Libros registrados en la Biblioteca Municipal de Managua:");
        for (Book b : libros) {
            System.out.println(b.getInfo());
        }

        sc.close();
    }
}
