import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class MastermindUI extends JFrame {

    private static final int LARGEUR = 4;
    private static final int HAUTEUR = 12;
    private static final char[] COULEURS_DISPO = {'B', 'J', 'N', 'R', 'V', 'M'};

    private final char[] couleursCachees = new char[LARGEUR];
    private int tour = 0;
    private boolean partieTerminee = false;

    private final JLabel[][] grilleCouleurs = new JLabel[HAUTEUR][LARGEUR];
    private final JLabel[] grilleFeedback = new JLabel[HAUTEUR];
    private final JTextField champEssai = new JTextField(8);
    private final JButton boutonValider = new JButton("Valider");
    private final JLabel labelInfoTour = new JLabel();

    public MastermindUI() {
        super("Mastermind");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        genererCouleursCachees();
        construireInterface();
        pack();
        setLocationRelativeTo(null);
    }

    private void construireInterface() {
        getContentPane().setLayout(new BorderLayout(10, 10));

        // Bandeau supérieur avec instructions
        JPanel panelHaut = new JPanel(new GridLayout(0, 1));
        panelHaut.add(new JLabel("Bienvenue au Mastermind !", SwingConstants.CENTER));
        panelHaut.add(new JLabel("Couleurs possibles : B, J, N, R, V, M (4 lettres, ex : BVMJ)", SwingConstants.CENTER));
        labelInfoTour.setHorizontalAlignment(SwingConstants.CENTER);
        mettreAJourTexteTour();
        panelHaut.add(labelInfoTour);
        getContentPane().add(panelHaut, BorderLayout.NORTH);

        // Grille centrale : 12 lignes, 4 colonnes pour les couleurs + feedback
        JPanel panelCentre = new JPanel(new GridLayout(HAUTEUR, LARGEUR + 1, 5, 5));
        for (int i = 0; i < HAUTEUR; i++) {
            for (int j = 0; j < LARGEUR; j++) {
                JLabel cellule = new JLabel(".", SwingConstants.CENTER);
                cellule.setPreferredSize(new Dimension(35, 35));
                cellule.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                grilleCouleurs[i][j] = cellule;
                panelCentre.add(cellule);
            }
            JLabel feedback = new JLabel("", SwingConstants.LEFT);
            grilleFeedback[i] = feedback;
            panelCentre.add(feedback);
        }
        getContentPane().add(panelCentre, BorderLayout.CENTER);

        // Zone de saisie en bas
        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBas.add(new JLabel("Votre essai :"));
        panelBas.add(champEssai);
        panelBas.add(boutonValider);
        getContentPane().add(panelBas, BorderLayout.SOUTH);

        // Action sur le bouton et la touche Entrée
        boutonValider.addActionListener(e -> traiterEssai());
        champEssai.addActionListener(e -> traiterEssai());
    }

    private void mettreAJourTexteTour() {
        labelInfoTour.setText("Essai " + (tour + 1) + " sur " + HAUTEUR);
    }

    private void genererCouleursCachees() {
        Random random = new Random();
        for (int i = 0; i < LARGEUR; i++) {
            couleursCachees[i] = COULEURS_DISPO[random.nextInt(COULEURS_DISPO.length)];
        }
    }

    private void traiterEssai() {
        if (partieTerminee) {
            return;
        }

        String essai = champEssai.getText().trim().toUpperCase();

        if (!essaiValide(essai)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Mauvais format ! Tape 4 lettres parmi B, J, N, R, V, M (ex : BVMJ).",
                    "Essai invalide",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        char[] couleursEcrites = new char[LARGEUR];
        for (int i = 0; i < LARGEUR; i++) {
            couleursEcrites[i] = essai.charAt(i);
        }

        // Affichage de l'essai sur la ligne courante
        for (int j = 0; j < LARGEUR; j++) {
            grilleCouleurs[tour][j].setText(String.valueOf(couleursEcrites[j]));
        }

        // Calcul des bons bien placés et des bons mal placés
        boolean[] dejaUtilise = new boolean[LARGEUR];
        int nbDeBons = 0;
        int nbDebonsMalPlaces = 0;

        // Bons bien placés
        for (int i = 0; i < LARGEUR; i++) {
            if (couleursEcrites[i] == couleursCachees[i]) {
                nbDeBons++;
                dejaUtilise[i] = true;
            }
        }

        // Bons mal placés
        for (int i = 0; i < LARGEUR; i++) {
            if (couleursEcrites[i] == couleursCachees[i]) continue;
            for (int j = 0; j < LARGEUR; j++) {
                if (!dejaUtilise[j] && couleursEcrites[i] == couleursCachees[j]) {
                    nbDebonsMalPlaces++;
                    dejaUtilise[j] = true;
                    break;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nbDeBons; i++) sb.append("🔴");
        for (int i = 0; i < nbDebonsMalPlaces; i++) sb.append("⚪");
        grilleFeedback[tour].setText(sb.toString());

        champEssai.setText("");

        // Victoire
        if (nbDeBons == LARGEUR) {
            partieTerminee = true;
            champEssai.setEnabled(false);
            boutonValider.setEnabled(false);
            JOptionPane.showMessageDialog(
                    this,
                    "Vous avez trouvé !! Bravooo 🎉\nCombinaison : " + new String(couleursCachees),
                    "Gagné",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        tour++;

        // Défaite
        if (tour >= HAUTEUR) {
            partieTerminee = true;
            champEssai.setEnabled(false);
            boutonValider.setEnabled(false);
            JOptionPane.showMessageDialog(
                    this,
                    "Vous avez perdu 😢\nLa réponse était : " + new String(couleursCachees),
                    "Perdu",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            mettreAJourTexteTour();
        }
    }

    private boolean essaiValide(String essai) {
        if (essai.length() != LARGEUR) return false;
        for (int i = 0; i < essai.length(); i++) {
            char c = essai.charAt(i);
            if (c != 'B' && c != 'J' && c != 'N' && c != 'R' && c != 'V' && c != 'M') {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MastermindUI().setVisible(true);
        });
    }
}
