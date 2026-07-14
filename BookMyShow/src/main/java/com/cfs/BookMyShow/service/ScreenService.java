package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.dto.ScreenRequest;
import com.cfs.BookMyShow.entity.Screen;
import com.cfs.BookMyShow.entity.Show;
import com.cfs.BookMyShow.entity.Theater;
import com.cfs.BookMyShow.repository.ScreenRepository;
import com.cfs.BookMyShow.repository.ShowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final TheaterService theaterService;
    private final ShowRepository showRepository;

    // H.W addScreen
    public Screen addScreen(ScreenRequest request){
        Theater theater = theaterService.getTheaterById(request.getTheaterId());
        if (theater == null) {
            throw new RuntimeException("Theater not found with id: " + request.getTheaterId());
        }

        if (request.getTotalSeats() <= 0) {
            throw new RuntimeException("Total seats must be greater than zero");
        }

        Screen screen = Screen.builder()
                .name(request.getName())
                .theater(theater)
                .totalSeats(request.getTotalSeats())
                .build();
        return screenRepository.save(screen);

    }

    public List<Screen> getALlScreen(){
        return screenRepository.findAll();
    }

    public Screen getScreenById(Long id){
        return screenRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Screen is not found with id: "+id));
    }

    public List<Screen> getScreenByTheaterId(Long TheaterId){
        return screenRepository.findByTheaterId(TheaterId);
    }

    // update screen
    @Transactional
    public Screen updateScreen(Long id , ScreenRequest request){
        Screen screen = getScreenById(id);
        Theater theater = theaterService.getTheaterById(request.getTheaterId());
        screen.setName(request.getName());
        screen.setTheater(theater);
        screen.setTotalSeats(request.getTotalSeats());
        if (request.getTotalSeats() <= 0) {
            throw new RuntimeException("Total seats must be greater than zero");
        }
        return screenRepository.save(screen);
    }
    // delete screen
    @Transactional
    public void deleteScreen(Long id){
        Screen screen = getScreenById(id);
        List<Show> existingShows = showRepository.findByScreenId(id);
        if (!existingShows.isEmpty()){
            throw new RuntimeException("Cannot delete screen with id " + id +
                    " because it has " + existingShows.size() + " existing show(s)");
        }
        screenRepository.delete(screen);
    }
}
