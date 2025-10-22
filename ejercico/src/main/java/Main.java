public class Main
package run;

import dao.MyDao;
import dao.ICRUD;
import model.Autor;

public class Main {

    private static final ICRUD dao = new MyDao();

    public static void insertarAutores() {
        Autor autor1 = new Autor();
        autor1.setNombre("Gabriel García Márquez");
        autor1.setNacionalidad("Mexicana");
        dao.insert(autor1);

        Autor autor2 = new Autor();
        autor2.setNombre("Rubén Darío");
        autor2.setNacionalidad("Nicaragüense");
        dao.insert(autor2);
    }

    public static void main(String[] args) {
        insertarAutores();
    }
}
public static void listarAutores() {
    System.out.println("Registros almacenados:");
    List<Autor> autores = dao.getAll("autores.ALL", Autor.class);

    autores.forEach(autor ->
            System.out.println("Nombre: " + autor.getNombre() +
                    ", Nacionalidad: " + autor.getNacionalidad())
    );
}

public static void editarAutor() {
    Autor autor = dao.findById(1, Autor.class);
    if (autor != null) {
        autor.setNacionalidad("Colombiana");
        dao.update(autor);
        System.out.println("Autor actualizado correctamente.");
    } else {
        System.out.println("Autor no encontrado.");
    }
}

public static void eliminarAutor() {
    Autor autor = dao.findById(2, Autor.class);
    if (autor != null) {
        dao.delete(autor);
        System.out.println("Autor eliminado correctamente.");
    } else {
        System.out.println("Autor no encontrado.");
    }
}

  package run;

import dao.MyDao;
import dao.ICRUD;
import model.Autor;
import java.util.List;

public class Main {

    private static final ICRUD dao = new MyDao();

    // Inserta autores
    public static void insertarAutores() {
        Autor autor1 = new Autor();
        autor1.setNombre("Gabriel García Márquez");

    }
