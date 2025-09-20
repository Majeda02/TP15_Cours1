package annotations;

public class LogTest {
    public static void main(String[] args) throws Exception {
        Service service = new Service();
        LoggerProcessor.invoke(service, "direBonjour", "Majeda");
    }
}

