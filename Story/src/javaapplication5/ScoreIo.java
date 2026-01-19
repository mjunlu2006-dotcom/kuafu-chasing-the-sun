/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

import processing.core.PApplet;
import java.io.*;

/**
 * ScoreIO class
 * Handles saving and loading the best score using a text file.
 */
public class ScoreIO {
// Load best score from a file
    public static int loadBestScore(PApplet app, String fileName) {
        // Get file path inside the sketch folder
        File f = new File(app.sketchPath(fileName));
        // If file does not exist, return 0
        if (!f.exists()) return 0;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            // Read the first line and convert it to an integer
            String line = br.readLine();
            return Integer.parseInt(line.trim());
        } catch (Exception e) {
            // If any error happens, return 0
            return 0;
        }
    }
// Save best score to a file
    public static void saveBestScore(PApplet app, String fileName, int bestScore) {
        // Get file path inside the sketch folder
        File f = new File(app.sketchPath(fileName));
        try (PrintWriter pw = new PrintWriter(new FileWriter(f, false))) {
           // Write best score to file
            pw.println(bestScore);
        } catch (Exception e) {
            // Ignore errors
        }
    }
}