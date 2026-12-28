package com.example.kelompok6;

public class Soal {

    private int id;
    private String pertanyaan;
    private String opsiA;
    private String opsiB;
    private String opsiC;
    private String opsiD;
    private String jawaban;
    private String penjelasan;
    private int gambar;
    private int audio;
    private String level; // "mudah", "sedang", "sulit"
    private String type;  // "gambar", "audio", "biasa"

    public Soal(
            String pertanyaan,
            String opsiA,
            String opsiB,
            String opsiC,
            String opsiD,
            String jawaban,
            String penjelasan,
            int gambar,
            int audio,
            String level,
            String type
    ) {
        this.pertanyaan = pertanyaan;
        this.opsiA = opsiA;
        this.opsiB = opsiB;
        this.opsiC = opsiC;
        this.opsiD = opsiD;
        this.jawaban = jawaban;
        this.penjelasan = penjelasan;
        this.gambar = gambar;
        this.audio = audio;
        this.level = level;
        this.type = type;
    }

    public Soal(
            int id,
            String pertanyaan,
            String opsiA,
            String opsiB,
            String opsiC,
            String opsiD,
            String jawaban,
            String penjelasan,
            int gambar,
            int audio,
            String level,
            String type
    ) {
        this.id = id;
        this.pertanyaan = pertanyaan;
        this.opsiA = opsiA;
        this.opsiB = opsiB;
        this.opsiC = opsiC;
        this.opsiD = opsiD;
        this.jawaban = jawaban;
        this.penjelasan = penjelasan;
        this.gambar = gambar;
        this.audio = audio;
        this.level = level;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public String getPertanyaan() {
        return pertanyaan;
    }

    public String getOpsiA() {
        return opsiA;
    }

    public String getOpsiB() {
        return opsiB;
    }

    public String getOpsiC() {
        return opsiC;
    }

    public String getOpsiD() {
        return opsiD;
    }

    public String getJawaban() {
        return jawaban;
    }

    public String getPenjelasan() {
        return penjelasan;
    }

    public int getGambar() {
        return gambar;
    }

    public int getAudio() {
        return audio;
    }

    public String getLevel() {
        return level;
    }

    public String getType() {
        return type;
    }
}
