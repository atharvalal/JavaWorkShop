package sem1.week12;

public class BusCompany {
    private String companyName;
    private String companyAddress;
    private int companyNumber;

    public BusCompany(String companyName, String companyAddress, int companyNumber) {
        this.companyName = companyName;
        this.companyAddress = companyAddress;
        this.companyNumber = companyNumber;

    }
    public String getCompanyName() {
        return companyName;

    }
    public String getCompanyAddress() {
        return companyAddress;

    }
    public int getCompanyNumber() {
        return companyNumber;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }
    public void setCompanyNumber(int companyNumber) {
        this.companyNumber = companyNumber;
    }
    public String toString() {
        return companyName + ", " + companyAddress + ", " + companyNumber;
    }

}
