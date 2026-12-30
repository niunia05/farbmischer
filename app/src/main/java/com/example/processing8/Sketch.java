package com.example.processing8;

import processing.core.PApplet;
import processing.core.PImage;
public class Sketch extends PApplet {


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
    boolean geschafft = false;

    Farbe ziel;

    int level = 1;
    int anzahl = 0;
    int maxTropfen = 10;

    int[] verlauf = new int[maxTropfen];
    int gemerkt = 0;

    public void settings() {
        fullScreen();
    }

    public void setup() {

        noStroke();

        neueZielfarbe();

    }

    public void draw() {
        background(255,244,212);

        //Farbpalette
        fill(205, 155, 112);
        ellipse(width/2, 63*height/100, 84*width/100, 42*height/100);

        //Brett
        fill(205, 155, 112);
        rect(0, 0, width, 38*height/100, 0, 0, 70, 70);


        //Zielfarbe
        fill(ziel.r, ziel.g, ziel.b);
        ellipse(width/2, 21*height/100, 30*width/100, 30*width/100);

        //roter Topf
        fill(rot.r,rot.g,rot.b);
        ellipse(29*width/100, 54*height/100, 18*width/100, 18*width/100);

        //gelber Topf
        fill(gelb.r,gelb.g,gelb.b);
        ellipse(71*width/100, 54*height/100, 18*width/100, 18*width/100);

        //blauer Topf
        fill(blau.r,blau.g,blau.b);
        ellipse(29*width/100, 72*height/100, 18*width/100, 18*width/100);

        //weißer Topf
        fill(weiss.r,weiss.g,weiss.b);
        ellipse(71*width/100, 72*height/100, 18*width/100, 18*width/100);

        // Button Mischen
        fill(168,230,207);
        rect(6*width/100, 88*height/100, 88*width/100, 7*height/100, 70);
        fill(60);
        textSize(60);
        textAlign(CENTER, CENTER);
        text("Mischen", width/2, 915*height/1000);

        // Knöpfe oben: Rückgängig, Wiederherstellen, Reset
        fill(139, 225, 234);
        rect(55*width/100, 7*height/100, 11*width/100, 11*width/100, 25);
        rect(69*width/100, 7*height/100, 11*width/100, 11*width/100, 25);
        rect(83*width/100, 7*height/100, 11*width/100, 11*width/100, 25);

        fill(60);
        textSize(70);
        text("↶", 605*width/1000, 95*height/1000);
        text("↷", 745*width/1000, 95*height/1000);
        text("↻", 885*width/1000, 95*height/1000);

        // Level-Anzeige
        textAlign(LEFT, CENTER);
        textSize(60);
        text("Level " + level, 13*width/100, 95*height/1000);
        textAlign(CENTER, CENTER);

        float summe = rot.tropfen + gelb.tropfen + blau.tropfen + weiss.tropfen;

        if (summe > 0 && gemischt) {

        Farbe mischung = mische(rot.tropfen, gelb.tropfen, blau.tropfen, weiss.tropfen);
        fill(mischung.r, mischung.g, mischung.b);

            ellipse(width/2, 63*height/100, width/4, width/4);

            float abstand = dist(ziel.r, ziel.g, ziel.b, mischung.r, mischung.g, mischung.b);
            int prozent = max(0, round(100 - abstand / 2));

            if (prozent >= 90) {
                geschafft = true;
            }

            fill(60);
            textSize(90);
            text(prozent + "%", width/2, 33*height/100);

            if (geschafft) {
                // dunkle Ebene über alles
                fill(0, 0, 0, 150);
                rect(0, 0, width, height);

                // Lob (später Bilder)
                fill(255);
                textSize(110);
                if (prozent == 100) {
                    text("Perfekt!", width/2, 45*height/100);
                } else {
                    text("Gut gemacht!", width/2, 45*height/100);
                }
                textSize(80);
                text(prozent + "%", width/2, 53*height/100);

                // Knopf Nächstes Level
                fill(168, 230, 207);
                rect(6*width/100, 88*height/100, 88*width/100, 7*height/100, 70);
                fill(60);
                textSize(60);
                if (level < 5) {
                    text("Nächstes Level", width/2, 915*height/1000);
                } else {
                    text("Neue Farbe", width/2, 915*height/1000);
                }

                // Knopf Level wiederholen
                fill(139, 225, 234);
                rect(6*width/100, 79*height/100, 88*width/100, 7*height/100, 70);
                fill(60);
                text("Level wiederholen", width/2, 825*height/1000);
            }

        } else {
            if (anzahl == maxTropfen) {
                fill(60);
                textSize(60);
                text("Palette voll", width/2, 33*height/100);
            }
            // tropfen rot
            fill(rot.r, rot.g, rot.b);
            ellipse(width/2 - width/20, 63*height/100 - width/20, sqrt(rot.tropfen)*width/15, sqrt(rot.tropfen)*width/15);

            // tropfen gelb
            fill(gelb.r, gelb.g, gelb.b);
            ellipse(width/2 + width/20, 63*height/100 - width/20, sqrt(gelb.tropfen)*width/15, sqrt(gelb.tropfen)*width/15);

            // tropfen blau
            fill(blau.r, blau.g, blau.b);
            ellipse(width/2 - width/20, 63*height/100 + width/20, sqrt(blau.tropfen)*width/15, sqrt(blau.tropfen)*width/15);

            // tropfen weiss
            fill(weiss.r, weiss.g, weiss.b);
            ellipse(width/2 + width/20, 63*height/100 + width/20, sqrt(weiss.tropfen)*width/15, sqrt(weiss.tropfen)*width/15);

        }
    }

