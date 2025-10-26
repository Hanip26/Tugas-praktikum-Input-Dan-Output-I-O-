/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author msi
 */
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class SoalB {
    public static void main(String[] args) throws IOException {
        
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(isr);

        System.out.println("Masukkan satu baris teks (pisahkan kata dengan spasi):");

        String barisTeks = reader.readLine();

        if (barisTeks != null && !barisTeks.trim().isEmpty()) {
           
            String[] kata = barisTeks.trim().split("\\s+");

            int jumlahKata = kata.length;

           
            System.out.println("Jumlah kata: " + jumlahKata);
        } else {
            
            System.out.println("Jumlah kata: 0");
        }

       
        reader.close();
    }
}