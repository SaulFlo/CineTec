package org.example.cinetec.models.sala;

public class SalaFactory {
    public static SalaInterface getSala(int id, String tipo, String nombre) {
        if (tipo.equalsIgnoreCase("2D")) {
            return new Sala2D(id, nombre, "2D");

        } else if (tipo.equalsIgnoreCase("3D")) {
            return new Sala3D(id, nombre, "3D");

        }else if (tipo.equalsIgnoreCase("IMAX")) {
            return new SalaIMAX(id, nombre, "IMAX");

        }else if (tipo.equalsIgnoreCase("4DX")) {
            return new Sala4DX(id, nombre, "4DX");
        }
        return null;
    }
}
