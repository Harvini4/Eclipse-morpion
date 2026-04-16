import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Morpion extends JFrame implements ActionListener {

    private JButton this_btsave = new JButton("Save");
    private JButton this_btrejouer = new JButton("Rejouer");
    private JButton this_btquitter = new JButton("Quitter");

    private JButton this_bta = new JButton("");
    private JButton this_btb = new JButton("");
    private JButton this_btc = new JButton("");
    private JButton this_btd = new JButton("");
    private JButton this_bte = new JButton("");
    private JButton this_btf = new JButton("");
    private JButton this_btg = new JButton("");
    private JButton this_bth = new JButton("");
    private JButton this_bti = new JButton("");

    private JRadioButton this_rbDuo = new JRadioButton("Duo");
    private JRadioButton this_rbIA = new JRadioButton("IA");

    private JLabel this_lblJ1 = new JLabel("Joueur 1 :");
    private JLabel this_lblJ2 = new JLabel("Joueur 2 :");
    private JTextField this_txtJ1 = new JTextField();
    private JTextField this_txtJ2 = new JTextField();

    private JTextArea this_historique = new JTextArea();

    private boolean this_tourJ1 = true;
    private Random this_random = new Random();

    public Morpion() {

        this.setTitle("Application Morpion 2026");
        this.setBounds(200, 100, 500, 400);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.getContentPane().setBackground(new Color(227, 181, 172));
        this.setLayout(null);

        Font police = new Font("Arial", Font.BOLD, 20);

        JButton[] boutons = {
            this.this_bta, this.this_btb, this.this_btc,
            this.this_btd, this.this_bte, this.this_btf,
            this.this_btg, this.this_bth, this.this_bti
        };

        int x = 300;
        int y = 80;

        for (int i = 0; i < boutons.length; i++) {
            boutons[i].setBounds(x, y, 50, 50);
            boutons[i].setFont(police);
            boutons[i].addActionListener(this);
            this.add(boutons[i]);

            x += 50;
            if ((i + 1) % 3 == 0) {
                x = 300;
                y += 50;
            }
        }

        this.this_btsave.setBounds(220, 340, 100, 30);
        this.this_btrejouer.setBounds(310, 340, 100, 30);
        this.this_btquitter.setBounds(400, 340, 100, 30);

        this.add(this.this_btsave);
        this.add(this.this_btrejouer);
        this.add(this.this_btquitter);

        this.this_btrejouer.addActionListener(this);
        this.this_btquitter.addActionListener(this);

        this.this_rbDuo.setBounds(250, 40, 80, 25);
        this.this_rbIA.setBounds(340, 40, 80, 25);

        ButtonGroup bg = new ButtonGroup();
        bg.add(this.this_rbDuo);
        bg.add(this.this_rbIA);
        this.this_rbDuo.setSelected(true);

        this.add(this.this_rbDuo);
        this.add(this.this_rbIA);

        this.this_lblJ1.setBounds(20, 20, 80, 25);
        this.this_txtJ1.setBounds(100, 20, 120, 25);
        this.this_lblJ2.setBounds(20, 55, 80, 25);
        this.this_txtJ2.setBounds(100, 55, 120, 25);

        this.add(this.this_lblJ1);
        this.add(this.this_txtJ1);
        this.add(this.this_lblJ2);
        this.add(this.this_txtJ2);

        this.this_historique.setBounds(20, 120, 200, 200);
        this.this_historique.setEditable(false);
        this.add(this.this_historique);

        this.this_rbIA.addActionListener(e -> {
            this.this_txtJ2.setText("IA");
            this.this_txtJ2.setEnabled(false);
        });

        this.this_rbDuo.addActionListener(e -> {
            this.this_txtJ2.setText("");
            this.this_txtJ2.setEnabled(true);
        });

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton bouton = (JButton) e.getSource();

        if (bouton == this.this_btquitter) {
            System.exit(0);
        }

        if (bouton == this.this_btrejouer) {
            this.resetJeu();
            return;
        }

        if (this.this_txtJ1.getText().isEmpty() || this.this_txtJ2.getText().isEmpty()) {
            this.this_historique.append("Veuillez entrer les noms des joueurs\n");
            return;
        }

        if (!bouton.getText().equals("")) return;

        this.jouerHumain(bouton);

        if (this.this_rbIA.isSelected() && !this.this_tourJ1) {
            this.jouerIA();
        }
    }

    private void jouerHumain(JButton bouton) {

        String symbole = this.this_tourJ1 ? "X" : "O";
        String joueur = this.this_tourJ1 ? this.this_txtJ1.getText() : this.this_txtJ2.getText();

        bouton.setText(symbole);
        bouton.setEnabled(false);
        this.this_historique.append(joueur + " a joué\n");

        if (this.aGagne(symbole)) {
            this.this_historique.append("🏆 " + joueur + " a gagné !\n");
            this.finPartie();
            return;
        }

        this.this_tourJ1 = !this.this_tourJ1;
    }

    private void jouerIA() {

        JButton[] boutons = {
            this.this_bta, this.this_btb, this.this_btc,
            this.this_btd, this.this_bte, this.this_btf,
            this.this_btg, this.this_bth, this.this_bti
        };

        while (true) {
            JButton b = boutons[this.this_random.nextInt(9)];
            if (b.getText().equals("")) {
                b.setText("O");
                b.setEnabled(false);
                this.this_historique.append("IA a joué\n");

                if (this.aGagne("O")) {
                    this.this_historique.append("🤖 IA a gagné !\n");
                    this.finPartie();
                }

                this.this_tourJ1 = true;
                break;
            }
        }
    }

    private boolean aGagne(String s) {
        return
            this.this_bta.getText().equals(s) && this.this_btb.getText().equals(s) && this.this_btc.getText().equals(s) ||
            this.this_btd.getText().equals(s) && this.this_bte.getText().equals(s) && this.this_btf.getText().equals(s) ||
            this.this_btg.getText().equals(s) && this.this_bth.getText().equals(s) && this.this_bti.getText().equals(s) ||

            this.this_bta.getText().equals(s) && this.this_btd.getText().equals(s) && this.this_btg.getText().equals(s) ||
            this.this_btb.getText().equals(s) && this.this_bte.getText().equals(s) && this.this_bth.getText().equals(s) ||
            this.this_btc.getText().equals(s) && this.this_btf.getText().equals(s) && this.this_bti.getText().equals(s) ||

            this.this_bta.getText().equals(s) && this.this_bte.getText().equals(s) && this.this_bti.getText().equals(s) ||
            this.this_btc.getText().equals(s) && this.this_bte.getText().equals(s) && this.this_btg.getText().equals(s);
    }

    private void finPartie() {
        JButton[] boutons = {
            this.this_bta, this.this_btb, this.this_btc,
            this.this_btd, this.this_bte, this.this_btf,
            this.this_btg, this.this_bth, this.this_bti
        };

        for (JButton b : boutons) {
            b.setEnabled(false);
        }
    }

    private void resetJeu() {
        JButton[] boutons = {
            this.this_bta, this.this_btb, this.this_btc,
            this.this_btd, this.this_bte, this.this_btf,
            this.this_btg, this.this_bth, this.this_bti
        };

        for (JButton b : boutons) {
            b.setText("");
            b.setEnabled(true);
        }

        this.this_historique.setText("");
        this.this_tourJ1 = true;
    }

    public static void main(String[] args) {
        new Morpion();
    }
}
