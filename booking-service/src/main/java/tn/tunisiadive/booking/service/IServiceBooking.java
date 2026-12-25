package tn.tunisiadive.booking.service;

import java.util.List;
import tn.tunisiadive.booking.dto.BookingDTO;

public interface IServiceBooking {
    List<BookingDTO> getAll();
    BookingDTO getById(int id);
    BookingDTO add(BookingDTO dto);
}
