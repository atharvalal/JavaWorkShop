package sem1.week12;

import java.util.ArrayList;

public class CompanyApp {
    public static void main(String[] args) {
        ArrayList<BusCompany> busCompanies = new ArrayList<>();
        BusCompany c1= new BusCompany("KathmanduMetro","Bagbazar",98576);
        BusCompany c2 = new BusCompany("DalluMetro","Dallu",92000);
        busCompanies.add(c1);
        busCompanies.add(c2);
    }



}
