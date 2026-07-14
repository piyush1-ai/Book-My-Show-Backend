package com.cfs.BookMyShow.Controller;

import com.cfs.BookMyShow.dto.TheaterRequest;
import com.cfs.BookMyShow.entity.Theater;
import com.cfs.BookMyShow.service.TheaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
@RequiredArgsConstructor
public class TheaterController {
    private final TheaterService theaterService;

    // post addTheater
    @PostMapping
    public ResponseEntity<Theater> addTheater( @RequestBody TheaterRequest request){
        return ResponseEntity.ok(theaterService.addTheater(request));
    }

    @GetMapping
    public ResponseEntity<List<Theater>> getAllTheater(){
        return ResponseEntity.ok(theaterService.getALlTheaters());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Theater> getTheaterById(@PathVariable Long id){
        return ResponseEntity.ok(theaterService.getTheaterById(id));
    }
    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<Theater>> getTheaterByCity(@PathVariable Long cityId){
        return ResponseEntity.ok(theaterService.getTheaterByCityId(cityId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Theater> updateTheater( @PathVariable Long id , @RequestBody TheaterRequest request){
        return ResponseEntity.ok(theaterService.updateTheater(id,request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTheater(@PathVariable Long id){
        theaterService.deleteTheater(id);
        return ResponseEntity.ok("Theater deleted successfully");
    }
    // recheck put and delete

}
