package projects.Banking_Management_System.models;


public class Customer   {

    private int customerId;
    private String name;
    private String dob;
    private long mobileNum;
    private String address;
    private String govId;
    private boolean vipFacility;
    private Account account;

     public Customer(int customerId, String name, String dob,
                    long mobileNum, String address, String govId) {
        this.customerId = customerId;
        this.name = name;
        this.dob = dob;
        this.mobileNum = mobileNum;
        this.address = address;
        this.govId = govId;
    }
    public void setAccount(Account account) {
        this.account = account;
    }

    public Account getAccount() {
        return account;
    }

     public int getCustomerId() {
        return customerId;
    }

    public void setVipFacility(boolean vipFacility) {
        this.vipFacility = vipFacility;
    }
    public String getGovId() {
        return govId;
    }
    public void setGovId(String govId) {
        this.govId = govId;
    }
    public boolean getIsVip(){
        
        return vipFacility;
    }
   
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDob() {
        return dob;
    }
    public void setDOB(String dob) {
        this.dob = dob;
    }
    public long getMobile() {
        return mobileNum;
    }
    public void setMobileNum(long mobilrNum) {
        this.mobileNum = mobilrNum;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    
    
}




    
    

