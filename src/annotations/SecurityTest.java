package annotations;

public class SecurityTest {
    public static void main(String[] args) throws Exception {
        UserService service = new UserService();

        
        try {
            SecurityProcessor.invoke(service, "supprimerUtilisateur", "Kenza");
        } catch (SecurityException e) {
            System.out.println(e.getMessage());
        }

        // Cas 2: bon rôle
        SecurityProcessor.setCurrentUserRole("ADMIN");
        SecurityProcessor.invoke(service, "supprimerUtilisateur", "Kenza");
    }
}