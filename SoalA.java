/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author msi
 */
import java.util.Scanner; // Mengimpor kelas Scanner untuk membaca input

public class SoalA {
    public static void main(String[] args) {
        
        Scanner keyboard = new Scanner(System.in);

        
        System.out.print("Masukkan bilangan pertama: ");
        int bilangan1 = keyboard.nextInt();

        
        System.out.print("Masukkan bilangan kedua: ");
        int bilangan2 = keyboard.nextInt();

        // Menghitung hasil penjumlahan
        int hasil = bilangan1 + bilangan2;

        // Menampilkan hasil penjumlahan ke layar
        System.out.println("Jumlahnya adalah: " + hasil);

        
        keyboard.close();
    }
}   