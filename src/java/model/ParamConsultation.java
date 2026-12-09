package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "param_consultations")
public class ParamConsultation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "consultation_id", nullable = false)
    private Consultation consultation;

    @Transient
    private Integer consultationIdInput;

    @OneToMany(mappedBy = "paramConsultation")
    private List<ParamConsultationFll> valeurs = new ArrayList<>();

    public ParamConsultation() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getConsultationId() {
        return consultation == null ? consultationIdInput : consultation.getId();
    }

    public void setConsultationId(Integer consultationId) {
        this.consultationIdInput = consultationId;
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
        this.consultationIdInput = consultation == null ? null : consultation.getId();
    }

    public List<ParamConsultationFll> getValeurs() {
        return valeurs;
    }
}