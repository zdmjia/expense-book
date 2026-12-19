import model.Record;
import service.RecordService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static final RecordService service = new RecordService();

    public static void printList(ArrayList<Record> list) {
        for (int i = 0; i < list.size(); ++i) {
            Record r = list.get(i);
            System.out.printf("%2d %-8s %8.2f %s %s%n", r.getId(), r.getType(), r.getAmountFen() / 100.0, r.getNote(), r.getDate());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("0 退出");
            System.out.println("1 记一笔 ");
            System.out.println("2 查看全部");
            System.out.println("3 删除");
            System.out.println("4 查看月账单");
            System.out.println("5 分类统计");
            System.out.println("6 极值与均值");
            System.out.println("7 金额范围筛选");
            String number = input.nextLine();
            switch (number) {
                case "0":
                    System.out.println("0 退出");
                    return;
                case "1":
                    System.out.println("1 记一笔");
                    LocalDate nowDate = LocalDate.now();
                    while (true) {
                        System.out.println("补记日期按1，顺记按回车");
                        String judgment = input.nextLine();

                        if (judgment.isEmpty()) {
                            break;
                        }
                        if (judgment.equals("1")) {
                            while (true) {
                                try {
                                    System.out.println("请输入日期：“例：1949-10-01”");
                                    String dateText = input.nextLine();//dateText是输入的日期转格式的中间变量
                                    LocalDate dateText1 = LocalDate.parse(dateText);  //dateText1是要送进Record的date的日期，现在赋值当天日期为后面改写日期做准备
                                    nowDate = dateText1;
                                    break;
                                } catch (DateTimeParseException e) {
                                    System.out.println("日期格式错误");
                                }
                            }
                            break;
                        }
                        System.out.println("只能输入 1 或直接回车");
                    }

                    System.out.println("请输入类型：");
                    String type = input.nextLine();
                    String amount = "";
                    while (true) {
                        System.out.println("请输入金额：");
                        amount = input.nextLine();
                        try {
                            double value = Double.parseDouble(amount);   // 这回接住返回值
                            if (value < 0) {                             // ← 业务关：负数拦截
                                System.out.println("金额不能是负数！");
                                continue;
                            }
                            if (new BigDecimal(amount).scale() > 2) {
                                System.out.println("金额最多两位小数！");
                                continue;
                            }
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("金额必须是数字！");
                        }
                    }
                    System.out.println("请输入备注：");
                    String note = input.nextLine();
                    service.add(new Record(nowDate, type, (int) Math.round(Double.parseDouble(amount) * 100), note));
                    printList(service.getAll());
                    System.out.println("记账成功");

                    break;
                case "2":
                    System.out.println("2 查看全部");
                    if (service.getAll().isEmpty()) {
                        System.out.println("还没有账单");
                        break;
                    }
                    ArrayList<Record> all = service.getAll();
                    printList(service.getAll());
                    System.out.printf("总金额：%.2f%n", service.totalFen(all) / 100.0);
                    break;
                case "3":
                    System.out.println("3 删除");
                    while (true) {

                        if (service.getAll().isEmpty()) {
                            System.out.println("没有数据，返回主界面");
                            break;
                        }
                        System.out.println("请输入要删除的编号：");
                        String indexText = input.nextLine();

                        try {
                            int id = Integer.parseInt(indexText);
                            boolean ok = service.deleteById(id);

                            if (ok) {
                                System.out.println("删除成功");
                                if (service.getAll().isEmpty()) System.out.println("数据已空");
                                else printList(service.getAll());
                                break;
                            }
                            System.out.println("没有这个编号,请重新输入");
                            continue;

                        } catch (NumberFormatException e) {
                            System.out.println("只能输入数字，请重新输入");
                        }
                        break;
                    }


                    break;
                case "4":
                    System.out.println("4 查看月账单");
                    YearMonth inputYearMonth;
                    while (true) {
                        try {
                            System.out.println("请输入年月日期：例：1949-10");
                            String yearMonth = input.nextLine();
                            inputYearMonth = YearMonth.parse(yearMonth);  // 转化转化格式
                            break;
                        } catch (DateTimeParseException e) {
                            System.out.println("格式错误！");
                        }

                    }
                    ArrayList<Record> outputYearMonth = service.filterByMonth(inputYearMonth);
                    if (outputYearMonth.isEmpty()) {
                        System.out.println("这个月没有账单");
                        break;
                    } else {
                        printList(outputYearMonth);
                        System.out.printf("月合计：%.2f%n", service.totalFen(outputYearMonth) / 100.0);
                    }
                    break;
                case "5":
                    System.out.println("5 分类统计：");
                    HashMap<String, Integer> byType = service.sumByType();//接收出分类表，用于后面打印循环
                    if (byType.isEmpty()) {
                        System.out.println("还没有账单");
                        break;
                    } else {
                        HashMap<String, Double> ratioMap = service.ratioByType();
                        ArrayList<String> typeList = new ArrayList<>(byType.keySet());
                        typeList.sort((a, b) -> byType.get(b) - byType.get(a));
                        for (String type1 : typeList) {
                            System.out.printf("%-8s %8.2f %6.2f%%%n", type1, byType.get(type1) / 100.0, ratioMap.get(type1));
                        }
                    }
                    break;
                case "6":
                    System.out.println("6 极值与均值：");
                    Record maxRecord = service.maxRecord();
                    if (maxRecord == null) {
                        System.out.println("还没有账单");
                        break;
                    }
                    ArrayList<Record> maxList = new ArrayList<>();
                    maxList.add(maxRecord);
                    System.out.println("最贵的一笔：");
                    printList(maxList);
                    System.out.printf("平均每笔：%.2f%n", service.averageFen() / 100.0);
                    break;
                case "7":
                    System.out.println("7 金额范围筛选:");
                    double min;
                    double max;
                    while (true) {
                        while (true) {
                            System.out.println("请输入最小值：");
                            String minText = input.nextLine();
                            try {
                                min = Double.parseDouble(minText);
                                if (min < 0) {
                                    System.out.println("最小值不能是负数！");
                                    continue;
                                }
                                if (new BigDecimal(minText).scale() > 2) {
                                    System.out.println("金额最多两位小数！");
                                    continue;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("金额必须是数字！！！");
                                continue;
                            }
                            break;
                        }
                        while (true) {
                            System.out.println("请输入最大值：");
                            String maxText = input.nextLine();
                            try {
                                max = Double.parseDouble(maxText);
                                if (max < 0) {
                                    System.out.println("最大值不能是负数！");
                                    continue;
                                }
                                if (new BigDecimal(maxText).scale() > 2) {
                                    System.out.println("金额最多两位小数！");
                                    continue;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("金额必须是数字！！！");
                                continue;
                            }
                            break;
                        }
                        if (min > max) {
                            System.out.println("最小值不能大于最大值！请重新输入");
                            continue;
                        }
                        break;
                    }
                    int minFen = (int) Math.round(min * 100);
                    int maxFen = (int) Math.round(max * 100);
                    ArrayList<Record> rangeList = service.filterByAmount(minFen, maxFen);
                    if (rangeList.isEmpty()) {
                        System.out.println("这个区间没有账单");
                        break;
                    }
                    printList(rangeList);
                    System.out.printf("共%d笔，区间合计%.2f元%n", rangeList.size(), service.totalFen(rangeList) / 100.0);
                    break;
                default:
                    System.out.println("输入无效");
            }
        }
    }
}
