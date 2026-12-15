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
@Table(name = "patients")
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @OneToOne(optional = false)
    @JoinColumn(name = "idpersonne", nullable = false, unique = true)
    private Personne personne = new Personne();
    // Le binder du framework remplit directement les champs déclarés de Patient.
    @Transient private String nom;
    @Transient private String prenom;
    @Transient private String numeroTelephone;
    @Transient private LocalDate dateNaissance;
    @Transient private String adresse;
    @Transient private String email;
    @Transient private Integer sexeIdInput;
    @jakarta.persistence.Column(nullable = false) private String mdp;

    public Patient() { this.personne = new Personne(); }
    public Integer getId() { return id; }
    public Personne getPersonne() { return personne; }
    public void setPersonne(Personne personne) { this.personne = personne; }
    public String getNom() { return nom != null ? nom : personne == null ? null : personne.getNom(); }
    public void setNom(String value) { nom = value; if (personne != null) personne.setNom(value); }
    public String getPrenom() { return prenom != null ? prenom : personne == null ? null : personne.getPrenom(); }
    public void setPrenom(String value) { prenom = value; if (personne != null) personne.setPrenom(value); }
    public Integer getSexeId() {
        Sexe sexe = getSexe();
        return sexe == null ? sexeIdInput : sexe.getId();
    }
    public void setSexeId(Integer id) { sexeIdInput = id; }
    public Sexe getSexe() { return personne == null ? null : personne.getSexe(); }
    public void setSexe(Sexe sexe) {
        personne.setSexe(sexe);
        sexeIdInput = sexe == null ? null : sexe.getId();
    }
    public String getNumeroTelephone() { return numeroTelephone != null ? numeroTelephone : personne == null ? null : personne.getNumeroTelephone(); }
    public void setNumeroTelephone(String value) { numeroTelephone = value; if (personne != null) personne.setNumeroTelephone(value); }
    public LocalDate getDateNaissance() { return dateNaissance != null ? dateNaissance : personne == null ? null : personne.getDateNaissance(); }
    public void setDateNaissance(LocalDate value) { dateNaissance = value; if (personne != null) personne.setDateNaissance(value); }
    public String getAdresse() { return adresse != null ? adresse : personne == null ? null : personne.getAdresse(); }
    public void setAdresse(String value) { adresse = value; if (personne != null) personne.setAdresse(value); }
    public String getEmail() { return email != null ? email : personne == null ? null : personne.getEmail(); }
    public void setEmail(String value) { email = value; if (personne != null) personne.setEmail(value); }
    public String getMdp() { return mdp; }
    public void setMdp(String mdp) { this.mdp = mdp; }
}
