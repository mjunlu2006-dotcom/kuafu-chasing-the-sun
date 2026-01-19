/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication5;

import processing.core.PApplet;
import java.util.ArrayList;

/**
 * Main sketch of the game.
 * Controls game states, objects, input, and drawing.
 */
public class MySketch extends PApplet {
// Different game states
    private enum State { TITLE, PLAYING, WIN_SUN, WIN_HELP, LOSE }
    private State state = State.TITLE;
// Main game objects
    private KuaFu player;
    private SunGoal sun;
    private ChoiceZone choiceZone;
// Lists of obstacles and water pickups
    private ArrayList<GameObject> obstacles = new ArrayList<>();
    private ArrayList<GameObject> waters = new ArrayList<>();
 // Keyboard input flags
    private boolean up, down, left, right;
// Score and time tracking
    private int score = 0;
    private int bestScore = 0;
    private long startTimeMs = 0;
// File name for saving best score
    private static final String SAVE_FILE = "best_score.txt";
    // Background images
    private processing.core.PImage bgImg;
    private processing.core.PImage startImg;

    // 2D array example (used for rubric requirement)
    // 0 = empty, 1 = rock
    private int[][] map = {
        {0,0,0,0,0,0,0,0,0,0},
        {0,1,1,0,0,0,1,1,0,0},
        {0,0,0,0,1,0,0,0,0,0},
        {0,1,0,0,0,0,0,1,0,0},
        {0,0,0,1,0,0,0,0,0,0}
    };

     // Tracks whether the player is inside the choice zone
    private boolean inChoiceNow = false;
// Entry point for running the Processing sketch
    public static void main(String[] args) {
        PApplet.main("javaapplication5.MySketch");
    }

    @Override
    public void settings() {
        size(900, 500);
    }

    @Override
    public void setup() {
    textFont(createFont("Arial", 18));

    // Load background images
    bgImg = loadImage("images/background.png"); 
    startImg = loadImage("images/startpage.png"); 
// Load best score from file
    bestScore = ScoreIO.loadBestScore(this, SAVE_FILE);
    // Initialize game objects
    resetGame();
}
// Reset all game data and recreate objects
    private void resetGame() {
        score = 0;
        startTimeMs = millis();
        inChoiceNow = false;
// Create player and goal
        player = new KuaFu(this, 60, height / 2f - 20, 40, 40);
        sun = new SunGoal(this, width - 90, height / 2f - 50, 70, 70);

// Create choice zone
        choiceZone = new ChoiceZone(this, 420, 180, 140, 140);

        obstacles.clear();
        waters.clear();

// Create obstacles with custom hitboxes
  obstacles.add(new Obstacle(this, 260, 120, 140, 220,
                           25, 50, 80, 90));

obstacles.add(new Obstacle(this, 460, 50, 140, 220,
                           25, 40, 85, 105));

obstacles.add(new Obstacle(this, 620, 240, 180, 160,
                           35, 20, 100, 80));
// Spawn water pickups (avoid spawning inside obstacles)
        for (int i = 0; i < 8; i++) {
        float wx;
        float wy;
        int attempts = 0;
        do{
            wx= random(120,width-120);
            wy= random(60,height-60);    
            attempts++;
        }while(overlapsAnyObstacle(wx,wy,26,26)&&attempts<50);
        waters.add(new WaterPickup(this, wx, wy, 26, 26, 15));
}
    }

