package service;

import dao.InsertionDao;
import dto.ConsultationDto;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import model.Consultation;
import model.Etablissement;
import model.Medicament;
import model.Medicin;
import model.Ordonnance;
import model.OrdonnanceFll;
import model.ParamConsultation;
import model.ParamConsultationFll;
import model.Parametre;
import model.Patient;


public class ConsultationService {
    private final InsertionDao dao = new InsertionDao();
    public Patient patient(int id) { return dao.findById(Patient.class, id); }
    public Medicin medecin(int id) { return dao.findById(Medicin.class, id); }
    public Etablissement etablissement(int id) { return dao.findById(Etablissement.class, id); }
    public List<Medicin> medecins() { return dao.findAll(Medicin.class); }
    public List<Etablissement> etablissements() { return dao.findAll(Etablissement.class); }
    public List<Patient> patients() { return dao.findAll(Patient.class); }
    public Consultation consultation(int id) { return dao.findById(Consultation.class, id); }
    public Parametre parametre(int id) { return dao.findById(Parametre.class, id); }
    public Medicament medicament(int id) { return dao.findById(Medicament.class, id); }
    public List<Parametre> parametres() { return dao.findAll(Parametre.class); }
    public List<Medicament> medicaments() { return dao.findAll(Medicament.class); }

    public Consultation creer(Consultation consultation) {
        dao.insert(consultation);
        ParamConsultation parent = new ParamConsultation();
        parent.setConsultation(consultation);
        dao.insert(parent);
        return consultation;
    }
    public void ajouterParametre(int consultationId, int parametreId, BigDecimal valeur) {
        Consultation consultation = consultation(consultationId);
        Parametre ref = parametre(parametreId);
        List<ParamConsultation> parents = dao.findAllByField(ParamConsultation.class, "consultation.id", consultationId);
        ParamConsultation parent = parents.isEmpty() ? null : parents.get(0);
        if (parent == null) {
            parent = new ParamConsultation();
            parent.setConsultation(consultation);
            parent = dao.insert(parent);
        }
        ParamConsultationFll ligne = new ParamConsultationFll();
        ligne.setParamConsultation(parent);
        ligne.setParametre(ref);
        ligne.setValeur(valeur);
        dao.insert(ligne);
    }
    public void ajouterOrdonnance(int consultationId, int medicamentId, int quantite, String posologie,
            LocalDate debut, int duree, String uniteDuree) {
        Consultation consultation = consultation(consultationId);
        Medicament medicament = medicament(medicamentId);
        List<Ordonnance> ordonnances = dao.findAllByField(Ordonnance.class, "consultation.id", consultationId);
        Ordonnance ordonnance = ordonnances.isEmpty() ? null : ordonnances.get(0);
        if (ordonnance == null) {
            ordonnance = new Ordonnance();
            ordonnance.setConsultation(consultation);
            ordonnance = dao.insert(ordonnance);
        }
        OrdonnanceFll ligne = new OrdonnanceFll();
        ligne.setMedicamentId(medicamentId);
        ligne.setQuantite(quantite);
        ligne.setPosologie(posologie);
        ligne.setDateDebut(debut);
        ligne.setDuree(duree);
        ligne.setUniteDuree(uniteDuree);
        ligne.setOrdonnance(ordonnance);
        ligne.setMedicament(medicament);
        dao.insert(ligne);
    }
    public List<ParamConsultationFll> valeursParametres(int consultationId) {
        List<ParamConsultation> parents = dao.findAllByField(ParamConsultation.class, "consultation.id", consultationId);
        return parents.isEmpty() ? List.of() : dao.findAllByField(ParamConsultationFll.class, "paramConsultation.id", parents.get(0).getId());
    }
    public Ordonnance ordonnance(int consultationId) {
        List<Ordonnance> rows = dao.findAllByField(Ordonnance.class, "consultation.id", consultationId);
        return rows.isEmpty() ? null : rows.get(0);
    }
    public List<OrdonnanceFll> lignesOrdonnance(int consultationId) {
        Ordonnance ordonnance = ordonnance(consultationId);
        return ordonnance == null ? List.of() : dao.findAllByField(OrdonnanceFll.class, "ordonnance.id", ordonnance.getId());
    }   

    public ConsultationDto getConsultationDto(int id) {
        Consultation consultation = consultation(id);
        if (consultation == null) return null;
        Medicin medecin = medecin(consultation.getMedicinId());
        Etablissement etablissement = etablissement(consultation.getEtablissementId());
        List<ConsultationDto.LigneOrdonnanceDto> lignes = lignesOrdonnance(id).stream()
                .map(ligne -> {
                    Medicament medicamentLigne = medicament(ligne.getMedicamentId());
                    return new ConsultationDto.LigneOrdonnanceDto(ligne.getId(), ligne.getMedicamentId(),
                            medicamentLigne == null ? null : medicamentLigne.getLibelle(), ligne.getQuantite(),
                            ligne.getPosologie(), ligne.getDateDebut(), ligne.getDuree(), ligne.getUniteDuree());
                }).toList();
        List<ConsultationDto.ValeurParametreDto> parametres = valeursParametres(id).stream()
                .map(ligne -> {
                    Parametre parametreLigne = parametre(ligne.getParametreId());
                    return new ConsultationDto.ValeurParametreDto(ligne.getId(), ligne.getParametreId(),
                            parametreLigne == null ? null : parametreLigne.getLibelle(), ligne.getValeur());
                }).toList();
        return new ConsultationDto(
                consultation.getId(),
                medecin == null ? null : medecin.getNom(),
                consultation.getPatientId(),
                etablissement == null ? null : etablissement.getNom(),
                lignes,
                parametres , consultation.getDaty());
    }

    public List<ConsultationDto> getAllConsultationsDto(int patientId) {
        List<Consultation> consultations = dao.findAllByField(Consultation.class, "patientId", patientId);
        return consultations.stream()
                .map(consultation -> getConsultationDto(consultation.getId()))
                .toList();
    }
}
