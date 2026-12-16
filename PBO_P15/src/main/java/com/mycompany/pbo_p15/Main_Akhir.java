package com.mycompany.pbo_p15;

import javax.swing.SwingUtilities;
import com.mycompany.pbo_p15.FormLaundry_Akhir;

public class Main_Akhir {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            public void run() { // @Override

                new FormLaundry_Akhir().setVisible(true);

            }

        });
    }
}