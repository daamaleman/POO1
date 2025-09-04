package run;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Product[] productos = new Product[3]; // arreglo para 3 productos

        for (int i = 0; i < productos.length; i++) {
            System.out.println("\n📌 Registro del producto " + (i + 1));

            System.out.print("Ingrese el nombre del producto: ");
            String name = sc.nextLine();

            double price;
            while (true) {
                try {
                    System.out.print("Ingrese el precio: ");
                    price = Double.parseDouble(sc.nextLine());
                    if (price >= 0) break;
                    else System.out.println("⚠️ El precio no puede ser negativo.");
                } catch (NumberFormatException e) {
                    System.out.println("⚠️ Ingrese un número válido.");
                }
            }

            int stock;
            while (true) {
                try {
                    System.out.print("Ingrese el stock: ");
                    stock = Integer.parseInt(sc.nextLine());
                    if (stock >= 0) break;
                    else System.out.println("⚠️ El stock no puede ser negativo.");
                } catch (NumberFormatException e) {
                    System.out.println("⚠️ Ingrese un número entero válido.");
                }
            }

            // Usamos el constructor con todos los atributos
            productos[i] = new Product(name, price, stock);
        }

        // Mostrar todos los productos
        System.out.println("\n✅ Productos registrados en la ferretería:");
        for (Product p : productos) {
            System.out.println(p.getInfo());
        }

        sc.close();
    }
}
