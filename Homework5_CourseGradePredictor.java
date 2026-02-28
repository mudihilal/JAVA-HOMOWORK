public class Homework5_CourseGradePredictor {

    public static void main(String[] args) {

        String name="Mohd Hilali";
        String reg="24BIA054";

        String[] courses={"PT821","PT822","PT823","PT824","PT825"};
        double[] coursework={32,28,35,22,30}; 

        System.out.println("==== GRADE PREDICTION ====");
        System.out.println("Student: "+name+" - "+reg);

        for(int i=0;i<courses.length;i++){

            double examPrediction=(coursework[i]/40)*60;
            double total=coursework[i]+examPrediction;

            System.out.println(courses[i]+" Total Prediction: "+total+
                    " Grade: "+getGrade(total));
        }

        System.out.println("==========================");
    }

    public static String getGrade(double total){
        if(total>=70) return "A";
        else if(total>=60) return "B+";
        else if(total>=50) return "B";
        else if(total>=40) return "C";
        else if(total>=35) return "D";
        else if(total>=30) return "E";
        else return "F";
    }
}