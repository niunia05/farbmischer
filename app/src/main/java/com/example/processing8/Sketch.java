package com.example.processing8;

import processing.core.PApplet;
import processing.core.PFont;
import processing.core.PImage;

public class Sketch extends PApplet {
    public class Farbe {
        int r, g, b; //rgb Farbe

        public Farbe(int r, int g, int b){
            this.r = r;
            this.g = g;
            this.b = b;
        }
    }

    Farbe rot = new Farbe(235, 45, 95);
    Farbe gelb = new Farbe(255, 220, 35);
    Farbe blau = new Farbe(35, 110, 225);
    Farbe weiss = new Farbe(255, 255, 255);

    // Farben für die Knöpfe
    Farbe mint = new Farbe(168, 230, 207);
    Farbe hellblau = new Farbe(139, 225, 234);

    PImage klecks;
    PImage palette;
    PImage brett;
    PImage knopf;
    PImage glanz;
    PImage zurueck;
    PImage vor;
    PImage reset;

    // Nummern der Farben in den Listen
    final int ROT = 0;
    final int GELB = 1;
    final int BLAU = 2;
    final int WEISS = 3;

    int[] tropfen = new int[4]; //wie viele Tropfen von jeder Farbe

    // Startseite: vier Kleckse über dem Titel, die ihre Farbe wechseln
    boolean startseite = true;
    Farbe[] startFarben = new Farbe[4];
    Farbe[] bunt; //sechs Mischfarben zum Durchwechseln
    int wechsel = 0;

    boolean gemischt = false;
    boolean geschafft = false;
    int mischZeit = 0; //wann zuletzt gemischt wurde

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

        // Bilder laden und auf die richtige Größe bringen
        klecks = loadImage("klecks.png");
        klecks.resize(30*width/100, 30*width/100);
        palette = loadImage("palette.png");
        palette.resize(84*width/100, 42*height/100);
        brett = loadImage("brett.png");
        brett.resize(117*width/100, 44*height/100);
        knopf = loadImage("knopf.png");
        knopf.resize(width, 95*height/1000);
        glanz = loadImage("glanz.png");
        glanz.resize(30*width/100, 30*width/100);
        zurueck = loadImage("zurueck.png");
        zurueck.resize(13*width/100, 13*width/100);
        vor = loadImage("vor.png");
        vor.resize(13*width/100, 13*width/100);
        reset = loadImage("reset.png");
        reset.resize(13*width/100, 13*width/100);
        imageMode(CENTER);

        // eigene Schrift
        PFont schrift = createFont("schrift.ttf", 60);
        textFont(schrift);

        // Mischfarben für die Startseite (ohne Weiß, damit sie kräftig sind)
        bunt = new Farbe[] {mische(2, 1, 0, 0), mische(0, 2, 1, 0), mische(1, 0, 2, 0),
                mische(1, 2, 0, 0), mische(0, 1, 2, 0), mische(2, 0, 1, 0)};
        for (int i = 0; i < 4; i++) {
            startFarben[i] = bunt[i];
        }

