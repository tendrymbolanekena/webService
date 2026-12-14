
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
import java.time.LocalDate;

@Entity
@Table(name = "ordonnances_fll")
public class OrdonnanceFll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ordonnance_id", nullable = false)
    private Ordonnance ordonnance;

    @ManyToOne(optional = false)
    @JoinColumn(name = "medicament_id", nullable = false)
    private Medicament medicament;

    @Transient
    private Integer ordonnanceId;

    @Transient
    private Integer medicamentId;

    @Column(nullable = false)
    private Integer quantite;

    @Column(nullable = false, length = 255)
    private String posologie;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(nullable = false)
    private Integer duree;

    @Column(name = "unite_duree", nullable = false, length = 20)
    private String uniteDuree;

    public OrdonnanceFll() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getOrdonnanceId() {
        return ordonnance == null ? ordonnanceId : ordonnance.getId();
    }

    public void setOrdonnanceId(Integer ordonnanceId) {
        this.ordonnanceId = ordonnanceId;
    }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
        this.ordonnanceId = ordonnance == null ? null : ordonnance.getId();
    }

    public Integer getMedicamentId() {
        return medicament == null ? medicamentId : medicament.getId();
    }

    public void setMedicamentId(Integer medicamentId) {
        this.medicamentId = medicamentId;
    }

    public Medicament getMedicament() {
        return medicament;
    }

    public void setMedicament(Medicament medicament) {
        this.medicament = medicament;
        this.medicamentId = medicament == null ? null : medicament.getId();
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public String getPosologie() {
        return posologie;
    }

    public void setPosologie(String posologie) {
        this.posologie = posologie;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Integer getDuree() {
        return duree;
    }

    public void setDuree(Integer duree) {
        this.duree = duree;
    }

    public String getUniteDuree() {
        return uniteDuree;
    }

    public void setUniteDuree(String uniteDuree) {
        this.uniteDuree = uniteDuree;
    }
}
