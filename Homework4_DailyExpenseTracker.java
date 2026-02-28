public class Homework4_DailyExpenseTracker {

    public static void main(String[] args) {

        String name="Mohd Hilali Said";
        String reg="24BIA054";

        String[] categories={"Food","Transport","Airtime","Entertainment","Stationery","Other"};
        double[][] expenses={
            {12000,4000,2000,3000,1000,0},
            {10000,3000,1000,0,2000,500},
            {15000,5000,2000,5000,0,1000},
            {9000,4000,0,0,3000,0},
            {13000,6000,1000,2000,0,0},
            {11000,4000,2000,7000,1000,0},
            {14000,5000,1500,0,2000,500}
        };

        double total=0;
        for(int i=0;i<7;i++)
            for(int j=0;j<6;j++)
                total+=expenses[i][j];

        System.out.println("==== 7 DAY REPORT ====");
        System.out.println("Student: "+name+" - "+reg);
        System.out.println("Total Spending: "+total);
        System.out.println("Daily Average: "+(total/7));
        System.out.println("======================");
    }
}