package org.example.cinetec.models.database;
public class DatabaseConfiguration {

    private static DatabaseConfiguration instance;

    private String URL;
    private String USER;
    private String PASSWORD;

    private DatabaseConfiguration() {
        this.URL = "jdbc:mysql://localhost:3306/cine";
        this.USER = "root";
        this.PASSWORD = "B23070161";
    }

    public static DatabaseConfiguration getInstance() {
        if (instance == null) {
            instance = new DatabaseConfiguration();
        }
        return instance;
    }

    public String getURL() {return URL;}

    public String getUSER() {return USER;}

    public String getPASSWORD() {return PASSWORD;}
}