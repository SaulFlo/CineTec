package org.example.cinetec.models;

import org.example.cinetec.components.SalaTipo;
import org.example.cinetec.views.SalaView;

import java.util.Map;
import java.util.Set;

public class SalaFactory {


    public static SalaView createSala(String id, String nombre, SalaTipo tipo,
                                      int filasCount, int asientosPorFila,
                                      Map<Integer, Set<Integer>> ocupadosMap) {
        SalaView sala = new SalaView(id, nombre, tipo);

        switch (tipo) {
            case NORMAL:
                sala.construir(filasCount, asientosPorFila, ocupadosMap);
                sala.getView().getStyleClass().add("sala-2d");
                break;
            case IMAX:
                sala.construir(filasCount, asientosPorFila + 2, ocupadosMap);
                sala.getView().getStyleClass().add("sala-imax");
                break;
            default:
                sala.construir(filasCount, asientosPorFila, ocupadosMap);
                break;
        }
        return sala;
    }
}
