import model.Record;
import service.RecordService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static final RecordService service = new RecordService();

    public static void printAll() {
        ArrayList<Record> all = service.getAll();
        for (int i = 0; i < all.size(); ++i) {
            Record r = all.get(i);
            System.out.printf("%2d %-8s %8.2f %s %s%n",
                    r.getId(), r.getType(), r.getAmountFen()/100.0, r.getNote(), r.getDate());
        }
    }

    public static void main(String[] args) {
        Scanner inport = new Scanner(System.in);
        while (true) {
            System.out.println("1 记一笔 ");
            System.out.println("2 查看全部");
            System.out.println("3 删除");
            System.out.println("4 退出");

            String number = inport.nextLine();
            switch (number) {
                case "1":
                    System.out.println("1 记一笔");
                    System.out.println("请输入类型：");
                    String type = inport.nextLine();
                    String amount = "";
                    while (true) {
                        System.out.println("请输入金额：");
                        amount = inport.nextLine();
                        try {
                            double value = Double.parseDouble(amount);   // 这回接住返回值
                            if (value < 0) {                             // ← 业务关：负数拦截
                                System.out.println("金额不能是负数！");
                                continue;
                            }
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("金额必须是数字！");
                        }
                    }
                    System.out.println("请输入备注：");
                    String note = inport.nextLine();
                    service.add(new Record(LocalDate.now(), type, (int)Math.round(Double.parseDouble(amount)*100), note));
                    printAll();
                    System.out.println("记账成功");

                    break;
                case "2":
                    System.out.println("2 查看全部");
                    if (service.getAll().isEmpty()) {
                        System.out.println("还没有账单");
                        break;
                    }
                    int total = 0;
                    ArrayList<Record> all = service.getAll();
                    for (int i = 0; i < all.size(); ++i) {
                         total += all.get(i).getAmountFen();
                    }
                    printAll();
                    System.out.printf("总金额：%.2f%n", total/100.0);
                    break;
                case "3":
                    System.out.println("3 删除");
                    while (true) {

                        if (service.getAll().isEmpty()) {
                            System.out.println("没有数据，返回主界面");
                            break;
                        }
                        System.out.println("请输入要删除的编号：");
                        String indexText = inport.nextLine();

                        try {
                            int id = Integer.parseInt(indexText);
                            boolean ok =service.deleteById(id);

                            if (ok) {
                                System.out.println("删除成功");
                                if (service.getAll().isEmpty()) System.out.println("数据已空");
                                else printAll();
                                break;
                            }
                            System.out.println("没有这个编号,请重新输入");
                            continue;

                        } catch (NumberFormatException e) {
                            System.out.println("只能输入数字，请重新输入");
                        }
                    }


                    break;
                case "4":
                    System.out.println("4 退出");
                    return;
                default:
                    System.out.println("输入无效");

            }

        }

    }
}
