package org.example.cinetec.models.sala;

public class SalaModel {
    private int idSala;
    private String nombreSala;
    private String tipoSala;


    public SalaModel() {}

    public SalaModel(int idSala, String nombreSala, String tipoSala) {
        this.idSala = idSala;
        this.nombreSala = nombreSala;
        this.tipoSala = tipoSala;
    }

    public int getIdSala() { return idSala; }
    public void setIdSala(int idSala) { this.idSala = idSala; }
    public String getNombreSala() { return nombreSala; }
    public void setNombreSala(String nombreSala) { this.nombreSala = nombreSala; }
    public String getTipoSala() { return tipoSala; }
    public void setTipoSala(String tipoSala) { this.tipoSala = tipoSala; }

    public void iniciarlizarSalas(){
        SalaInterface sala;
        sala = SalaFactory.getSala(1, "2D", "Sala 1");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(2, "2D", "Sala 2");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(3, "2D", "Sala 3");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(4, "2D", "Sala 4");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(5, "3D", "Sala 5");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(6, "3D", "Sala 6");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(7, "3D", "Sala 7");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(8, "IMAX", "Sala 8");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(9, "IMAX", "Sala 9");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(10, "IMAX", "Sala 10");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(11, "4DX", "Sala 11");
        sala.crearSalaBD();
        sala = SalaFactory.getSala(12, "4DX", "Sala 12");
        sala.crearSalaBD();
    }
}

