public class Main {
    public static void main(String[] args) {

        Hotel h = new Hotel();

        // Rooms
        h.addRoom(new Room(2000, 10, 101, Type.DOUBLE));

        // Customer
        Customer c1 = new Customer(1);
        c1.setName("John");
        c1.setContact("999999999");
        c1.setAddress("Manipal");
        c1.setId(1234);
        c1.setId_type("AADHAR");

        h.addCustomer(c1);

        // Company
        Company comp = new Company("Infosys", 1, 10);
        comp.addEmployees(101, "Alice");
        comp.addEmployees(102, "Bob");
        h.addCompany(comp);

        // Booking
        h.createBooking(1, "John", 101, 3, 2, false, 0);
        h.checkoutBooking(1);
    }
}