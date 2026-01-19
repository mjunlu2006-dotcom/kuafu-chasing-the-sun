/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

import processing.core.PApplet;
import processing.core.PImage;

/**
 * WaterPickup class
 * Collecting this object restores the player's stamina.
 */
public class WaterPickup extends GameObject {
// Amount of stamina restored
    private int restoreAmount;
    // Image used to draw the water pickup
    private PImage img;

    public WaterPickup(PApplet app, float x, float y, float w, float h, int restoreAmount) {
        super(app, x, y, w, h);
        this.restoreAmount = restoreAmount;
        // Load water image
        img = app.loadImage("images/water.png");
    }
// Return how much stamina this pickup restores
    public int getRestoreAmount() {
        return restoreAmount;
    }

    @Override
    public void draw() {
        // Draw water image (fallback shape if image is missing)
        if (img != null) app.image(img, x, y, w, h);
        else {
            app.fill(60, 180, 220);
            app.ellipse(x + w / 2, y + h / 2, w, h);
        }
    }
}