    @Override
    public void draw() {
        background(245);
// Switch between game states
        switch (state) {
            case TITLE -> drawTitle();
            case PLAYING -> drawPlaying();
            case WIN_SUN -> drawWinSun();
            case WIN_HELP -> drawWinHelp();
            case LOSE -> drawLose();
        }
    }
// Draw the title screen
    private void drawTitle() {
        if (startImg != null) {
         image(startImg, 0, 0, width, height);
        } else {
            background(220);
        }

        fill(20);
        textSize(28);
        text("Kua Fu Chasing the Sun", 260, 140);

        textSize(16);
        text("Goal: Reach the Sun before stamina runs out.", 260, 200);
        text("Mechanic: Closer to Sun => faster stamina drain (Heat).", 210, 230);
        text("Story Choice: Step into the village and press E (Help) or C (Continue).", 140, 260);
        text("Controls: WASD / Arrow Keys", 320, 290);

        text("Press ENTER to start.", 340, 340);
        text("Best Score: " + bestScore, 380, 390);
    }
// Main gameplay loop
        private void drawPlaying() {
// Draw game background
    if (bgImg != null) {
        image(bgImg, 0, 0, width, height);
    } else {
        background(245);
    }

// Draw HUD
    drawHUD();

// Convert input flags into movement direction
    float dx = 0, dy = 0;
    if (left)  dx -= 1;
    if (right) dx += 1;
    if (up)    dy -= 1;
    if (down)  dy += 1;

    
    int extraDrain = calcHeatDrain();

    // Move player and update animation state
    player.setMoving(dx != 0 || dy != 0);
    player.move(dx, dy, 0);

    // Keep player inside screen
    player.clampToScreen(0, 0, width, height);

    // Obstacle collision using hitboxes
    for (GameObject o : obstacles) {
        boolean hit = false;

        if (o instanceof Obstacle ob) {
            hit = isCollidingWithHitbox(player, ob);  // ✅ hitbox collision
        } else {
            hit = player.isCollidingRect(o);
        }

        if (hit) {
            player.undoMove();
            player.hitPenalty();
        }
    }

    // Water pickup collision (full heal)
    for (int i = waters.size() - 1; i >= 0; i--) {
        GameObject w = waters.get(i);
        if (player.isCollidingRect(w)) {
            player.fullHeal();  // ✅ back to 100
            score += 10;
            waters.remove(i);
        }
    }

    // Check if player is inside choice zone
    inChoiceNow = player.isCollidingRect(choiceZone);

    // Win condition
    if (player.isCollidingRect(sun)) {
        score += player.getStamina();
        bestScore = max(bestScore, score);
        ScoreIO.saveBestScore(this, SAVE_FILE, bestScore);
        state = State.WIN_SUN;
        return;
    }
// Lose condition
    if (player.getStamina() <= 0) {
        bestScore = max(bestScore, score);
        ScoreIO.saveBestScore(this, SAVE_FILE, bestScore);
        state = State.LOSE;
        return;
    }

// Draw all game objects
    sun.draw();

    for (GameObject o : obstacles) o.draw();
    for (GameObject w : waters) w.draw();

    choiceZone.draw();
    player.draw();

// Draw choice prompt if player is in zone
    if (inChoiceNow) {
        drawChoicePrompt();
    }
}
// Check if a rectangle overlaps any obstacle hitbox
private boolean overlapsAnyObstacle(float x, float y, float w, float h) {
    for (GameObject o : obstacles) {
        if (o instanceof Obstacle ob) {
            float ox1 = ob.hitLeft();
            float oy1 = ob.hitTop();
            float ox2 = ob.hitRight();
            float oy2 = ob.hitBottom();

            float wx1 = x;
            float wy1 = y;
            float wx2 = x + w;
            float wy2 = y + h;

            boolean overlapX = wx2 > ox1 && wx1 < ox2;
            boolean overlapY = wy2 > oy1 && wy1 < oy2;

            if (overlapX && overlapY) {
                return true; 
            }
        }
    }
    return false; 
}
// Player vs obstacle hitbox collision
private boolean isCollidingWithHitbox(GameObject p, Obstacle ob) {
    float px1 = p.getX();
    float py1 = p.getY();
    float px2 = p.getX() + p.getW();
    float py2 = p.getY() + p.getH();

    float ox1 = ob.hitLeft();
    float oy1 = ob.hitTop();
    float ox2 = ob.hitRight();
    float oy2 = ob.hitBottom();

    boolean overlapX = px2 > ox1 && px1 < ox2;
    boolean overlapY = py2 > oy1 && py1 < oy2;
    return overlapX && overlapY;
}
// Draw text prompt for story choice
    private void drawChoicePrompt() {
        fill(0);
        textSize(14);
        text("You found a village / oasis!", 300, 470);
        text("Press E = HELP villagers (alternate ending)   |   Press C = CONTINUE chasing the Sun", 110, 490);
    }


