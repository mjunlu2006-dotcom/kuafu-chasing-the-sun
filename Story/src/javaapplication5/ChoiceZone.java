/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;
import processing.core.PImage;
import processing.core.PApplet;

/**
 * ChoiceZone class
 * A special area where the player can make a story decision.
 */
public class ChoiceZone extends GameObject {
    // Image used to represent the village / oasis
private PImage img;
    public ChoiceZone(PApplet app, float x, float y, float w, float h) {
    super(app, x, y, w, h);
    // Load village image
    img = app.loadImage("images/village.png");
}

    @Override
public void draw() {

    // Draw village image (fallback if image is missing)
    if (img != null) {
        app.image(img, x, y, w, h);
    } else {
        app.fill(80, 200, 120);
        app.rect(x, y, w, h, 10);
    }

    // Display label above the zone
    app.fill(0);
    app.textSize(14);
    app.text("Village / Oasis", x + 8, y - 6);
}
}