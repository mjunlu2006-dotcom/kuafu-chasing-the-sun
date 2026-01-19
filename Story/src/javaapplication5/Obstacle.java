/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

import processing.core.PApplet;
import processing.core.PImage;

/**
 * Obstacle class
 * Represents a mountain obstacle with a custom hitbox.
 */
public class Obstacle extends GameObject {
// Image used to draw the obstacle
    private PImage img;

// Hitbox position and size (relative to the image)
    private float hx, hy, hw, hh;
// Constructor with default hitbox (same as image size)
    public Obstacle(PApplet app, float x, float y, float w, float h) {
        this(app, x, y, w, h, 0, 0, w, h);
    }

 // Constructor with custom hitbox
    public Obstacle(PApplet app, float x, float y, float w, float h,
                    float hx, float hy, float hw, float hh) {
        super(app, x, y, w, h);
        this.hx = hx;
        this.hy = hy;
        this.hw = hw;
        this.hh = hh;
 // Load mountain image
        img = app.loadImage("images/mountain.png");
    }

// Hitbox boundaries in world coordinates
    public float hitLeft()   { return x + hx; }
    public float hitRight()  { return x + hx + hw; }
    public float hitTop()    { return y + hy; }
    public float hitBottom() { return y + hy + hh; }

    @Override
public void draw() {
    // Draw obstacle image (fallback rectangle if missing)
    if (img != null) app.image(img, x, y, w, h);
    else {
        app.fill(90);
        app.rect(x, y, w, h);
    }
}
}

