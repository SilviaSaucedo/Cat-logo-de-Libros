package com.catalogo.principal;

import com.catalogo.servicio.APIconsumo;
import com.catalogo.model.APIdatos;
import com.catalogo.model.Libro;
import com.google.gson.Gson;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        new Principal().muestraMenu();
    }
        private Scanner teclado = new Scanner(System.in);
        private APIconsumo consumoApi = new APIconsumo();
        private Gson gson = new Gson();

        private List<Libro> historial = new ArrayList<>();
        private List<Libro> favoritos = new ArrayList<>();

        public void muestraMenu() {

            int opcion = -1;

            while (opcion != 6) {

                System.out.println("""
                    
                    ******************************
                    CATÁLOGO DE LIBROS
                    
                    1 - Buscar libro por título
                    2 - Buscar libros por autor
                    3 - Ver historial de búsquedas
                    4 - Agregar libro a favoritos
                    5 - Ver favoritos
                    6 - Salir
                    ******************************
                    """);

                opcion = teclado.nextInt();
                teclado.nextLine();

                switch (opcion) {

                    case 1:
                        buscarPorTitulo();
                        break;

                    case 2:
                        buscarPorAutor();
                        break;

                    case 3:
                        mostrarHistorial();
                        break;

                    case 4:
                        agregarFavorito();
                        break;

                    case 5:
                        mostrarFavoritos();
                        break;

                    case 6:
                        System.out.println("Saliendo del programa...");
                        break;

                    default:
                        System.out.println("Opción inválida");
                }
            }
        }

        private void buscarPorTitulo() {

            System.out.println("Escribe el nombre del libro:");
            String titulo = teclado.nextLine();

            String url = "https://gutendex.com/books/?search=" + titulo.replace(" ", "%20");

            String json = consumoApi.obtenerDatos(url);

            APIdatos datos = gson.fromJson(json, APIdatos.class);

            if (datos.getResults().isEmpty()) {
                System.out.println("No se encontraron libros.");
                return;
            }

            Libro libro = datos.getResults().get(0);

            historial.add(libro);

            System.out.println("Libro encontrado:");
            System.out.println("Título: " + libro.getTitle());

            if (!libro.getAuthors().isEmpty()) {
                System.out.println("Autor: " + libro.getAuthors().get(0).getName());
            }

            System.out.println("------------------------");
        }

        private void buscarPorAutor() {

            System.out.println("Escribe el nombre del autor:");
            String autor = teclado.nextLine();

            String url = "https://gutendex.com/books/?search=" + autor.replace(" ", "%20");

            String json = consumoApi.obtenerDatos(url);

            APIdatos datos = gson.fromJson(json, APIdatos.class);

            if (datos.getResults().isEmpty()) {
                System.out.println("No se encontraron libros.");
                return;
            }

            System.out.println("Libros encontrados:");

            for (Libro libro : datos.getResults()) {

                System.out.println("Título: " + libro.getTitle());

                if (!libro.getAuthors().isEmpty()) {
                    System.out.println("Autor: " + libro.getAuthors().get(0).getName());
                }

                System.out.println("-------------------");

                historial.add(libro);
            }
        }

        private void mostrarHistorial() {

            if (historial.isEmpty()) {
                System.out.println("No hay búsquedas todavía.");
                return;
            }

            System.out.println("Historial de libros:");

            for (int i = 0; i < historial.size(); i++) {
                System.out.println((i + 1) + " - " + historial.get(i).getTitle());
            }
        }

        private void agregarFavorito() {

            if (historial.isEmpty()) {
                System.out.println("No hay libros en el historial.");
                return;
            }

            mostrarHistorial();

            System.out.println("Selecciona el número del libro:");

            int seleccion = teclado.nextInt();
            teclado.nextLine();

            if (seleccion > 0 && seleccion <= historial.size()) {

                Libro libro = historial.get(seleccion - 1);
                favoritos.add(libro);

                System.out.println("Libro agregado a favoritos.");

            } else {
                System.out.println("Número inválido.");
            }
        }

        private void mostrarFavoritos() {

            if (favoritos.isEmpty()) {
                System.out.println("No hay libros favoritos.");
                return;
            }

            System.out.println("Libros favoritos:");

            for (Libro libro : favoritos) {

                System.out.println("Título: " + libro.getTitle());

                if (!libro.getAuthors().isEmpty()) {
                    System.out.println("Autor: " + libro.getAuthors().get(0).getName());
                }

                System.out.println("-------------------");
            }
        }
}
