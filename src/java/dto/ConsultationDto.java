package dto;

import java.util.ArrayList;
import java.util.List;

public class ConsultationDto {
    private Integer id;
    private String medicin;
    private Integer patientId;
    private String etablissement;
    private java.time.LocalDate daty;
    private List<LigneOrdonnanceDto> lignes = new ArrayList<>();
    private List<ValeurParametreDto> parametres = new ArrayList<>();

    public ConsultationDto() { }

    public ConsultationDto(Integer id, String medicin, Integer patientId, String etablissement,
            List<LigneOrdonnanceDto> lignes, List<ValeurParametreDto> parametres , java.time.LocalDate daty) {
        this.id = id;
        this.medicin = medicin;
        this.patientId = patientId;
        this.etablissement = etablissement;
        this.daty = daty;
        setLignes(lignes);
        setParametres(parametres);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getMedicin() { return medicin; }
    public void setMedicin(String medicin) { this.medicin = medicin; }
    public java.time.LocalDate getDaty() { return daty; }
    public void setDaty(java.time.LocalDate daty) { this.daty = daty; }
    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }
    public String getEtablissement() { return etablissement; }
    public void setEtablissement(String etablissement) { this.etablissement = etablissement; }
    public List<LigneOrdonnanceDto> getLignes() { return lignes; }
    public void setLignes(List<LigneOrdonnanceDto> lignes) {
        this.lignes = lignes == null ? new ArrayList<>() : new ArrayList<>(lignes);
    }
    public List<ValeurParametreDto> getParametres() { return parametres; }
    public void setParametres(List<ValeurParametreDto> parametres) {
        this.parametres = parametres == null ? new ArrayList<>() : new ArrayList<>(parametres);
    }

    public static class LigneOrdonnanceDto {
        private Integer id;
        private Integer medicamentId;
        private String medicament;
        private Integer quantite;
        private String posologie;
        private java.time.LocalDate dateDebut;
        private Integer duree;
        private String uniteDuree;

        public LigneOrdonnanceDto(Integer id, Integer medicamentId, String medicament, Integer quantite,
                String posologie, java.time.LocalDate dateDebut, Integer duree, String uniteDuree) {
            this.id = id; this.medicamentId = medicamentId; this.medicament = medicament;
            this.quantite = quantite; this.posologie = posologie; this.dateDebut = dateDebut;
            this.duree = duree; this.uniteDuree = uniteDuree;
        }
        public Integer getId() { return id; }
        public Integer getMedicamentId() { return medicamentId; }
        public String getMedicament() { return medicament; }
        public Integer getQuantite() { return quantite; }
        public String getPosologie() { return posologie; }
        public java.time.LocalDate getDateDebut() { return dateDebut; }
        public Integer getDuree() { return duree; }
        public String getUniteDuree() { return uniteDuree; }
    }

    public static class ValeurParametreDto {
        private Integer id;
        private Integer parametreId;
        private String parametre;
        private java.math.BigDecimal valeur;

        public ValeurParametreDto(Integer id, Integer parametreId, String parametre, java.math.BigDecimal valeur) {
            this.id = id; this.parametreId = parametreId; this.parametre = parametre; this.valeur = valeur;
        }
        public Integer getId() { return id; }
        public Integer getParametreId() { return parametreId; }
        public String getParametre() { return parametre; }
        public java.math.BigDecimal getValeur() { return valeur; }
    }
}
