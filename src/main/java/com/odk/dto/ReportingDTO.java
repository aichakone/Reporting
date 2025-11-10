package com.odk.dto;

public class ReportingDTO {

    private String participantNom;
    private String participantPrenom;
    private String participantEmail;
    private String participantTelephone;
    private String genre;
    private String activiteNom;
    private String entiteNom;

    public ReportingDTO(String participantNom, String participantPrenom, String participantEmail,
                        String participantTelephone, String universite,
                        String activiteNom, String entiteNom) {
        this.participantNom = participantNom;
        this.participantPrenom = participantPrenom;
        this.participantEmail = participantEmail;
        this.participantTelephone = participantTelephone;
        this.genre= genre;
        this.activiteNom = activiteNom;
        this.entiteNom = entiteNom;
    }

    // Getters et Setters
    public String getParticipantNom() { return participantNom; }
    public void setParticipantNom(String participantNom) { this.participantNom = participantNom; }

    public String getParticipantPrenom() { return participantPrenom; }
    public void setParticipantPrenom(String participantPrenom) { this.participantPrenom = participantPrenom; }

    public String getParticipantEmail() { return participantEmail; }
    public void setParticipantEmail(String participantEmail) { this.participantEmail = participantEmail; }

    public String getParticipantTelephone() { return participantTelephone; }
    public void setParticipantTelephone(String participantTelephone) { this.participantTelephone = participantTelephone; }

    public String getUniversite() { return genre; }
    public void setUniversite(String genre) { this.genre = genre; }

    public String getActiviteNom() { return activiteNom; }
    public void setActiviteNom(String activiteNom) { this.activiteNom = activiteNom; }

    public String getEntiteNom() { return entiteNom; }
    public void setEntiteNom(String entiteNom) { this.entiteNom = entiteNom; }
}
