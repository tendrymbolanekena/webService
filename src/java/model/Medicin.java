package model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.time.LocalDate;

@Entity
@Table(name = "medicins")
public class Medicin {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @OneToOne(optional = false)
    @JoinColumn(name = "idpersonne", nullable = false, unique = true)
    private Personne personne = new Personne();
    @Transient private Integer sexeIdInput;
    @jakarta.persistence.Column(nullable = false) private String mdp;

    public Medicin() { this.personne = new Personne(); }
    public Integer getId() { return id; }
    public Personne getPersonne() { return personne; }
    public void setPersonne(Personne personne) { this.personne = personne; }
    public String getNom() { return personne == null ? null : personne.getNom(); }
    public void setNom(String value) { personne.setNom(value); }
    public String getPrenom() { return personne == null ? null : personne.getPrenom(); }
    public void setPrenom(String value) { personne.setPrenom(value); }
    public Integer getSexeId() { Sexe s = getSexe(); return s == null ? sexeIdInput : s.getId(); }
    public void setSexeId(Integer id) { sexeIdInput = id; }
    public Sexe getSexe() { return personne == null ? null : personne.getSexe(); }
    public void setSexe(Sexe sexe) { personne.setSexe(sexe); sexeIdInput = sexe == null ? null : sexe.getId(); }
    public String getNumeroTelephone() { return personne == null ? null : personne.getNumeroTelephone(); }
    public void setNumeroTelephone(String value) { personne.setNumeroTelephone(value); }
    public LocalDate getDateNaissance() { return personne == null ? null : personne.getDateNaissance(); }
    public void setDateNaissance(LocalDate value) { personne.setDateNaissance(value); }
    public String getAdresse() { return personne == null ? null : personne.getAdresse(); }
    public void setAdresse(String value) { personne.setAdresse(value); }
    public String getEmail() { return personne == null ? null : personne.getEmail(); }
    public void setEmail(String value) { personne.setEmail(value); }
    public String getMdp() { return mdp; }
    public void setMdp(String mdp) { this.mdp = mdp; }
}
