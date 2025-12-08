package org.example.cinetec.models.sala;

import org.example.cinetec.dao.SalaDAO;
import org.example.cinetec.utils.CreadorSala;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public abstract class SalaInterface {
    protected int id;
    protected String nombre;
    protected String tipo;

    public SalaInterface(int id, String nombre, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    abstract boolean crearSalaBD();
    abstract List<Integer> tamanioSala();
}

class Sala2D extends SalaInterface {

    public Sala2D(int id, String nombre, String tipo) {
        super(id, nombre, tipo);
    }

    public boolean crearSalaBD() {
        try {
            SalaDAO salaDAO = new SalaDAO();
            if(salaDAO.existeSala(id))
                return false;
            else{
                SalaModel salaNueva = new SalaModel(id, nombre, tipo);
                salaDAO.insert(salaNueva);

                CreadorSala.crearAsientosBD(id, tamanioSala());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }
    public List<Integer> tamanioSala() {
        List<Integer> filas = new ArrayList<>();
        filas.add(12);
        filas.add(12);
        filas.add(12);
        filas.add(12);

        filas.add(14);
        filas.add(14);
        filas.add(14);
        filas.add(14);

        filas.add(16);
        filas.add(16);
        filas.add(16);
        return filas;
    }
}
class Sala3D extends SalaInterface {
    public Sala3D(int id, String nombre, String tipo) {
        super(id, nombre, tipo);
    }

    public boolean crearSalaBD() {
        try {
            SalaDAO salaDAO = new SalaDAO();
            if(salaDAO.existeSala(id))
                return false;
            else{
                SalaModel salaNueva = new SalaModel(id, nombre, tipo);
                salaDAO.insert(salaNueva);



                CreadorSala.crearAsientosBD(id, tamanioSala());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }
    public List<Integer> tamanioSala() {
        List<Integer> filas = new ArrayList<>();
        filas.add(14);
        filas.add(14);
        filas.add(14);

        filas.add(16);
        filas.add(16);
        filas.add(16);

        filas.add(18);
        filas.add(18);
        filas.add(18);

        filas.add(20);
        filas.add(20);

        return filas;
    }
}
class SalaIMAX extends SalaInterface {
    public SalaIMAX(int id, String nombre, String tipo) {
        super(id, nombre, tipo);
    }

    public boolean crearSalaBD() {
        try {
            SalaDAO salaDAO = new SalaDAO();
            if(salaDAO.existeSala(id))
                return false;
            else{
                SalaModel salaNueva = new SalaModel(id, nombre, tipo);
                salaDAO.insert(salaNueva);



                CreadorSala.crearAsientosBD(id, tamanioSala());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }
    public List<Integer> tamanioSala() {
        List<Integer> filas = new ArrayList<>();
        filas.add(18);
        filas.add(18);
        filas.add(18);
        filas.add(18);
        filas.add(18);

        filas.add(22);
        filas.add(22);

        filas.add(24);
        filas.add(24);
        filas.add(24);
        filas.add(24);
        filas.add(24);
        filas.add(24);
        filas.add(24);
        filas.add(24);

        filas.add(26);
        return filas;
    }
}
class Sala4DX extends SalaInterface {
    public Sala4DX(int id, String nombre, String tipo) {
        super(id, nombre, tipo);
    }

    public boolean crearSalaBD() {
        try {
            SalaDAO salaDAO = new SalaDAO();
            if(salaDAO.existeSala(id))
                return false;
            else{
                SalaModel salaNueva = new SalaModel(id, nombre, tipo);
                salaDAO.insert(salaNueva);


                CreadorSala.crearAsientosBD(id, tamanioSala());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }
    public List<Integer> tamanioSala() {
        List<Integer> filas = new ArrayList<>();
        filas.add(10);
        filas.add(10);
        filas.add(10);
        filas.add(10);

        filas.add(12);
        filas.add(12);
        filas.add(12);
        filas.add(12);

        filas.add(14);
        return filas;
    }
}