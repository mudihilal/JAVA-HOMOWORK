public class Homework2_FamilyAgeAnalyzer {
    public static void main(String[] args) {

        String student = "Mohd Hilali Said";
        String reg = "24BIA054";

        String[] names = {"Me","Father","Mother","Sister","Brother"};
        int[] ages = {22,55,50,25,18};
        String[] relation = {"Self","Father","Mother","Sister","Brother"};

        int total = 0;
        for(int a : ages) total += a;

        double average = (double) total / ages.length;

        int oldest = ages[0], youngest = ages[0];
        String oldName = names[0], youngName = names[0];

        for(int i=0;i<ages.length;i++){
            if(ages[i] > oldest){ oldest = ages[i]; oldName = names[i]; }
            if(ages[i] < youngest){ youngest = ages[i]; youngName = names[i]; }
        }

        System.out.println("==== FAMILY AGE REPORT ====");
        System.out.println("Student: "+student+" - "+reg);

        for(int i=0;i<names.length;i++){
            System.out.println(names[i]+" ("+relation[i]+") - "+ages[i]);
        }

        System.out.println("Average: "+average);
        System.out.println("Oldest: "+oldName);
        System.out.println("Youngest: "+youngName);
        System.out.println("Age Gap: "+(oldest-youngest));
        System.out.println("===========================");
    }
}