package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.dto.SeatRequest;
import com.cfs.BookMyShow.entity.Booking;
import com.cfs.BookMyShow.entity.Screen;
import com.cfs.BookMyShow.entity.Seat;
import com.cfs.BookMyShow.entity.Theater;
import com.cfs.BookMyShow.repository.BookingRepository;
import com.cfs.BookMyShow.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatService {
    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;
    private final ScreenService screenService;


    // add seat
    public Seat addSeat(SeatRequest request){
        Screen screen = screenService.getScreenById(request.getScreenId());

        Seat seat = Seat.builder()
                .seatNumber(request.getSeatNumber())
                .seatType(request.getSeatType())
                .row(request.getSeatRow())
                .column(request.getSeatColumn())
                .screen(screen)
                .build();
        return seatRepository.save(seat);
    }

    public List<Seat> getSeatsByScreen(Long screenId){
        return seatRepository.findByScreenId(screenId);
    }
    public Seat getSeatById(Long id){
        return seatRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Seat not found with id:"+id));
    }

    // update seat
    public Seat updateSeat(Long id , SeatRequest request){
        Seat seat = getSeatById(id);
        Screen screen = screenService.getScreenById(request.getScreenId());
        seat.setSeatType(request.getSeatType());
        seat.setSeatNumber(request.getSeatNumber());
        seat.setRow(request.getSeatRow());
        seat.setColumn(request.getSeatColumn());
        seat.setScreen(screen);

        return seatRepository.save(seat);
    }
    // delete seat

    public void deleteSeat(Long id){
        Seat seat = getSeatById(id);
        if (bookingRepository.existsConfirmedBookingForSeat(id)){
            throw new RuntimeException("Cannot delete seat with id " + id +
                    " because it has active bookings");
        }
        seatRepository.delete(seat);
    }

}
