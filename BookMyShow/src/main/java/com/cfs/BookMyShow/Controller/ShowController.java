package com.cfs.BookMyShow.Controller;

import com.cfs.BookMyShow.dto.ShowRequest;
import com.cfs.BookMyShow.entity.Show;
import com.cfs.BookMyShow.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
@RequiredArgsConstructor
public class ShowController {
    private final ShowService showService;

    @PostMapping
    public ResponseEntity<Show> addShows(@RequestBody ShowRequest request){
        return ResponseEntity.ok(showService.addShow(request));
    }

    @GetMapping
    public ResponseEntity<List<Show>> getAllShows(){
        return  ResponseEntity.ok(showService.getALlShow());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Show> getShowById(@PathVariable Long id){
        return  ResponseEntity.ok(showService.getShowById(id));
    }
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<Show>> getShowByMovieId(@PathVariable Long movieId){
        return  ResponseEntity.ok(showService.getShowByMovieId(movieId));
    }

    @GetMapping("/movie/{movieId}/date")
    public ResponseEntity<List<Show>> getShowByMovieAndDate(@PathVariable Long movieId , @RequestParam  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
        return ResponseEntity.ok(showService.getShowByMovieIdAndDate(movieId,date));
    }

    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<Show>> getShowByScreen( @PathVariable Long screenId){
        return ResponseEntity.ok(showService.getShowByScreen(screenId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Show> updateShow(@PathVariable Long id , @RequestBody ShowRequest request){
        return ResponseEntity.ok(showService.updateShow(id,request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteShow(@PathVariable Long id){
        showService.deleteShow(id);
        return ResponseEntity.ok("Show deleted successfully ");
    }

}
