package a_verschiedenes.nonnull;

import global.Workable;

import java.util.Objects;

public class NonNull extends Workable {
    private String data;

    public NonNull(boolean active) {
        super(active);
    }

    public void test1(String text) {
        if(text != null) {
            System.out.println(text.toUpperCase());
        } else {
            System.out.println("NULLLLLLL");
        }
    }

    public void test2(String text) {
        try {
            // Vorbedingung

            Objects.requireNonNull(text, "Der Text darf nicht leer sein");
            System.out.println("START");
            System.out.println(text.toUpperCase());
        } catch (NullPointerException ex) {
            System.out.println(ex.getMessage());
        }
        // String tmp = text != null ? text : "ALTERNATIVTEXT"
        String tmp = Objects.requireNonNullElse(text,"ALTERNATIVTEXT");
        System.out.println(tmp);
    }

    @Override
    public void doWork() {
        test2(data);
    }
}
