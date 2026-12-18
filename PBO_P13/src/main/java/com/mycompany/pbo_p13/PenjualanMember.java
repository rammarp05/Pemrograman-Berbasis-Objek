package com.mycompany.pbo_p13;

public class PenjualanMember implements Transaksi {

    @Override
    public void prosesTransaksi() {
        System.out.println(
            "=== PENJUALAN MEMBER ==="
        );

        // Proses penjualan dengan diskon
    }
}