/*
 * Kelas_NIM_Nama
 * Contoh: IF-C_123220000_Putrara
 */

import view.CandidateView;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            CandidateView view = new CandidateView();
            view.setVisible(true);
        });
    }
}
