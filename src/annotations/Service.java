package annotations;

public class Service {
	   @Loggable
	    public String direBonjour(String nom) {
	        return "Bonjour, " + nom;
	    }
	}