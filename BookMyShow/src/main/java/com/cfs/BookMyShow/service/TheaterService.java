package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.dto.TheaterRequest;
import com.cfs.BookMyShow.entity.City;
import com.cfs.BookMyShow.entity.Screen;
import com.cfs.BookMyShow.entity.Theater;
import com.cfs.BookMyShow.repository.CityRepository;
import com.cfs.BookMyShow.repository.ScreenRepository;
import com.cfs.BookMyShow.repository.TheaterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TheaterService {

    private final TheaterRepository theaterRepository;
    private final ScreenRepository screenRepository;
    private final CityService cityService;

    public Theater addTheater(TheaterRequest request) {
        City city = cityService.getCityById(request.getCityId());
        Theater theater = Theater.builder()
                .name(request.getName())
                .address((request.getAddress()))
                .city(city)
                .build();
        return theaterRepository.save(theater);
    }

    public List<Theater> getALlTheaters(){
        return theaterRepository.findAll();
    }
    public Theater getTheaterById(Long id){
        return theaterRepository.findById(id)
                .orElseThrow(()->new RuntimeException("theater is not found with id:"+id));
    }


    public List<Theater> getTheaterByCityId(Long cityId){
        return theaterRepository.findByCityId(cityId);
    }
    // update theater
    @Transactional
    public Theater updateTheater(Long id , TheaterRequest request){
        Theater theater = getTheaterById(id);

        City city = cityService.getCityById(request.getCityId());
        theater.setName(request.getName());
        theater.setAddress(request.getAddress());
        theater.setCity(city);
        return theaterRepository.save(theater);
    }
    // delete theater
    @Transactional
    public void deleteTheater(Long id){
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Theater with this id is not found" + id));
        List<Screen> existingScreens = screenRepository.findByTheaterId(id);
        if (!existingScreens.isEmpty()){
            throw new RuntimeException("Cannot delete theater with id " + id +
                    " because it has " + existingScreens.size() + " existing screen(s)");
        }
        theaterRepository.delete(theater);
    }

}
