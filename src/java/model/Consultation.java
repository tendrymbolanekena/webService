package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "consultations")
public class Consultation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "medicin_id", nullable = false)
    private Integer medicinId;

    @Column(name = "patient_id", nullable = false)
    private Integer patientId;

    @Column(name = "etablissement_id", nullable = false)
    private Integer etablissementId;

    @Column(name = "daty", nullable = false)
    private java.time.LocalDate daty;

    public Consultation() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getMedicinId() {
        return medicinId;
    }

    public void setMedicinId(Integer medicinId) {
        this.medicinId = medicinId;
    }

    public Integer getPatientId() {
        return patientId;
    }

    public void setPatientId(Integer patientId) {
        this.patientId = patientId;
    }

    public Integer getEtablissementId() {
        return etablissementId;
    }

    public void setEtablissementId(Integer etablissementId) {
        this.etablissementId = etablissementId;
    }

    public java.time.LocalDate getDaty() {
        return daty;
    }

    public void setDaty(java.time.LocalDate daty) {
        this.daty = daty;
    }
}