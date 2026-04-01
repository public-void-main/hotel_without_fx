import java.util.*;
import java.util.ArrayList;

public class Booking{
    Room r;
    Customer customer;
    Company company;
    ArrayList<Amenities> amenitiesUsed = new ArrayList<>();
    private int bookingId;
    private int room_no;
    private int pred_days;
    private String cu_name;
    private boolean is_company;
    private int no_guests;
    private static int billCounter = 1000;


    Booking(int bookingId,String cu_name,int room_no, int pred_days,int no_guests,boolean is_company,Room r){
        this.bookingId=bookingId;
        this.cu_name = cu_name;
        this.room_no = room_no;
        this.pred_days = pred_days;
        this.is_company = is_company;
        this.r = r;
        this.no_guests= no_guests;
        //amenitiesUsed = new ArrayList<>(); 
    }
    public void check_in(){
        try {
            if(r.available){
                r.check_guests_in();
                r.addGuests(no_guests);
                r.pred_days=pred_days;
                r.calcDays();
            }else{
                System.out.println("Room already Occupied");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    
    public void addAmenity(String name, int qty, double price, double discount){
    Amenities a = new Amenities(name, qty, price, discount);
    amenitiesUsed.add(a);
    r.addAmenities(name, qty, price, discount);
    }

    public int getBookingId(){
        return bookingId;
    }
    public void check_out(){
       if(!r.available){
        r.check_guests_out();
        generateBill();
        System.out.println("Bill Generated.");
    }
    }
    private void generateBill(){
    //if(amenitiesUsed == null)
    //amenitiesUsed = new ArrayList<>();
    double price = r.getFinalPrice();
    int days = r.getDays();
    double room_cost = price * days;

    double amenities_cost = 0;

    StringBuilder amenityDetails = new StringBuilder();

    for (Amenities a : amenitiesUsed) {
        amenities_cost += a.getFinalPrice();
        amenityDetails.append(
            a.getName() + "  ->  " + a.getFinalPrice() + "\n"
        );
    }

    double total = room_cost + amenities_cost;

    if (is_company && company != null) {
        double discount = total * (company.getDiscount() / 100.0);
        total -= discount;
    }
    int billNo = billCounter++;
    String bill =
            "----------------------------------------\n" +
            "              HOTEL BILL\n" +
            "----------------------------------------\n" +
            "Booking ID : " + bookingId + "\n" +
            "Customer   : " + cu_name + "\n" +
            "Room No    : " + room_no + "\n" +
            "Check In   : " + r.getCheck_in() + " " + r.getCheckin_time() + "\n" +
            "Check Out  : " + r.getCheck_out() + " " + r.getCheckout_time() + "\n" +
            "Days Stayed: " + days + "\n\n" +

            "Room Charge:\n" +
            "    Price per day : " + price + "\n" +
            "    Days          : " + days + "\n" +
            "    Room Total    : " + room_cost + "\n\n" +

            "Amenities:\n" +
            amenityDetails + "\n" +

            "Amenities Total : " + amenities_cost + "\n\n" +
            "----------------------------------------\n" +
            "TOTAL AMOUNT : " + total + "\n" +
            "----------------------------------------\n";
            String fileName = "Bill_" +billNo+"_"+ bookingId + "_" + room_no + ".txt";
            BillGenerator.writeBill(fileName, bill);
        }
}