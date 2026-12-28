package com.example.processing8;

import processing.core.PApplet;
import processing.core.PImage;
public class Sketch extends PApplet {
    PImage im;
    int y;
    public class Farbe {

        int r, g, b; //rgb Farbe
        int tropfen; //wie oft Farbe angetippt wird

        public Farbe(int r, int g, int b){
            this.r = r;
            this.g = g;
            this.b = b;
            this.tropfen = 0;
        }

    }
    Farbe rot = new Farbe(225, 70, 90);
    Farbe gelb = new Farbe(250, 215, 60);
    Farbe blau = new Farbe(50, 120, 205);
    Farbe weiss = new Farbe(255, 255, 255);

    boolean gemischt = false;

    Farbe ziel;

    public void settings() {
        fullScreen();
    }

    public void setup() {

        noStroke();

        ziel = mische(0, 2, 1 ,0);

        y =20;
       // im= loadImage("hexe.png");
    }

    public void draw() {
        background(255,244,212);

        //Farbpalette
        fill(175,125,85);
        ellipse(width/2, 2*height/3, 9*width/10, height/2);

        //Brett
        fill(175, 125, 85);
        rect(width/4, height/10, width/2, height/5, 40);


        //Zielfarbe
        fill(ziel.r, ziel.g, ziel.b);
        ellipse(width/2, height/5, width/4, width/4);

        //roter Topf
        fill(rot.r,rot.g,rot.b);
        ellipse(3*width/10, 11*height/20, width/6, width/6);

        //gelber Topf
        fill(gelb.r,gelb.g,gelb.b);
        ellipse(7*width/10, 11*height/20, width/6, width/6);

        //blauer Topf
        fill(blau.r,blau.g,blau.b);
        ellipse(3*width/10, 4*height/5, width/6, width/6);

        //weißer Topf
        fill(weiss.r,weiss.g,weiss.b);
        ellipse(7*width/10, 4*height/5, width/6, width/6);

        // Button Mischen
        fill(168,230,207);
        rect(11*width/20, height - 150, 4*width/10, 110, 55);
        fill(60);
        textSize(45);
        textAlign(CENTER, CENTER);
        text("Mischen", 3*width/4, height -95);

        float summe = rot.tropfen + gelb.tropfen + blau.tropfen + weiss.tropfen;

        if (summe > 0 && gemischt) {

        Farbe mischung = mische(rot.tropfen, gelb.tropfen, blau.tropfen, weiss.tropfen);
        fill(mischung.r, mischung.g, mischung.b);

            ellipse(width/2, 2*height/3, width/4, width/4);
        } else {
            // tropfen rot
            fill(rot.r, rot.g, rot.b);
            ellipse(width/2 - width/20, 2*height/3 - width/20, rot.tropfen*width/25, rot.tropfen*width/25);

            // tropfen gelb
            fill(gelb.r, gelb.g, gelb.b);
            ellipse(width/2 + width/20, 2*height/3 - width/20, gelb.tropfen*width/25, gelb.tropfen*width/25);

            // tropfen blau
            fill(blau.r, blau.g, blau.b);
            ellipse(width/2 - width/20, 2*height/3 + width/20, blau.tropfen*width/25, blau.tropfen*width/25);

            // tropfen weiss
            fill(weiss.r, weiss.g, weiss.b);
            ellipse(width/2 + width/20, 2*height/3 + width/20, weiss.tropfen*width/25, weiss.tropfen*width/25);

        }
    }

    public void mousePressed(){

        gemischt = false;

        // rot
        if (dist(mouseX, mouseY, 3*width/10, 11*height/20) < width/12){
            rot.tropfen = rot.tropfen + 1;
        }
        // gelb
        if (dist(mouseX, mouseY, 7*width/10, 11*height/20) < width/12){
            gelb.tropfen = gelb.tropfen + 1;
        }
        // blau
        if (dist(mouseX, mouseY, 3*width/10, 4*height/5) < width/12){
            blau.tropfen = blau.tropfen + 1;
        }
        // weiss
        if (dist(mouseX, mouseY, 7*width/10, 4*height/5) < width/12){
            weiss.tropfen = weiss.tropfen + 1;
        }

        if (mouseX > 11*width/20 && mouseX < 19*width/20&& mouseY > height - 150 && mouseY < height - 40){
            gemischt = true;
        }
    }
    public Farbe mische(int nRot, int nGelb, int nBlau, int nWeiss){
        float summe = nRot +nGelb + nBlau + nWeiss;

        float r = pow(rot.r, nRot/summe) * pow(gelb.r, nGelb/summe)
                * pow(blau.r, nBlau/summe) * pow(weiss.r, nWeiss/summe); //Farben nach Anteil multiplizieren, wie echte Farbe: Blau + Gelb = Grün
        float g = pow(rot.g, nRot/summe) * pow(gelb.g, nGelb/summe)
                * pow(blau.g, nBlau/summe) * pow(weiss.g, nWeiss/summe);
        float b = pow(rot.b, nRot/summe) * pow(gelb.b, nGelb/summe)
                * pow(blau.b, nBlau/summe) * pow(weiss.b, nWeiss/summe);

        return new Farbe(round(r), round(g), round(b));
    }
}
