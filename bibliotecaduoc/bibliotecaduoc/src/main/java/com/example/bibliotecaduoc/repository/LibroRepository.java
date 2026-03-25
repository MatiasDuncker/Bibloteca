package com.example.bibliotecaduoc.repository;

import com.example.bibliotecaduoc.model.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LibroRepository {

    private List<Libro> listaLibros = new ArrayList<>();

    public List<Libro> obtenerLibros = new ArrayList<> {
        return listaLibros;
    }

    public Libro buscarPorId(int id) {
        for (Libro libro : listaLibros){
            if (Libro getId() == id){
                return libro;
            }
        }
        return null;
    }

    public Libro buscarPorIsbn(String isnb) {
        for (Libro libro : listaLibros){
            if (Libro.getIsbn().equals(isbn)){
                return libro;
            }
        }
        retun null;
    }

    public Libro guardar(Libro lib){
        listaLibros.add(lib);
        return lib
    }

    public Libro actualizar(Libro lib){
        int id = 0;
        int idPosicion = 0;

        for (int i = 0; i < listaLibros.size(); i++){
            if (listaLibros.get(i).getId == lib.getId())
        }
    }

    Libro libro1 = new Libro();
    libro1.setId(id);
    libro1.setTitulo(lib.getTitulo());
    libro1.setAutor(lib.getAutor());
    libro1.setFechaPublicacion(lib.getFechaPublicacion());
    libro1.setEditorial(lib.getEditorial());
    libro1.setIsbn(lib.getIsbn());

    listaLibros.set(idPosicion, libro1);
    return libro1;

    public void eliminar(int id){
        Libro libro = buscarPorId(id);
        if (libro !=null){
            listaLibros.remove(libro);
        }
    }
}
