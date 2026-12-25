package tn.tunisiadive.booking.mapper;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;
import tn.tunisiadive.booking.dto.BookingDTO;
import tn.tunisiadive.booking.entities.Booking;

@Component
public class BookingMapper {
    public Booking toEntity(BookingDTO dto) {
        // Le service retrouvera le vrai plongeur et fixera la date et le statut.
        Booking booking = new Booking();
        booking.setSessionId(dto.getSessionId());
        return booking;
    }

    public BookingDTO toDTO(Booking booking) {
        BookingDTO dto = new BookingDTO();
        dto.setId(booking.getId());
        dto.setDiverId(booking.getDiver().getId());
        dto.setFullName(booking.getDiver().getFullName());
        dto.setSessionId(booking.getSessionId());
        dto.setStatus(booking.getStatus());
        dto.setCreatedAt(booking.getCreatedAt());
        return dto;
    }

    public List<BookingDTO> toDTOList(List<Booking> bookings) {
        List<BookingDTO> result = new ArrayList<>();
        for (Booking booking : bookings) {
            result.add(toDTO(booking));
        }
        return result;
    }
}
