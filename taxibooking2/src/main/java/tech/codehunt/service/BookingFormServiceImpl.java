package tech.codehunt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.codehunt.dao.BookingFormCurd;
import tech.codehunt.model.BookingForm;
@Service
public class BookingFormServiceImpl implements BookingFormService {
	private BookingFormCurd bookingFormCurd;

	@Autowired
	public void setBookingFormCurd(BookingFormCurd bookingFormCurd) {
		this.bookingFormCurd = bookingFormCurd;
	}

	@Override
	public BookingForm saveBookingFormService(BookingForm bookingForm) {
	    return bookingFormCurd.save(bookingForm);
		
	}

	@Override
	public List<BookingForm> readAllBookingsService() {
		// TODO Auto-generated method stub
		return bookingFormCurd.findAll();
	}

	@Override
	public void deleteBookingService(int id) {
		// TODO Auto-generated method stub
		bookingFormCurd.deleteById(id);
		
	}

}
