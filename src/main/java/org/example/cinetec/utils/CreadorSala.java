package org.example.cinetec.utils;

import org.example.cinetec.dao.AsientoDAO;
import org.example.cinetec.models.AsientoModel;

import java.sql.SQLException;
import java.util.List;

public class CreadorSala {
    public static void crearAsientosBD(int idSala, List<Integer> filas) {
        AsientoModel asientoModel;
        AsientoDAO asientoDAO = new AsientoDAO();

        for (int i = 0; i < filas.size(); i++) {
            int asientos = filas.get(i);
            String letra = Character.toString((char) ('A' + i));
            for (int j = 1; j <= asientos; j++) {
                String code = letra + j;
                asientoModel = new AsientoModel(0, idSala, letra, code);

                try {
                    asientoDAO.insert(asientoModel);
                } catch (SQLException e) {
                }
            }
        }
    }
}
