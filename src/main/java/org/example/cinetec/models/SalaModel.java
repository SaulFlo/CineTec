package org.example.cinetec.models;

import org.example.cinetec.dao.AsientoDAO;
import org.example.cinetec.dao.SalaDAO;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class SalaModel {
    private int idSala;
    private String nombreSala;
    private String tipoSala;


    public int getIdSala() { return idSala; }
    public void setIdSala(int idSala) { this.idSala = idSala; }
    public String getNombreSala() { return nombreSala; }
    public void setNombreSala(String nombreSala) { this.nombreSala = nombreSala; }
    public String getTipoSala() { return tipoSala; }
    public void setTipoSala(String tipoSala) { this.tipoSala = tipoSala; }

    public static void crearSalas() throws SQLException {
        SalaDAO salaDAO = new SalaDAO();
        AsientoDAO asientoDAO = new AsientoDAO();

        List<SalaPlantilla> templates = Arrays.asList(
                new SalaPlantilla("Sala 1", "2D", new int[]{8,8,10,10,12}),
                new SalaPlantilla("Sala 2", "IMAX", new int[]{10,10,12,12,14,14,16}),
                new SalaPlantilla("Sala 3", "4DX", new int[]{12,12,14,14,16,16,16,18,18,20})
        );

        List<org.example.cinetec.models.SalaModel> existentes = salaDAO.findAll();


        for (SalaPlantilla t : templates) {
            boolean ya = existentes.stream().anyMatch(s -> s.getNombreSala().equalsIgnoreCase(t.name));
            if (ya) continue;

            org.example.cinetec.models.SalaModel nueva = new org.example.cinetec.models.SalaModel();
            nueva.setNombreSala(t.name);
            nueva.setTipoSala(t.type);
            int idSala = salaDAO.insert(nueva); // usa tu método insert
            if (idSala <= 0) throw new SQLException("No se pudo insertar sala " + t.name);

            for (int row = 0; row < t.seatsPerRow.length; row++) {
                char filaChar = (char)('A' + row);
                int seats = t.seatsPerRow[row];
                for (int s = 1; s <= seats; s++) {
                    String codigo = filaChar + String.format("%02d", s);
                    org.example.cinetec.models.AsientoModel a = new org.example.cinetec.models.AsientoModel();
                    a.setIdSala(idSala);
                    a.setFila(String.valueOf(filaChar));
                    a.setCodigo(codigo);
                    asientoDAO.insert(a);
                }
            }
        }
    }


    private static class SalaPlantilla {
        final String name;
        final String type;
        final int[] seatsPerRow;
        SalaPlantilla(String name, String type, int[] seatsPerRow) { this.name = name; this.type = type; this.seatsPerRow = seatsPerRow; }
    }
}