        neueZielfarbe();
    }

    public void draw() {
        background(255,244,212);

        if (startseite) {
            maleStartseite();
            return;
        }

        //Farbpalette
        malePalette(63);

        //Brett
        image(brett, width/2, 22*height/100);
        
        //Zielfarbe
        maleKlecks(ziel, width/2, 21*height/100, 30*width/100);

        // Button Mischen
        textAlign(CENTER, CENTER);
        maleKnopf(mint, "Mischen", 915*height/1000);

        // Knöpfe oben: Rückgängig, Wiederherstellen, Reset
        tint(hellblau.r, hellblau.g, hellblau.b);
        image(zurueck, 605*width/1000, 95*height/1000);
        image(vor, 745*width/1000, 95*height/1000);
        image(reset, 885*width/1000, 95*height/1000);
        noTint();

        // Level-Anzeige
        fill(60);
        textAlign(LEFT, CENTER);
        textSize(120);
        text("<", 5*width/100, 95*height/1000);
        textSize(80);
        text("Level " + level, 13*width/100, 95*height/1000);
        textAlign(CENTER, CENTER);

        float summe = tropfen[ROT] + tropfen[GELB] + tropfen[BLAU] + tropfen[WEISS];

        if (summe > 0 && gemischt) {
            Farbe mischung = mische(tropfen[ROT], tropfen[GELB], tropfen[BLAU], tropfen[WEISS]);
            maleKlecks(mischung, 52*width/100, 62*height/100, 25*width/100);

            float abstand = dist(ziel.r, ziel.g, ziel.b, mischung.r, mischung.g, mischung.b);
            int prozent = max(0, round(100 - abstand / 2));

            if (prozent >= 90) {
                geschafft = true;
            }

            fill(60);
            textSize(125);
            text(prozent + "%", width/2, 315*height/1000);

            if (zeigeLob()) {
                // dunkle Ebene über alles
                fill(0, 0, 0, 150);
                rect(0, 0, width, height);

                // Lob (später Bilder)
                fill(255);
                textSize(150);
                if (prozent == 100) {
                    text("Perfekt!", width/2, 45*height/100);
                } else {
                    text("Gut gemacht!", width/2, 45*height/100);
                }
                textSize(110);
                text(prozent + "%", width/2, 53*height/100);

                // Knopf Nächstes Level
                if (level < 5) {
                    maleKnopf(mint, "Nächstes Level", 915*height/1000);
                } else {
                    maleKnopf(mint, "Neue Farbe", 915*height/1000);
                }

                // Knopf Level wiederholen
                maleKnopf(hellblau, "Level wiederholen", 815*height/1000);
            }
        } else {
            if (anzahl == maxTropfen) {
                fill(60);
                textSize(80);
                text("Palette voll", width/2, 315*height/1000);
            }
            // tropfen rot
            maleKlecks(rot, 52*width/100 - width/20, 62*height/100 + width/20, sqrt(tropfen[ROT])*width/15);

            // tropfen gelb
            maleKlecks(gelb, 52*width/100 - width/20, 62*height/100 - width/20, sqrt(tropfen[GELB])*width/15);

            // tropfen blau
            maleKlecks(blau, 52*width/100 + width/20, 62*height/100 - width/20, sqrt(tropfen[BLAU])*width/15);

            // tropfen weiss
            maleKlecks(weiss, 52*width/100 + width/20, 62*height/100 + width/20, sqrt(tropfen[WEISS])*width/15);
        }
    }

    // das Lob kommt erst nach 1 Sekunde, damit man die fertige Farbe sieht
    public boolean zeigeLob() {
        return geschafft && millis() - mischZeit > 1000;
    }

    public void maleStartseite() {
        // immer nach 40 Bildern bekommt der nächste Klecks eine neue Farbe
        if (frameCount % 40 == 0) {
            startFarben[wechsel % 4] = bunt[(wechsel + 4) % 6];
            wechsel = wechsel + 1;
        }

        image(brett, width/2, 14*height/100);
        for (int i = 0; i < 4; i++) {
            maleKlecks(startFarben[i], (17 + i*22)*width/100, 10*height/100, 17*width/100);
        }

        fill(60);
        textAlign(CENTER, CENTER);
        textSize(185);
        text("Farbmischer", width/2, 21*height/100);

        malePalette(55);
        maleKlecks(mische(0, 2, 1, 0), 52*width/100, 54*height/100, 25*width/100);

        textSize(80);
        text("Misch die Farbe auf", width/2, 80*height/100);
        text("dem Brett nach!", width/2, 84*height/100);
        maleKnopf(mint, "Spielen", 925*height/1000);
    }

    // malt die Palette mit den vier Farben, mitte = Höhe der Mitte in Prozent
    public void malePalette(int mitte) {
        image(palette, width/2, mitte*height/100);
        maleKlecks(rot, 23*width/100, mitte*height/100, 18*width/100);
        maleKlecks(gelb, 35*width/100, (mitte - 12)*height/100, 18*width/100);
        maleKlecks(blau, 63*width/100, (mitte - 12)*height/100, 18*width/100);
        maleKlecks(weiss, 77*width/100, (mitte - 1)*height/100, 18*width/100);
    }

    // färbt den weißen Klecks ein und malt ihn
    public void maleKlecks(Farbe f, float x, float y, float groesse) {
        tint(f.r, f.g, f.b);
        image(klecks, x, y, groesse, groesse);
        noTint();
        image(glanz, x, y, groesse, groesse);
    }

    // färbt den weißen Knopf ein, malt ihn und schreibt den Text drauf
    public void maleKnopf(Farbe f, String wort, float y) {
        tint(f.r, f.g, f.b);
        image(knopf, width/2, y);
        noTint();
        fill(60);
        textSize(80);
        text(wort, width/2, y - height/200);
    }

    public void mousePressed(){
        if (startseite) {
            if (mouseX > 6*width/100 && mouseX < 94*width/100 && mouseY > 88*height/100 && mouseY < 97*height/100){
                startseite = false;
            }
            return;
        }

        if (geschafft) {
            if (zeigeLob()) {
                if (mouseX > 6*width/100 && mouseX < 94*width/100 && mouseY > 87*height/100 && mouseY < 96*height/100){
                    naechstesLevel();
                }
                if (mouseX > 6*width/100 && mouseX < 94*width/100 && mouseY > 77*height/100 && mouseY < 86*height/100){
                    levelWiederholen();
                }
            }
            return;
        }

        gemischt = false;

        // rot
        if (dist(mouseX, mouseY, 23*width/100, 63*height/100) < 9*width/100 && anzahl < maxTropfen){
            tropfenDazu(ROT);
        }
        // gelb
        if (dist(mouseX, mouseY, 35*width/100, 51*height/100) < 9*width/100 && anzahl < maxTropfen){
            tropfenDazu(GELB);
        }
        // blau
        if (dist(mouseX, mouseY, 63*width/100, 51*height/100) < 9*width/100 && anzahl < maxTropfen){
            tropfenDazu(BLAU);
        }
        // weiss
        if (dist(mouseX, mouseY, 77*width/100, 62*height/100) < 9*width/100 && anzahl < maxTropfen){
            tropfenDazu(WEISS);
        }

        if (mouseX > 6*width/100 && mouseX < 94*width/100 && mouseY > 87*height/100 && mouseY < 96*height/100){
            gemischt = true;
            mischZeit = millis();
        }

        // Pfeil < zurück zur Startseite
        if (mouseX < 40*width/100 && mouseY > 6*height/100 && mouseY < 13*height/100){
            startseite = true;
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

    public void neueZielfarbe() {
        int[] anteile = new int[4]; //rot, gelb, blau, weiss

        // zuerst zwei verschiedene Farben, damit nie eine reine Farbe herauskommt
        int erste = (int) random(4);
        int zweite = (erste + 1 + (int) random(3)) % 4;
        anteile[erste] = 1;
        anteile[zweite] = 1;

        // die restlichen Tropfen sind beliebig
        for (int i = 0; i < level; i++) {
            int zufall = (int) random(4);
            anteile[zufall] = anteile[zufall] + 1;
        }

        ziel = mische(anteile[ROT], anteile[GELB], anteile[BLAU], anteile[WEISS]);
    }

    public void tropfenDazu(int farbe) {
        // Liste voll: nichts tun
        if (anzahl >= verlauf.length) {
            return;
        }

        verlauf[anzahl] = farbe;
        anzahl = anzahl + 1;
        gemerkt = anzahl;
        zaehleTropfen();
    }

    public void zaehleTropfen() {
        tropfen = new int[4];

        for (int i = 0; i < anzahl; i++) {
            tropfen[verlauf[i]] = tropfen[verlauf[i]] + 1;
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
