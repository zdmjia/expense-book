package model;

import java.time.LocalDate;

public class Record {
    private static int nextId = 1;
    private final int id;
    private String type;
    private int amountFen;
    private String note;
    private final LocalDate date;

    public Record(LocalDate date, String type, int amountFen, String note) {
        this.id = nextId++;
        this.type = type;
        this.amountFen = amountFen;
        this.note = note;
        this.date = date;
    }

    public LocalDate getDate() {return date;}

    public int getId() {return id;}

    public String getType() {
        return type;
    }

    public int getAmountFen() {
        return amountFen;
    }

    public String getNote() {
        return note;
    }

    @Override
    public String toString() {
        return String.format("%2d [%s] %.2f元 %s", id, type, amountFen / 100.0, note);
    }
}