    public void mousePressed(){

        if (geschafft) {
            if (mouseX > 6*width/100 && mouseX < 94*width/100 && mouseY > 88*height/100 && mouseY < 95*height/100){
                naechstesLevel();
            }
            if (mouseX > 6*width/100 && mouseX < 94*width/100 && mouseY > 79*height/100 && mouseY < 86*height/100){
                levelWiederholen();
            }
            return;
        }

        gemischt = false;

        // rot
        if (dist(mouseX, mouseY, 29*width/100, 54*height/100) < 9*width/100 && anzahl < maxTropfen){
            tropfenDazu(0);
        }
        // gelb
        if (dist(mouseX, mouseY, 71*width/100, 54*height/100) < 9*width/100 && anzahl < maxTropfen){
            tropfenDazu(1);
        }
        // blau
        if (dist(mouseX, mouseY, 29*width/100, 72*height/100) < 9*width/100 && anzahl < maxTropfen){
            tropfenDazu(2);
        }
        // weiss
        if (dist(mouseX, mouseY, 71*width/100, 72*height/100) < 9*width/100 && anzahl < maxTropfen){
            tropfenDazu(3);
        }

        if (mouseX > 6*width/100 && mouseX < 94*width/100 && mouseY > 88*height/100 && mouseY < 95*height/100){
            gemischt = true;
        }

        // Rückgängig
        if (mouseX > 55*width/100 && mouseX < 66*width/100 && mouseY > 7*height/100 && mouseY < 12*height/100 && anzahl > 0){
            anzahl = anzahl - 1;
            zaehleTropfen();
        }

        // Wiederherstellen
        if (mouseX > 69*width/100 && mouseX < 80*width/100 && mouseY > 7*height/100 && mouseY < 12*height/100 && anzahl < gemerkt){
            anzahl = anzahl + 1;
            zaehleTropfen();
        }

        // Reset
        if (mouseX > 83*width/100 && mouseX < 94*width/100 && mouseY > 7*height/100 && mouseY < 12*height/100){
            anzahl = 0;
            gemerkt = 0;
            zaehleTropfen();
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

    public void neueZielfarbe(){
        int[] anteile = new int[4]; //rot, gelb, blau weiss
    for(int i = 0; i < level + 2; i++){
        int zufall = (int) random(4);
        anteile[zufall] = anteile[zufall] + 1;
    }
    ziel = mische(anteile[0], anteile[1], anteile[2], anteile[3]);
    if (anteile[0] == level + 2 || anteile[1] == level +2 || anteile[2] == level +2 || anteile[3] == level +2){
        neueZielfarbe();
    }
    }

    public void tropfenDazu(int farbe) {
        verlauf[anzahl] = farbe;
        anzahl = anzahl + 1;
        gemerkt = anzahl;
        zaehleTropfen();
    }

    public void zaehleTropfen(){
        rot.tropfen = 0;
        gelb.tropfen = 0;
        blau.tropfen = 0;
        weiss.tropfen = 0;

        for (int i = 0; i < anzahl; i++){
            if (verlauf[i] == 0) { rot.tropfen = rot.tropfen + 1; }
            if (verlauf[i] == 1) { gelb.tropfen = gelb.tropfen + 1; }
            if (verlauf[i] == 2) { blau.tropfen = blau.tropfen + 1; }
            if (verlauf[i] == 3) { weiss.tropfen = weiss.tropfen + 1; }
        }
    }


    public void levelWiederholen() {
        anzahl = 0;
        gemerkt = 0;
        zaehleTropfen();
        gemischt = false;
        geschafft = false;
    }

    public void naechstesLevel() {
        if (level < 5) {
            level = level + 1;
        }
        levelWiederholen();
        neueZielfarbe();
    }

}
