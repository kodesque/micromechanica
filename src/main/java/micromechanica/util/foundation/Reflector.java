package micromechanica.util.foundation;

import java.lang.reflect.Field;

public class Reflector {

    public static Object getPrivate(Object from, String name) {

        try {
            Field field = from.getClass().getDeclaredField(name);
            field.setAccessible(true);

            return field.get(from);

        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
            return null;
        }
    }

}
