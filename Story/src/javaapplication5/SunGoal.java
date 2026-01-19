/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

import processing.core.PApplet;
import processing.core.PImage;

/**
 * SunGoal class
 * Represents the goal that the player needs to reach.
 */
public class SunGoal extends GameObject {
// Image used to draw the sun
    private PImage img;

    public SunGoal(PApplet app, float x, float y, float w, float h) {
        super(app, x, y, w, h);
        // Load sun image
        img = app.loadImage("images/sun.png");
    }

    @Override
    public void draw() {
        // Draw sun image (fallback shape if image is missing)
        if (img != null) app.image(img, x, y, w, h);
        else {
            app.fill(255, 170, 0);
            app.ellipse(x + w / 2, y + h / 2, w, h);
        }
    }
}