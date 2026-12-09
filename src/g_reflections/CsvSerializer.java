package g_reflections;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.*;

public class CsvSerializer {


    public static String createHeader(Class meta) {

        SortedMap<Integer,String> felder = new TreeMap<>();
        int index = 1000;
        for (Field f : meta.getDeclaredFields()) {
            CsvName nameAnnotation = f.getAnnotation(CsvName.class);
            CsvIgnore ignoreAnnotation = f.getAnnotation(CsvIgnore.class);
            if (ignoreAnnotation == null) {
                if (nameAnnotation == null) { // kein CsvName
                     felder.put(index, f.getName());
                     index++;
                } else {
                    felder.put(nameAnnotation.position(),nameAnnotation.name());
                }
            } // else: CsvIgnore ist gesetzt
        }
        return String.join(";",felder.values());
    }

    public static <T> String serialize(T object) {
        return "NOT IMPLEMENTED";
    }


}
