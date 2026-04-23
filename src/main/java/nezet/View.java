package nezet;
import javax.swing.*;
import java.awt.*;
import main.Modell;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
public class View extends JFrame{
private JButton emelBtn;
private JTextField szazalek;
private JTextPane osszestermek;
private JButton termekKategoriakBtn;
private JLabel lb;
private Modell m = new Modell();

public View(){

setTitle("termékek");
setSize(600,500);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLocationRelativeTo(null);
init();
JPanel pnl = new JPanel(new FlowLayout());
pnl.add(szazalek);
pnl.add(lb);
pnl.add(emelBtn);
pnl.add(osszestermek);
    add(pnl, BorderLayout.NORTH);
termekKategoriakBtn.setText("mutass minden kategóriát");
emelBtn.setText("emeld az árakat");
JPanel pbn = new JPanel(new FlowLayout());
pbn.add(osszestermek);
osszestermek.setPreferredSize(new Dimension(300, 100));
add(pbn, BorderLayout.SOUTH);
}
public void init(){

    this.setVisible(true);
    setLayout(new BorderLayout());
    emelBtn = new JButton();
    emelBtn.setSize(20,20);
    emelBtn.addActionListener(e -> OnKlikk());
    lb = new JLabel("Hány százalékkal emelnéd a termékek árát?");
   szazalek= new JTextField(10);
   osszestermek = new JTextPane();
   termekKategoriakBtn = new JButton();

}
public void OnKlikk(){
    int szam = Integer.parseInt(szazalek.getText());
    m.fileBeolvasas("termek.txt");
    osszestermek.setText(m.emeles(szam).toString());

}
}
