package b_klassen;

import javax.swing.*;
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
        if(e.getSource() instanceof JButton tmp)
        {
            switch(tmp.getText()) {
                case "+" ->  main.onPlus();
                case "-" -> main.onMinus();
            }
        }
//        switch(op) {
//            case "+" ->  main.onPlus();
//            case "-" -> main.onMinus();
//        }
    }
}
