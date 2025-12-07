package org.example.cinetec.components;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class AsientoComponent extends Button {
    private BooleanProperty disponible = new SimpleBooleanProperty(true);
    private StringProperty code = new SimpleStringProperty("");
    private final int filaIndex;
    private final int asientoIndex;

    private static final double SIZE = 40;

    private final Image iconLibre;
    private final Image iconOcupado;

    public AsientoComponent(int filaIndex, int asientoIndex, boolean disponibleInicial) {
        this.filaIndex = filaIndex;
        this.asientoIndex = asientoIndex;
        this.iconLibre = cargarImagen("/icons/seat_free.png");
        this.iconOcupado = cargarImagen("/icons/seat_taken.png");

        setPrefWidth(SIZE);
        setPrefHeight(SIZE);
        getStyleClass().add("asiento");

        String rowLetter = Character.toString((char)('A' + filaIndex));
        setCode(rowLetter + (asientoIndex + 1));

        setDisponible(disponibleInicial);

        setOnAction(e -> {
            if (isDisponible()) {
                pseudoToggleSelection();
            }
        });

        this.disponible.addListener((obs, oldV, newV) -> updateVisual());
    }

    private Image cargarImagen(String path) {
        try {
            return new Image(getClass().getResourceAsStream(path));
        } catch (Exception e) {
            return null;
        }
    }

    private void pseudoToggleSelection() {
        if (getStyleClass().contains("selected")) {
            getStyleClass().remove("selected");
        } else {
            getStyleClass().add("selected");
        }
    }

    private void updateVisual() {
        getStyleClass().removeAll("ocupado", "disponible");
        if (isDisponible()) {
            getStyleClass().add("disponible");
            if (iconLibre != null) setGraphic(new ImageView(iconLibre));
            else setText(getCode());
            setDisable(false);
        } else {
            getStyleClass().add("ocupado");
            if (iconOcupado != null) setGraphic(new ImageView(iconOcupado));
            else setText("X");
            setDisable(true);
        }
    }

    public boolean isDisponible() {
        return disponible.get();
    }

    public void setDisponible(boolean value) {
        disponible.set(value);
    }

    public BooleanProperty disponibleProperty() {
        return disponible;
    }

    public String getCode() {
        return code.get();
    }

    private void setCode(String c) {
        this.code.set(c);
    }

    public StringProperty codeProperty() {
        return code;
    }

    public int getFilaIndex() { return filaIndex; }
    public int getAsientoIndex() { return asientoIndex; }
}

