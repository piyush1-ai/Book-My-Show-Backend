package com.cfs.BookMyShow.Controller;

import com.cfs.BookMyShow.dto.ScreenRequest;
import com.cfs.BookMyShow.entity.Screen;
import com.cfs.BookMyShow.service.ScreenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/screens")
@RequiredArgsConstructor
public class ScreenController {
    private final ScreenService screenService;
    // add screen
    @PostMapping
    public ResponseEntity<Screen> addScreen(@RequestBody ScreenRequest request){
        return ResponseEntity.ok(screenService.addScreen(request));
    }


    @GetMapping
    public ResponseEntity<List<Screen>> getAllScreens(){
        return ResponseEntity.ok(screenService.getALlScreen());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Screen> getScreenById(@PathVariable Long id){
        return ResponseEntity.ok(screenService.getScreenById(id));
    }
    @GetMapping("/theater/{theaterId}")
    public ResponseEntity<List<Screen>> getScreenByTheaterId(@PathVariable Long theaterId){
        return ResponseEntity.ok(screenService.getScreenByTheaterId(theaterId));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Screen> updateScreen(@PathVariable Long id , @RequestBody ScreenRequest request){
        return ResponseEntity.ok(screenService.updateScreen(id,request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteScreen(@PathVariable Long id){
        screenService.deleteScreen(id);
        return ResponseEntity.ok("Screen deleted successfully");
    }


}
