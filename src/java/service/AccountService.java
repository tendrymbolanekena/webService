package service;

import dao.InsertionDao;
import model.Users;
import java.util.List;

public class AccountService {
    private final InsertionDao dao = new InsertionDao();

    public boolean emailExiste(String email) {
        return dao.find(Users.class, List.of("email"), List.of(email)) != null;
    }
    public void creer(String email, String motDePasse) {
        Users user = new Users();
        user.setEmail(email);
        user.setMdp(motDePasse);
        dao.insert(user);
    }
    public Users authentifier(String email, String motDePasse) {
        return dao.find(Users.class, List.of("email", "mdp"), List.of(email, motDePasse));
    }
}
