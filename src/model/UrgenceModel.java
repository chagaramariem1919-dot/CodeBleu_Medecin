package model;

import java.io.Serializable;

public class UrgenceModel implements Serializable {
    private long id;
    private String type;
    private String chambre;
    private String declarant;

    public UrgenceModel(long id, String type, String chambre, String declarant) {
        this.id = id;
        this.type = type;
        this.chambre = chambre;
        this.declarant = declarant;
    }

    public long getId() { return id; }
    public String getType() { return type; }
    public String getChambre() { return chambre; }
    public String getDeclarant() { return declarant; }

    @Override
    public String toString() {
        return "Urgence #" + id + " - " + type + " (Chambre: " + chambre + ", Déclarant: " + declarant + ")";
    }
}
