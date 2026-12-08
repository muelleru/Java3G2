package b_klassen;

import global.Workable;

import javax.swing.*;

public class KlassenTest extends Workable {
    public KlassenTest(boolean active) {
        super(active);
    }

    @Override
    public void doWork() {
        SwingUtilities.invokeLater(() -> {
            FrmMain2 frm1 = new FrmMain2();
        });
        SwingUtilities.invokeLater(() -> {
            FrmMain frm = new FrmMain();
        });
    }
}
