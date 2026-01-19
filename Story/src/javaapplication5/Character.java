/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

import processing.core.PApplet;

/**
 * Character class
 * Handles movement, stamina, and collision logic.
 */
public abstract class Character extends GameObject {
// Movement speed of the character
    protected float speed;
    // Stamina value (max 100)
    protected int stamina = 100;
// Last position (used to undo movement on collision)
    private float lastX, lastY;

    public Character(PApplet app, float x, float y, float w, float h, float speed) {
        super(app, x, y, w, h);
        this.speed = speed;
    }

    /**
     * Move character and reduce stamina
     */
    public void move(float dirX, float dirY, int extraDrain) {
        // Save position before moving
        lastX = x;
        lastY = y;

       // Normalize direction (prevents faster diagonal movement)
        float len = (float)Math.sqrt(dirX * dirX + dirY * dirY);
        if (len > 0) {
            dirX /= len;
            dirY /= len;
        }
// Update position
        x += dirX * speed;
        y += dirY * speed;

// Drain stamina only when moving (logical OR)
        if (dirX != 0 || dirY != 0) { 
            int drain = 1 + Math.max(0, extraDrain);
            stamina = Math.max(0, stamina - drain);
        }
    }
// Undo movement if collision happens
    public void undoMove() {
        x = lastX;
        y = lastY;
    }
// Keep character inside the screen
    public void clampToScreen(float minX, float minY, float maxX, float maxY) {
        x = app.constrain(x, minX, maxX - w);
        y = app.constrain(y, minY, maxY - h);
    }
// Rectangle collision detection
    public boolean isCollidingRect(GameObject other) {
        boolean overlapX = this.right() > other.left() && this.left() < other.right();
        boolean overlapY = this.bottom() > other.top() && this.top() < other.bottom();
        return overlapX && overlapY;
    }
// Get current stamina
    public int getStamina() {
        return stamina;
    }
// Increase stamina (up to 100)
    public void addStamina(int amount) {
        stamina = Math.min(100, stamina + amount);
    }
// Restore stamina to full
    public void fullHeal() {
        stamina = 100;
    }
// Small stamina penalty when hitting obstacles
    public void hitPenalty() {
        stamina = Math.max(0, stamina - 2);
    }
}