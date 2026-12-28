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

    public void settings() {
        fullScreen();
    }

    public void setup() {

        noStroke();
        y =20;
       // im= loadImage("hexe.png");
    }

    public void draw() {
        background(255,244,212);

        //Farbpalette
        fill(175,125,85);
        ellipse(width/2, 2*height/3, 9*width/10, height/2);

        //Zielfarbe
        fill(112, 161, 111);
        rect(width/3, height/8, width/3, height/5);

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


        float summe = rot.tropfen + gelb.tropfen + blau.tropfen + weiss.tropfen;

        if (summe > 0) {
            float r = pow(rot.r, rot.tropfen/summe) * pow(gelb.r, gelb.tropfen/summe)
                    * pow(blau.r, blau.tropfen/summe) * pow(weiss.r, weiss.tropfen/summe); //Farben nach Anteil multiplizieren, wie echte Farbe: Blau + Gelb = Grün
            float g = pow(rot.g, rot.tropfen/summe) * pow(gelb.g, gelb.tropfen/summe)
                    * pow(blau.g, blau.tropfen/summe) * pow(weiss.g, weiss.tropfen/summe);
            float b = pow(rot.b, rot.tropfen/summe) * pow(gelb.b, gelb.tropfen/summe)
                    * pow(blau.b, blau.tropfen/summe) * pow(weiss.b, weiss.tropfen/summe);
            fill(r, g, b);
            ellipse(width/2, 2*height/3, width/4, width/4);
        }
    }

    public void mousePressed(){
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
    }
}
