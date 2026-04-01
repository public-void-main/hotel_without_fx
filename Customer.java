import java.util.*;

enum ID_TYPE{EMPLOYEE_ID, SOCIAL_SECURITY, PASSPORT, PAN, AADHAR, DRIVERS_LICENSE};
enum CustomerType { REGULAR, COMPANY}
public class Customer{
private String contact; private String name;
private String address; private int id; private ID_TYPE id_type;
private int cust_id;private boolean is_company;
private int company_id; private String company_name; Company c;
private static int customers=0;
private double c_discount=0;
private CustomerType c_type;

Customer(int cust_id){
    this.cust_id=cust_id;
    Customer.customers=Customer.customers+1;
}
public static class CustomerFile {
    public static void saveCustomer(Customer c){
        TextToCsv.appendToTextFile(
            "CustomerDetails.csv",
            "Name,Contact,ID,ID_Type,Address,Company_Name,Company_ID",
            safe(c.getName()),
            safe(c.getContact()),
            String.valueOf(c.getId()),
            (c.getId_type() != null ? c.getId_type().toString() : "NA"),
            safe(c.getAddress()),
            safe(c.getCompany_name()),
            String.valueOf(c.getCompany_id())
        );
    }

    private static String safe(String s){
        return (s == null) ? "NA" : s;
    }
}
public static void main(String[]args){

}

public void setC_type(CustomerType type) {
    this.c_type = type;
    this.is_company = (type == CustomerType.COMPANY);
}

public void setC(Company c) {
    this.c = c;
    if(is_company){
    this.company_id = c.c_id;
    this.company_name = c.Name;
    c_discount = c.getDiscount();
    }else{
        System.out.println("Not a Corporate Customer!");
    }
}

public void setName(String name) {
    this.name = name;
}
public void setAddress(String address) {
    this.address = address;
}
public void setContact(String contact) {
    this.contact = contact;
}
public void setId(int id) {
    this.id = id;
}
public void setId_type(String id_type) {
    id_type = id_type.toUpperCase();
    switch (id_type) {
        case "EMPLOYEE_ID":
            this.id_type = ID_TYPE.EMPLOYEE_ID;
            break;
        case "SOCIAL_SECURITY":
            this.id_type = ID_TYPE.SOCIAL_SECURITY;
            break;
        case "DRIVERS_LICENSE":
            this.id_type = ID_TYPE.DRIVERS_LICENSE;
            break;
        case "AADHAR":
            this.id_type = ID_TYPE.AADHAR;
            break;
        case "PAN":
            this.id_type = ID_TYPE.PAN;
            break;
        case "PASSPORT":
            this.id_type = ID_TYPE.PASSPORT;
            break;
        default:
            System.out.println("Invalid ID Type");
            break;
    }
}

//getters
public String getAddress() {
    return address;
}
public int getCompany_id() {
    return company_id;
}
public String getCompany_name() {
    return company_name;
}
public String getContact() {
    return contact;
}
public int getId() {
    return id;
}
public ID_TYPE getId_type() {
    return id_type;
}
public String getName() {
    return name;
}

}