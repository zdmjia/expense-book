package model;

public class Record {
    private static int nextId = 1;
    private  final  int id;
    private String type;
    private double amount;
    private String note;

    public Record(String type, double amount, String note) {
        this.id = nextId++;
        this.type = type;
        this.amount = amount;
        this.note = note;
    }

    public int getId() {return id;}

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getNote() {
        return note;
    }

    @Override
    public String toString() {
        return String.format("%2d [%s] %.2f元 %s",id, type,amount,note);
    }
}


