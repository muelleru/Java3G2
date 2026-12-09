package g_reflections;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.*;

public class CsvSerializer {


    public static String createHeader(Class meta) {

        SortedMap<Integer, String> felder = new TreeMap<>();
        int index = 1000;
        for (Field f : meta.getDeclaredFields()) {
            CsvName nameAnnotation = f.getAnnotation(CsvName.class);
            CsvIgnore ignoreAnnotation = f.getAnnotation(CsvIgnore.class);
            if (ignoreAnnotation == null) {
                if (nameAnnotation == null) { // kein CsvName
                    felder.put(index, f.getName());
                    index++;
                } else {
                    felder.put(nameAnnotation.position(), nameAnnotation.name());
                }
            } // else: CsvIgnore ist gesetzt
        }
        return String.join(";", felder.values());
    }

    public static <T> String serialize(T object) {
        Class meta = object.getClass();
        int index = 1000;
        SortedMap<Integer, String> felder = new TreeMap<>();
        for (Field f : meta.getDeclaredFields()) {
            f.setAccessible(true);
            CsvName nameAnnotation = f.getAnnotation(CsvName.class);
            CsvIgnore ignoreAnnotation = f.getAnnotation(CsvIgnore.class);
            try {
                if (ignoreAnnotation == null) {
                    String data = f.get(object).toString();
                    if (nameAnnotation == null) { // kein CsvName
                        felder.put(index, data);
                        index++;
                    } else {
                        felder.put(nameAnnotation.position(), data);
                    }
                } // else: CsvIgnore ist gesetzt
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return String.join(";", felder.values());
    }

    public static <T> T deserialize(Class meta, String csv) {
        // 1;Waldi;grün;12
        try {
            Constructor ctr = meta.getConstructor();
            T object = (T) ctr.newInstance(); // z.b. new Hamster
            String[] fields = csv.split(";");
            int index = 1000;
            SortedMap<Integer, Field> felder = new TreeMap<>();
            for (Field f : meta.getDeclaredFields()) {
                f.setAccessible(true);
                CsvName nameAnnotation = f.getAnnotation(CsvName.class);
                CsvIgnore ignoreAnnotation = f.getAnnotation(CsvIgnore.class);
                if (ignoreAnnotation == null) {
                    String data = f.get(object).toString();
                    if (nameAnnotation == null) { // kein CsvName
                        felder.put(index, f);
                        index++;
                    } else {
                        felder.put(nameAnnotation.position(), f);
                    }
                }
            }
            int i = 0;
            for (Field f : felder.values()) {
                f.setAccessible(true);
                // Typen???
                if (f.getType() == int.class) {
                    f.set(object, Integer.parseInt(fields[i++]));
                } else if (f.getType() == double.class) {
                    f.set(object, Double.parseDouble(fields[i++]));
                } else { // String
                    f.set(object, fields[i++]);
                }
            }
            return object;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException();
        }
    }
}