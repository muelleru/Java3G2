package b_klassen;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonListener implements ActionListener {
    private FrmMain main;
    private String op;
    public ButtonListener(FrmMain main, String op) {
        this.main = main;
        this.op = op;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        switch(op) {
         case "+" ->  main.onPlus();
         case "-" -> main.onMinus();
        }
    }
}
