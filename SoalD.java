/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author msi
 */
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class SoalD {
    public static void main(String[] args) {
        try (
            FileInputStream in = new FileInputStream("coba.png");  // pastikan nama file benar
            FileOutputStream out = new FileOutputStream("salinan.png");
        ) {
            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }

            System.out.println(" File berhasil disalin!");
        } catch (IOException e) {
            System.out.println(" Kesalahan: " + e.getMessage());
        }
    }
}
