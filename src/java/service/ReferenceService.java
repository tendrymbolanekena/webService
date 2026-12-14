package service;

import dao.InsertionDao;
import model.Etablissement;
import model.Medicament;
import model.Parametre;
import java.util.List;

public class ReferenceService {
    private final InsertionDao dao = new InsertionDao();
    public void ajouter(Etablissement value) { dao.insert(value); }
    public void ajouter(Parametre value) { dao.insert(value); }
    public void ajouter(Medicament value) { dao.insert(value); }
    public List<Etablissement> etablissements() { return dao.findAll(Etablissement.class); }
    public List<Parametre> parametres() { return dao.findAll(Parametre.class); }
    public List<Medicament> medicaments() { return dao.findAll(Medicament.class); }
}
