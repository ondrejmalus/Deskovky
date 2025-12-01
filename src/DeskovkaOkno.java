import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeskovkaOkno extends JFrame {

    private JPanel panel;
    private JTextField textField1;
    private JCheckBox checkBox1;
    private JRadioButton rb1;
    private JRadioButton rb2;
    private JRadioButton rb3;
    private JButton btnDalsi;
    private JButton btnPred;
    private JButton btnPridat;
    private JButton btnUloz;
    private JButton btnOdstran;

    private List<Deskovka> seznamHer = new ArrayList<>();
    private int index = 0;
    private int selectedRating = 1;

    public DeskovkaOkno() {
        setContentPane(panel);
        setVisible(true);
        setTitle("Procházení deskovkama");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Group pro radio buttony
        ButtonGroup group = new ButtonGroup();
        group.add(rb1);
        group.add(rb2);
        group.add(rb3);

        rb1.addActionListener(e -> selectedRating = 1);
        rb2.addActionListener(e -> selectedRating = 2);
        rb3.addActionListener(e -> selectedRating = 3);

        // Načtení ze souboru
        nactiZeSouboru();

        if (!seznamHer.isEmpty()) {
            zobrazHru(seznamHer.get(index));
        } else {
            JOptionPane.showMessageDialog(this, "Soubor je prázdný nebo neexistuje");
        }

        btnPred.addActionListener(e -> {
            if (index > 0) {
                index--;
                zobrazHru(seznamHer.get(index));
            }
            kontrolaTlacitek();
        });

        btnDalsi.addActionListener(e -> {
            if (index < seznamHer.size() - 1) {
                index++;
                zobrazHru(seznamHer.get(index));
            }
            kontrolaTlacitek();
        });

        btnUloz.addActionListener(e -> ulozZmenu());

        btnPridat.addActionListener(e -> {
            Deskovka nova = new Deskovka("", false, 1);
            seznamHer.add(nova);
            index = seznamHer.size() - 1;
            zobrazHru(nova);
            zapisDoSouboru();
        });

        btnOdstran.addActionListener(e -> {
            if (!seznamHer.isEmpty()) {
                seznamHer.remove(index);
                if (index >= seznamHer.size()) {
                    index = seznamHer.size() - 1;
                }
                if (!seznamHer.isEmpty()) {
                    zobrazHru(seznamHer.get(index));
                } else {
                    vymazFormular();
                }
                zapisDoSouboru();
            }
        });

        kontrolaTlacitek();
    }

    // NAČTENÍ ZE SOUBORU
    private void nactiZeSouboru() {
        try (Scanner sc = new Scanner(new BufferedReader(new FileReader("deskovky.txt")))) {
            while (sc.hasNextLine()) {
                String radek = sc.nextLine();
                String[] casti = radek.split(";");
                String nazev = casti[0];
                boolean koupena = casti[1].equalsIgnoreCase("ano");
                int hodnoceni = Integer.parseInt(casti[2]);

                seznamHer.add(new Deskovka(nazev, koupena, hodnoceni));
            }
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Soubor nebyl nalezen");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Špatně zadané číslo v souboru");
        }
    }

    // ZOBRAZENÍ HRY
    private void zobrazHru(Deskovka d) {
        textField1.setText(d.getNazev());
        checkBox1.setSelected(d.isKoupena());
        selectedRating = d.getHodnoceni();

        switch (selectedRating) {
            case 1 -> rb1.setSelected(true);
            case 2 -> rb2.setSelected(true);
            case 3 -> rb3.setSelected(true);
        }
    }

    private void vymazFormular() {
        textField1.setText("");
        checkBox1.setSelected(false);
        rb1.setSelected(true);
    }

    // ULOŽENÍ ZMĚNY
    private void ulozZmenu() {
        if (seznamHer.isEmpty()) return;

        Deskovka d = seznamHer.get(index);

        d.setNazev(textField1.getText());
        d.setKoupena(checkBox1.isSelected());
        d.setHodnoceni(selectedRating);

        zapisDoSouboru();
        JOptionPane.showMessageDialog(this, "Uloženo ✅");
    }

    // ZÁPIS DO SOUBORU
    private void zapisDoSouboru() {
        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter("deskovky.txt")))) {
            for (Deskovka d : seznamHer) {
                writer.println(d.getNazev() + ";" + (d.isKoupena() ? "ano" : "ne") + ";" + d.getHodnoceni());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Chyba při ukládání do souboru");
        }
    }

    private void kontrolaTlacitek() {
        btnPred.setEnabled(index > 0);
        btnDalsi.setEnabled(index < seznamHer.size() - 1);
    }

    public static void main(String[] args) {
        new DeskovkaOkno();
    }
}
