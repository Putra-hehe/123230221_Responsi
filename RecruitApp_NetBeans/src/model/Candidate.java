package model;

public class Candidate extends Person implements Seleksi {
    private int id;
    private double writing;
    private double coding;
    private double interview;

    public Candidate(int id, String name, String path, double writing, double coding, double interview) {
        super(name, path);
        this.id = id;
        this.writing = writing;
        this.coding = coding;
        this.interview = interview;
    }

    public Candidate(String name, String path, double writing, double coding, double interview) {
        super(name, path);
        this.writing = writing;
        this.coding = coding;
        this.interview = interview;
    }

    @Override
    public double hitungScore() {
        return (writing + coding + interview) / 3.0;
    }

    @Override
    public String getStatus() {
        return hitungScore() >= 85 ? "DITERIMA" : "TIDAK DITERIMA";
    }

    public int getId() {
        return id;
    }

    public double getWriting() {
        return writing;
    }

    public double getCoding() {
        return coding;
    }

    public double getInterview() {
        return interview;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setWriting(double writing) {
        this.writing = writing;
    }

    public void setCoding(double coding) {
        this.coding = coding;
    }

    public void setInterview(double interview) {
        this.interview = interview;
    }
}
