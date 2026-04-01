import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;


enum Type {
    DOUBLE(3), SUITE(4), SINGLE(2);//max accomodation
    private int max;
    Type(int max){
        this.max=max;
    }
    public int get(){
        return max;
    }
}

public class Room {
    private int guests; private int days; int pred_days;
    private LocalDate check_in = null;private LocalTime checkin_time = null;
    private LocalDate check_out = null;private LocalTime checkout_time = null;
    private static int total_occupancies=0;
    boolean available=true;
    private Type roomType;
    int roomNo;
    private ArrayList<Amenities> amenities = new ArrayList<>();
    int a_count = 0;

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    DateTimeFormatter formatime = DateTimeFormatter.ISO_TIME;

    private double price, discount, finalPrice;
    Room(double p, double d, int roomNo, Type roomType){
        this.price = p;
        this.discount = d;
        this.roomNo = roomNo;
        this.roomType = roomType;
    }

    public void check_guests_in(){
        check_in = LocalDate.now();//.format(formatter);
        checkin_time = LocalTime.now();//.format(formatime);
        total_occupancies++;
        available=false;
        
    }
    public void check_guests_out(){
        check_out = LocalDate.now();//.format(formatter);
        checkout_time = LocalTime.now();//.format(formatime);
        calcDays();
        available=true;
        guests=0;
        amenities.clear();
    }
    protected void calcDays(){
        if(check_in != null && check_out == null)
        check_out = check_in.plusDays(pred_days);
        days = (int) ChronoUnit.DAYS.between(check_in, check_out);
        if (days ==0) days=1;
    }
    public void addGuests(int guest){
        if(guest+guests > 0 && guests+guest <= roomType.get())
            this.guests = this.guests + guest;
        else
            System.out.println("Illegal number of guests\n guests shoulb between 0 and 3(double), 4(suite), 2(single)");
    }
    public void addAmenities(String name, int qty, double price, double discount){
        amenities.add(new Amenities(name, qty, price, discount));
    }

    public ArrayList<Amenities> getAmenities(){
        return amenities;
    }
    public LocalTime getCheckin_time() {
        return checkin_time;
    }
    public LocalTime getCheckout_time() {
        return checkout_time;
    }
    public LocalDate getCheck_in() {
        return check_in;
    }
    public LocalDate getCheck_out() {
        return check_out;
    }
    public int getDays() {
        return days;
    }
    public int getRoomNo() {
        return roomNo;
    }
    public double getFinalPrice() {
        finalPrice = price - (price*(discount*0.01));
        return finalPrice;
    }
    
}
