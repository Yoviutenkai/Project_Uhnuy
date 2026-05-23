/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project_uhnuy;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import javax.swing.ImageIcon;

/**
 *
 * @author user
 */
public class content_bg extends javax.swing.JPanel {

   private Image imgLogo;
    private Image imgGudang;

    public content_bg() {
        initComponents();
        
        this.setOpaque(false); 
        if(jPanel1 != null) jPanel1.setOpaque(false);

        try {
            // Load dua gambar kamu
            imgLogo = new ImageIcon(getClass().getResource("/img/besi.png")).getImage(); // Ganti nama file logo kamu
            imgGudang = new ImageIcon(getClass().getResource("/img/toko.png")).getImage();
        } catch (Exception e) {
            System.out.println("Error load gambar: " + e.getMessage());
        }
    }

    @Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;
    g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

    int pWidth = getWidth();
    int pHeight = getHeight();

    // 1. LOGO (Sedikit lebih besar biar kebaca)
    if (imgLogo != null) {
        int logoW = (int) (pWidth * 0.4); // Naik ke 30% lebar layar
        int logoH = (imgLogo.getHeight(this) * logoW) / imgLogo.getWidth(this);
        int logoX = (pWidth - logoW) / 2;
        int logoY = (int) (pHeight * 0.1); 
        
        g2.drawImage(imgLogo, logoX, logoY, logoW, logoH, this);
    }

    // 2. GUDANG (Dibuat hampir full lebar layar)
    if (imgGudang != null) {
        // Kita set ke 90% lebar layar biar kelihatan megah
        int gudangW = (int) (pWidth * 0.9); 
        int gudangH = (imgGudang.getHeight(this) * gudangW) / imgGudang.getWidth(this);
        int gudangX = (pWidth - gudangW) / 2;
        
        // Tetap nempel di bawah tapi kasih margin dikit (5 pixel) biar gak kepotong garis monitor
        int gudangY = pHeight - gudangH - 5; 
        
        g2.drawImage(imgGudang, gudangX, gudangY, gudangW, gudangH, this);
    }
}
    
    
    
    @SuppressWarnings("unchecked")
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.GridBagLayout());
        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
