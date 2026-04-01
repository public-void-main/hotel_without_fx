import java.util.ArrayList;

public class Hotel {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Customer> customers = new ArrayList<>();
    ArrayList<Company> companies = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    // Add entities
    public void addRoom(Room r) {
        rooms.add(r);
    }

    public void addCustomer(Customer c) {
    customers.add(c);
    Customer.CustomerFile.saveCustomer(c);
}

    public void addCompany(Company c) {
        companies.add(c);
    }

    // Find methods
    public Room findRoom(int roomNo) {
        for (Room r : rooms) {
            if (r.getRoomNo() == roomNo)
                return r;
        }
        return null;
    }

    public Customer findCustomer(String name) {
        for (Customer c : customers) {
            if (c.getName().equals(name))
                return c;
        }
        return null;
    }
    public void addAmenityToBooking(int bookingId,
        String name, int qty,
        double price, double discount){

        Booking b = findBooking(bookingId);

        if(b != null){
            b.addAmenity(name, qty, price, discount);
        } else {
            System.out.println("Booking not found");
        }
    }
    public Company findCompany(int companyId) {
        for (Company c : companies) {
            if (c.c_id == companyId)
                return c;
        }
        return null;
    }

    public Booking findBooking(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId)
                return b;
        }
        return null;
    }

    // Create booking
    public void createBooking(int bookingId, String customerName,
                              int roomNo, int predDays,
                              int guests, boolean isCompany, int companyId) {

        Room r = findRoom(roomNo);

        if (r == null) {
            System.out.println("Room not found");
            return;
        }

        if (!r.available) {
            System.out.println("Room already occupied");
            return;
        }

        Customer cust = findCustomer(customerName);
        Company comp = null;

        if (isCompany) {
            comp = findCompany(companyId);
        }

        Booking b = new Booking(bookingId, customerName, roomNo,
                                predDays, guests, isCompany, r);

        b.customer = cust;
        b.company = comp;

        bookings.add(b);

        b.check_in();

        System.out.println("Booking created successfully.");
    }

    // Checkout booking
    public void checkoutBooking(int bookingId) {
        Booking b = findBooking(bookingId);

        if (b != null) {
            b.check_out();
        } else {
            System.out.println("Booking not found");
        }
    }

    // Show room status
    public void showRooms() {
        for (Room r : rooms) {
            if (r.available)
                System.out.println("Room " + r.getRoomNo() + " : Available");
            else
                System.out.println("Room " + r.getRoomNo() + " : Occupied");
        }
    }
}