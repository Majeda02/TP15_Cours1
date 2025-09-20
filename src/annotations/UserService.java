package annotations;

public class UserService {
    
    @RequiresRole("ADMIN")
    public void supprimerUtilisateur(String nom) {
        System.out.println("Utilisateur supprimé: " + nom);
    }
}