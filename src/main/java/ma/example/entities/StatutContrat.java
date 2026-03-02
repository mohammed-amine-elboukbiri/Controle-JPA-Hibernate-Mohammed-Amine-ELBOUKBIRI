package ma.example.entities;

import javax.persistence.Entity;

@Entity
public enum StatutContrat {
    ACTIF,
    RESILIE,
    SUSPENDU;

    StatutContrat() {
    }
}

