import java.time.Year;

public class Homework1_PersonalCalculator {
    
    public static void main(String[] args) {

        String fullName = "Mohd Hilali Said";     
        String regNumber = "24BIA054";    
        int birthYear = 2004;                    

       
       String digitsOnly = regNumber.replaceAll("[^0-9]", "");
int lastDigits = Integer.parseInt(digitsOnly.substring(digitsOnly.length()-4));

       
        int nameLetters = fullName.replace(" ", "").length();

        int multiply = lastDigits * nameLetters;
        int age = Year.now().getValue() - birthYear;
        int agePlus = age + lastDigits;

        System.out.println("====== PERSONAL CALCULATOR REPORT ======");
        System.out.println("Student: " + fullName);
        System.out.println("Registration: " + regNumber);
        System.out.println("Last digits: " + lastDigits);
        System.out.println("Letters in name: " + nameLetters);
        System.out.println("Result: " + multiply);
        System.out.println("Age: " + age);
        System.out.println("Age + digits: " + agePlus);
        System.out.println("========================================");
    }
}

