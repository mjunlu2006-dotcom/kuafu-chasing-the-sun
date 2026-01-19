/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

import processing.core.PApplet;

/**
 * GameObject class
 * Base class for all objects that appear in the game.
 */
public abstract class GameObject {
// Reference to the Processing sketch
    protected PApplet app;
    // Position and size of the object
    protected float x, y, w, h;

    public GameObject(PApplet app, float x, float y, float w, float h) {
        this.app = app;
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    // Draw method (implemented by subclasses)
    public abstract void draw();
// Rectangle boundary helpers (used for collision detection)
    public float left()   { return x; }
    public float right()  { return x + w; }
    public float top()    { return y; }
    public float bottom() { return y + h; }
// Getters for position and size
    public float getX() { return x; }
    public float getY() { return y; }
    public float getW() { return w; }
    public float getH() { return h; }
}