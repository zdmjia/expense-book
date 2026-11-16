package model;

public class Record {
    private String type;
    private double amount;
    private String note;

    public Record(String type, double amount, String note) {
        this.type = type;
        this.amount = amount;
        this.note = note;
    }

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
        return String.format("[%s] %.2f元 %s", type,amount,note);
    }
}


