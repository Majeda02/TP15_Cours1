package annotations;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.Arrays;

public class LoggerProcessor {

    public static Object invoke(Object obj, String methodName, Object... args) throws Exception {
        Method method = obj.getClass().getMethod(methodName, 
            Arrays.stream(args).map(Object::getClass).toArray(Class[]::new));

        if (method.isAnnotationPresent(Loggable.class)) {
            System.out.println("[LOG] Appel méthode: " + methodName);
            System.out.println("[LOG] Heure: " + LocalDateTime.now());
            System.out.println("[LOG] Paramètres: " + Arrays.toString(args));
        }

        Object result = method.invoke(obj, args);

        if (method.isAnnotationPresent(Loggable.class)) {
            System.out.println("[LOG] Valeur de retour: " + result);
        }

        return result;
    }
}
