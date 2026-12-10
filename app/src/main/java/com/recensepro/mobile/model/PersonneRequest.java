package com.recensepro.mobile.model;

public class PersonneRequest {
    private final String numeroCni;
    private final String nom;
    private final String prenom;
    private final String dateNaissance; // format aaaa-mm-jj
    private final String sexe; // MASCULIN ou FEMININ
    private final String telephone;
    private final String profession;
    private final String situationMatrimoniale; // CELIBATAIRE, MARIE, DIVORCE, VEUF
    private final int nombreEnfants;
    private final Long localisationID; // même nom que dans l'API

    public PersonneRequest(String numeroCni, String nom, String prenom, String dateNaissance,
                           String sexe, String telephone, String profession,
                           String situationMatrimoniale, int nombreEnfants, Long localisationID) {
        this.numeroCni = numeroCni;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.telephone = telephone;
        this.profession = profession;
        this.situationMatrimoniale = situationMatrimoniale;
        this.nombreEnfants = nombreEnfants;
        this.localisationID = localisationID;
    }
}
