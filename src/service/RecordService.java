package service;

import model.Record;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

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
    public int totalFen(ArrayList<Record> list){
        int total = 0;
        for(int i = 0; i < list.size(); ++i){
            total+=list.get(i).getAmountFen();
        }
        return total;
    }
    public ArrayList<Record> filterByMonth(YearMonth month){
        ArrayList<Record> monthList=new ArrayList<>() ;
        for(int i = 0 ; i < records.size();++i){
            if(YearMonth.from(records.get(i).getDate()).equals(month)){
                monthList.add(records.get(i));
            }
        }
        return monthList;
    }
    public HashMap<String ,Integer> sumByType(){
        HashMap<String,Integer> everMount = new HashMap<>();//收集分解清单
        for(int i = 0 ; i < records.size(); ++i){
            String type = records.get(i).getType();
           int old =  everMount.getOrDefault(type, 0);
            everMount.put(type, old + records.get(i).getAmountFen());
        }
        return everMount;
    }
}
