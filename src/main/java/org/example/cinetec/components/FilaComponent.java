package org.example.cinetec.components;

import javafx.scene.layout.HBox;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class FilaComponent extends HBox {
    private int rowIndex;
    private List<AsientoComponent> asientos = new ArrayList<>();

    public FilaComponent(int rowIndex, int seatsCount, Set<Integer> ocupadosIndices) {
        this.rowIndex = rowIndex;
        getStyleClass().add("fila");
        setSpacing(8);

        for (int i = 0; i < seatsCount; i++) {
            boolean ocupado = ocupadosIndices != null && ocupadosIndices.contains(i);
            AsientoComponent asiento = new AsientoComponent(rowIndex, i, !ocupado);
            asientos.add(asiento);
            getChildren().add(asiento);
        }
    }

    public List<AsientoComponent> getAsientos() {
        return asientos;
    }
}

