package org.example.cinetec.views;

import javafx.scene.layout.VBox;
import org.example.cinetec.components.FilaComponent;
import org.example.cinetec.components.SalaTipo;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class SalaView {
    private final String id;
    private final String nombre;
    private final SalaTipo tipo;
    private final VBox view = new VBox(10);

    public SalaView(String id, String nombre, SalaTipo tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        view.getStyleClass().add("sala");
    }


    public void construir(int filasCount, int asientosPorFila, Map<Integer, Set<Integer>> ocupadosMap) {
        for (int r = 0; r < filasCount; r++) {
            Set<Integer> ocupados = ocupadosMap != null ? ocupadosMap.get(r) : null;
            FilaComponent fila = new FilaComponent(r, asientosPorFila, ocupados);
            view.getChildren().add(fila);
        }
    }

    public VBox getView() {
        return view;
    }
}

