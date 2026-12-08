package a_verschiedenes.defaults;

public interface Tier {

    void fressen(int menge);
    void schreien();
    void laufen(int strecke);

    default void info() {
        System.out.println("Das Tier macht ");
        schreien();
    }
    static void test() {
        System.out.println("test");
    }
}
