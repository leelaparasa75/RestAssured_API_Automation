package tests.pojos;

public class BookingResponse {

    private CustomerDetails booking;
    private int bookingid;

    public BookingResponse(CustomerDetails booking,int bookingid){
        this.bookingid=bookingid;
        this.booking=booking;
    }
    public BookingResponse(){

    }
    public int getBookingid(){
        return bookingid;

    }

    public void setBookingid(int bookingid) {
        this.bookingid = bookingid;
    }

    public CustomerDetails getbooking() {
        return booking;
    }

    public void setbooking(CustomerDetails booking) {
        this.booking = booking;
    }
}
