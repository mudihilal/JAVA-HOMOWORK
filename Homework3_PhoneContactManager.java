import java.util.ArrayList;

public class Homework3_PhoneContactManager {

    public static void main(String[] args) {

        String owner = "Mohd Hilali Said";
        String reg = "24BIA054";

        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> phones = new ArrayList<>();
        ArrayList<String> category = new ArrayList<>();

        names.add("Me"); phones.add("0751234567"); category.add("Family");
        names.add("Father"); phones.add("0741111111"); category.add("Family");
        names.add("Friend1"); phones.add("0712222222"); category.add("Friends");
        names.add("Classmate1"); phones.add("0783333333"); category.add("Classmates");
        names.add("Other1"); phones.add("0624444444"); category.add("Others");

        int vodacom=0, airtel=0, tigo=0;

        for(String phone: phones){
            if(phone.startsWith("074")||phone.startsWith("075")||phone.startsWith("076")) vodacom++;
            else if(phone.startsWith("078")||phone.startsWith("079")||phone.startsWith("068")) airtel++;
            else if(phone.startsWith("071")||phone.startsWith("065")||phone.startsWith("067")) tigo++;
        }

        System.out.println("==== PHONE ANALYSIS ====");
        System.out.println("Owner: "+owner+" - "+reg);
        System.out.println("Vodacom: "+vodacom);
        System.out.println("Airtel: "+airtel);
        System.out.println("Tigo: "+tigo);
        System.out.println("========================");
    }
}