package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.math.BigDecimal;

@Entity
@Table(name = "param_consultations_fll")
public class ParamConsultationFll {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "param_consultations_id", nullable = false)
    private ParamConsultation paramConsultation;

    @ManyToOne(optional = false)
    @JoinColumn(name = "parametre_id", nullable = false)
    private Parametre parametre;

    @Transient
    private Integer paramConsultationsId;

    @Transient
    private Integer parametreId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valeur;

    public ParamConsultationFll() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getParamConsultationsId() {
        return paramConsultation == null ? paramConsultationsId : paramConsultation.getId();
    }

    public void setParamConsultationsId(Integer paramConsultationsId) {
        this.paramConsultationsId = paramConsultationsId;
    }

    public ParamConsultation getParamConsultation() {
        return paramConsultation;
    }

    public void setParamConsultation(ParamConsultation paramConsultation) {
        this.paramConsultation = paramConsultation;
        this.paramConsultationsId = paramConsultation == null ? null : paramConsultation.getId();
    }

    public Integer getParametreId() {
        return parametre == null ? parametreId : parametre.getId();
    }

    public void setParametreId(Integer parametreId) {
        this.parametreId = parametreId;
    }

    public Parametre getParametre() {
        return parametre;
    }

    public void setParametre(Parametre parametre) {
        this.parametre = parametre;
        this.parametreId = parametre == null ? null : parametre.getId();
    }

    public BigDecimal getValeur() {
        return valeur;
    }

    public void setValeur(BigDecimal valeur) {
        this.valeur = valeur;
    }
}