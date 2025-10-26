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
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class SoalC {

    public static void main(String[] args) {
        
        String inputFile = "input.txt";
        String outputFile = "count.txt";

        Map<String, Integer> wordFrequencies = new HashMap<>();

        
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(inputFile))) {
            String line;
            
            while ((line = reader.readLine()) != null) {
               
                String cleanedLine = line.toLowerCase().replaceAll("[^a-z\\s]", "");

               
                String[] words = cleanedLine.split("\\s+");

               
                for (String word : words) {
                   
                    if (!word.isEmpty()) {
                        wordFrequencies.put(word, wordFrequencies.getOrDefault(word, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error saat membaca file '" + inputFile + "': " + e.getMessage());
            return; 
        }

       
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(outputFile))) {
            
            for (Map.Entry<String, Integer> entry : wordFrequencies.entrySet()) {
                
                writer.write(entry.getKey() + ":" + entry.getValue());
                
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saat menulis ke file '" + outputFile + "': " + e.getMessage());
            return; 
        }

        System.out.println("Proses selesai. Hasil telah disimpan di " + outputFile);
    }
}
