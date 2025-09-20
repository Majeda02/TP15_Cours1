package annotations;

import java.lang.reflect.Method;
import java.util.Arrays;

public class SecurityProcessor {
    private static String currentUserRole = "USER"; // rôle actuel de l’utilisateur

    public static void setCurrentUserRole(String role) {
        currentUserRole = role;
    }

    public static Object invoke(Object obj, String methodName, Object... args) throws Exception {
        Method method = obj.getClass().getMethod(methodName, 
            Arrays.stream(args).map(Object::getClass).toArray(Class[]::new));

        if (method.isAnnotationPresent(RequiresRole.class)) {
            RequiresRole requiresRole = method.getAnnotation(RequiresRole.class);
            if (!requiresRole.value().equals(currentUserRole)) {
                throw new SecurityException("Accès refusé : rôle requis = " + requiresRole.value());
            }
        }

        return method.invoke(obj, args);
    }
}
