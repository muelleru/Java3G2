package b_klassen;

import javax.swing.*;
import java.awt.event.*;

public class FrmMain2 extends JFrame {

    class ButtonListener implements ActionListener {
        private String op;
        public ButtonListener(  String op) {
            this.op = op;
        }
        @Override
        public void actionPerformed(ActionEvent e) {
            if(e.getSource() instanceof JButton tmp)
            {
                switch(tmp.getText()) {
                    case "+" -> onPlus();
                    case "-" -> onMinus();
                }
            }
//        switch(op) {
//            case "+" ->  main.onPlus();
//            case "-" -> main.onMinus();
//        }
        }
    }


    private JButton btnAdd;
    private JButton btnSub;

    private JTextField txtZ1;
    private JTextField txtZ2;
    private JTextField txtErg;

    private JLabel lblGleich;
    private JPanel pnlMain;


    public FrmMain2() {

        setBounds(0,0,530,105);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pnlMain = new JPanel(null);
        setContentPane(pnlMain);
        txtZ1 = new JTextField();
        txtZ1.setBounds(10,10,100,25);

        btnAdd = new JButton("+");
        btnAdd.setBounds(120,10,80,25);

        btnSub = new JButton("-");
        btnSub.setBounds(120,40,80,25);

        txtZ2 = new JTextField();
        txtZ2.setBounds(210,10,100,25);

        lblGleich = new JLabel(" => ");
        lblGleich.setBounds(320,10,80,25);

        txtErg = new JTextField();
        txtErg.setBounds(410,10,100,25);

        pnlMain.add(txtZ1);
        pnlMain.add(btnAdd);
        pnlMain.add(btnSub);
        pnlMain.add(txtZ2);
        pnlMain.add(lblGleich);
        pnlMain.add(txtErg);

      //  btnAdd.addActionListener(new ButtonListener("+"));
      //  btnSub.addActionListener(new ButtonListener("-"));
        // Anonyme Klasse und ein anonymes Objekt
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource() instanceof JButton tmp)
                {
                    switch(tmp.getText()) {
                        case "+" -> onPlus();
                        case "-" -> onMinus();
                    }
                }
            }
        });
        // ActionListener mit Lambda-Ausdruck
        btnSub.addActionListener( (e) -> {
            if(e.getSource() instanceof JButton tmp)
            {
                switch(tmp.getText()) {
                    case "+" -> onPlus();
                    case "-" -> onMinus();
                }
            }
        });

        ActionListener xyz = (abc) -> {};
        lblGleich.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                                // Inner this => MouseAdapter == this
                // Outer this => FrmMain2 ==> FrmMain2.this
                JOptionPane.showMessageDialog(FrmMain2.this,"HIER NICHT KLICKEN","ERROR",JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public void onPlus() {
        try {
            int z1 = Integer.parseInt(txtZ1.getText());
            int z2 = Integer.parseInt(txtZ2.getText());
            int res = z1+z2;
            txtErg.setText(Integer.toString(res));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }

    public void onMinus() {
        try {
            int z1 = Integer.parseInt(txtZ1.getText());
            int z2 = Integer.parseInt(txtZ2.getText());
            int res = z1-z2;
            txtErg.setText(Integer.toString(res));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }


}

