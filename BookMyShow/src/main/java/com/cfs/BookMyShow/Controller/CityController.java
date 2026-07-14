package com.cfs.BookMyShow.Controller;

import com.cfs.BookMyShow.entity.City;
import com.cfs.BookMyShow.entity.Theater;
import com.cfs.BookMyShow.repository.TheaterRepository;
import com.cfs.BookMyShow.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
@RequiredArgsConstructor
public class CityController {
    private  final CityService cityService;
    private final TheaterRepository theaterRepository;
    @PostMapping
    public ResponseEntity<City> addCity(@RequestBody City city){
        return ResponseEntity.ok(cityService.addCity(city));
    }
    @GetMapping
    public ResponseEntity<List<City>> getAllCities(){
        return ResponseEntity.ok(cityService.getAllCities());
    }

    @GetMapping("{id}")
    public ResponseEntity<City> getCityById(@PathVariable Long id){
        return ResponseEntity.ok(cityService.getCityById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<City> updateCity(@PathVariable Long id ,@RequestBody City city){
        return ResponseEntity.ok(cityService.updateCity(id,city));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCity(@PathVariable Long id){
        cityService.deleteCity(id);
        List<Theater> existingTheaters = theaterRepository.findByCityId(id);
        if (!existingTheaters.isEmpty()){
            throw new RuntimeException("Cannot delete city with id " + id +
                    " because it has " + existingTheaters.size() + " existing theater(s)");
        }

        return ResponseEntity.ok("City deleted successfully");
    }
}
