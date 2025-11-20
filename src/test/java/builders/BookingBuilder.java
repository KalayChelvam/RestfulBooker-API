package builders;

import pojo.BookingDatesRequest;
import pojo.CreateBookingRequest;

public class BookingBuilder {
	
	public static CreateBookingRequest createBooking(String firstname, String lastname, int totalprice, boolean depositpaid, String checkin, String checkout, String additionalneeds) {
		
		CreateBookingRequest cb = new CreateBookingRequest();
		
		cb.setFirstname(firstname);
		cb.setLastname(lastname);
		cb.setTotalprice(totalprice);
		cb.setDepositpaid(depositpaid);
		
		BookingDatesRequest dr = new BookingDatesRequest();
		dr.setCheckin(checkin);
		dr.setCheckout(checkout);
		cb.setBookingdates(dr);
		
		cb.setAdditionalneeds(additionalneeds);
		
		return cb;
	}

}
