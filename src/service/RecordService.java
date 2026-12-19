package service;

import model.Record;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;

public class RecordService {
    private final ArrayList<Record> records = new ArrayList<>();

    public void add(Record r) {
        records.add(r);
    }

    public boolean deleteById(int id) {
        int targetIndex = -1;
        for (int i = 0; i < records.size(); ++i) {
            if (records.get(i).getId() == id) {
                targetIndex = i;
                break;
            }
        }
        if (targetIndex == -1) {
            return false;
        }
        records.remove(targetIndex);
        return true;
    }

    public ArrayList<Record> getAll() {
        return records;
    }

    public int totalFen(ArrayList<Record> list) {
        int total = 0;
        for (int i = 0; i < list.size(); ++i) {
            total += list.get(i).getAmountFen();
        }
        return total;
    }

    public ArrayList<Record> filterByMonth(YearMonth month) {
        ArrayList<Record> monthList = new ArrayList<>();
        for (int i = 0; i < records.size(); ++i) {
            if (YearMonth.from(records.get(i).getDate()).equals(month)) {
                monthList.add(records.get(i));
            }
        }
        return monthList;
    }

    public ArrayList<Record> filterByAmount(int minFen, int maxFen) {
        ArrayList<Record> amountList = new ArrayList<>();
        for (int i = 0; i < records.size(); ++i) {
            if (records.get(i).getAmountFen() >= minFen && records.get(i).getAmountFen() <= maxFen) {
                amountList.add(records.get(i));
            }
        }
        return amountList;
    }

    public HashMap<String, Integer> sumByType() {
        HashMap<String, Integer> everMount = new HashMap<>();//收集分解清单
        for (int i = 0; i < records.size(); ++i) {
            String type = records.get(i).getType();
            int old = everMount.getOrDefault(type, 0);
            everMount.put(type, old + records.get(i).getAmountFen());
        }
        return everMount;
    }

    public HashMap<String, Double> ratioByType() {
        HashMap<String, Integer> typeTotals = sumByType();
        int total = totalFen(records);
        HashMap<String, Double> ratios = new HashMap<>();
        if (total == 0) {
            for (String type : typeTotals.keySet()) {
                ratios.put(type, 0.0);
            }
            return ratios;
        }
        for (String type : typeTotals.keySet()) {
            ratios.put(type, typeTotals.get(type) * 100.0 / total);
        }
        return ratios;
    }

    public Record maxRecord() {
        if (records.isEmpty()) {
            return null;
        }
        Record champion = records.get(0);
        for (Record r : records) {
            if (champion.getAmountFen() < r.getAmountFen()) {
                champion = r;
            }
        }
        return champion;
    }

    public double averageFen() {
        return (double) totalFen(records) / records.size();
    }
}
