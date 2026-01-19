/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

import processing.core.PApplet;
import processing.core.PImage;

/**
 * KuaFu class
 * Player character with animation and movement.
 */
public class KuaFu extends Character {
 // Static variable to count how many KuaFu objects are created
    private static int createdCount = 0; // static variable demo
// Animation frames
    private PImage[] standFrames;
    private PImage[] runFrames;
// Animation state
    private boolean moving = false;
    private int frameIndex = 0;
    private int tick = 0;

    // Overloaded constructor (default speed)
    public KuaFu(PApplet app, float x, float y, float w, float h) {
        this(app, x, y, w, h, 4.0f);
    }

    // Overloaded constructor (custom speed)
    public KuaFu(PApplet app, float x, float y, float w, float h, float speed) {
        super(app, x, y, w, h, speed);
        createdCount++;

        // Load standing animation frames
        standFrames = new PImage[] {
            app.loadImage("images/kuafu1.png"),
            app.loadImage("images/kuafu2.png"),
            app.loadImage("images/kuafu3.png"),
            app.loadImage("images/kuafu4.png")
        };
// Load running animation frames
        runFrames = new PImage[] {
            app.loadImage("images/run1.png"),
            app.loadImage("images/run2.png"),
            app.loadImage("images/run3.png"),
            app.loadImage("images/run4.png")
        };
    }
// Set whether the player is moving (controls animation)
    public void setMoving(boolean moving) {
        this.moving = moving;
    }
// Return how many KuaFu objects were created
    public static int getCreatedCount() {
        return createdCount;
    }

    @Override
    public void draw() { 
// Choose animation based on movement state
        PImage[] frames = moving ? runFrames : standFrames;
// Control animation speed
        tick++;
        if (tick >= 6) { // animation speed
            tick = 0;
            frameIndex = (frameIndex + 1) % frames.length;
        }
// Draw current frame (fallback rectangle if image missing)
        PImage img = frames[frameIndex];
        if (img != null) {
            app.image(img, x, y, w, h);
        } else {
            app.fill(60, 100, 200);
            app.rect(x, y, w, h);
        }
    }
}