    private int calcHeatDrain() {
        float sx = sun.getX() + sun.getW() / 2f;
        float sy = sun.getY() + sun.getH() / 2f;
        float px = player.getX() + player.getW() / 2f;
        float py = player.getY() + player.getH() / 2f;
        float d = dist(px, py, sx, sy);

        if (d < 160) return 3;
        if (d < 260) return 2;
        if (d < 360) return 1;
        return 0;
    }
 // Draw winning screen (sun ending)
    private void drawWinSun() {
        background(230, 255, 230);
        fill(20);
        textSize(28);
        text("SUN ENDING: You reached the Sun!", 240, 160);

        textSize(18);
        text("Score: " + score, 400, 230);
        text("Best Score: " + bestScore, 380, 260);
        text("Message: Persistence has a cost.", 310, 320);
        text("Press R to restart.", 350, 390);
    }
// Draw winning screen (help ending)
    private void drawWinHelp() {
        background(220, 240, 255);
        fill(20);
        textSize(28);
        text("HELP ENDING: You saved the villagers!", 200, 160);

        textSize(18);
        text("Score: " + score, 400, 230);
        text("Best Score: " + bestScore, 380, 260);
        text("Message: Choosing people over victory.", 280, 320);
        text("Press R to restart.", 350, 390);
    }
// Draw losing screen
    private void drawLose() {
        background(255, 230, 230);
        fill(20);
        textSize(28);
        text("Stamina ran out...", 330, 180);

        textSize(18);
        text("Score: " + score, 400, 240);
        text("Best Score: " + bestScore, 380, 270);
        text("Message: Nature is powerful. Respect limits.", 260, 320);
        text("Press R to restart.", 350, 390);
    }
// Draw HUD (score, time, stamina, and 2D array)
    private void drawHUD() {
        fill(20);
        textSize(16);

        int timeSec = (int)((millis() - startTimeMs) / 1000f);
        text("Time: " + timeSec + "s", 20, 25);
        text("Score: " + score, 20, 50);
        text("Stamina: " + player.getStamina(), 20, 75);

        // Stamina bar
        noStroke();
        float barW = 200;
        float ratio = constrain(player.getStamina() / 100f, 0, 1);
        fill(180);
        rect(120, 62, barW, 16);
        fill(60, 160, 80);
        rect(120, 62, barW * ratio, 16);
        stroke(0);
        noFill();
        rect(120, 62, barW, 16);
        fill(0);
        text("Heat: +" + calcHeatDrain(), 340, 75);

        // Display 2D array using nested loops
        textSize(12);
        fill(20);
        text("2D Map Preview:", 20, 110);
        for (int r = 0; r < map.length; r++) {
            for (int c = 0; c < map[r].length; c++) {
                text(map[r][c], 20 + c * 14, 130 + r * 14);
            }
        }
    }
    @Override
    public void keyPressed() {
        if (state == State.TITLE && keyCode == ENTER) {
            state = State.PLAYING;
            return;
        }
        if ((state == State.WIN_SUN || state == State.WIN_HELP || state == State.LOSE)
                && (key == 'r' || key == 'R')) {
            resetGame();
            state = State.PLAYING;
            return;
        }

        // Story choice input
        if (state == State.PLAYING && inChoiceNow) {
            if (key == 'e' || key == 'E') {
                score += 80 + player.getStamina();
                bestScore = max(bestScore, score);
                ScoreIO.saveBestScore(this, SAVE_FILE, bestScore);
                state = State.WIN_HELP;
                return;
            }
            if (key == 'c' || key == 'C') {
                score += 15; 
            }
        }
// Movement input
        if (keyCode == UP || key == 'w' || key == 'W') up = true;
        if (keyCode == DOWN || key == 's' || key == 'S') down = true;
        if (keyCode == LEFT || key == 'a' || key == 'A') left = true;
        if (keyCode == RIGHT || key == 'd' || key == 'D') right = true;
    }

    @Override
    public void keyReleased() {
        if (keyCode == UP || key == 'w' || key == 'W') up = false;
        if (keyCode == DOWN || key == 's' || key == 'S') down = false;
        if (keyCode == LEFT || key == 'a' || key == 'A') left = false;
        if (keyCode == RIGHT || key == 'd' || key == 'D') right = false;
    }
}