package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "param_consultations_fll")
public class ParamConsultationFll {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "param_consultations_id", nullable = false)
    private Integer paramConsultationsId;

    @Column(name = "parametre_id", nullable = false)
    private Integer parametreId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valeur;

    public ParamConsultationFll() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getParamConsultationsId() {
        return paramConsultationsId;
    }

    public void setParamConsultationsId(Integer paramConsultationsId) {
        this.paramConsultationsId = paramConsultationsId;
    }

    public Integer getParametreId() {
        return parametreId;
    }

    public void setParametreId(Integer parametreId) {
        this.parametreId = parametreId;
    }

    public BigDecimal getValeur() {
        return valeur;
    }

    public void setValeur(BigDecimal valeur) {
        this.valeur = valeur;
    }
}