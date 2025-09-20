package annotations;

import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.Properties;
public class ConfigValueProcessor {
	public static void injectConfig(Object obj, String propertiesFile) throws Exception {
        Properties props = new Properties();
        props.load(new FileInputStream(propertiesFile));

        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(ConfigValue.class)) {
                ConfigValue annotation = field.getAnnotation(ConfigValue.class);
                String value = props.getProperty(annotation.key());

                field.setAccessible(true);
                field.set(obj, value);
            }
        }
    }
}