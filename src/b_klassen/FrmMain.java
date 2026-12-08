package b_klassen;

import javax.swing.*;

public class FrmMain extends JFrame {

    private JButton btnAdd;
    private JButton btnSub;

    private JTextField txtZ1;
    private JTextField txtZ2;
    private JTextField txtErg;

    private JLabel lblGleich;
    private JPanel pnlMain;


    public FrmMain() {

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

        btnAdd.addActionListener(new ButtonListener(this,"+"));
        btnSub.addActionListener(new ButtonListener(this,"-"));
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
