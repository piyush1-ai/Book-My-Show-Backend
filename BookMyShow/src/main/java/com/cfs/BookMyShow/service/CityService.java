package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.entity.City;
import com.cfs.BookMyShow.repository.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {
    private  final CityRepository cityRepository;

    public City addCity(City city){
        return cityRepository.save(city);
    }
    public List<City> getAllCities(){
        return cityRepository.findAll();
    }
    public City getCityById(Long id){
        return cityRepository.findById(id)
                .orElseThrow(()->new RuntimeException("City not found with id:"+id));
    }

    // update city
    @Transactional
    public City updateCity(Long id, City updatedCity){
        City city = getCityById(id);
        city.setName(updatedCity.getName());
        city.setState(updatedCity.getState());
        return cityRepository.save(city);
    }
    @Transactional
    public void deleteCity(Long id){
        City city = getCityById(id);   // reuses your existing method, throws your own RuntimeException if not found
        cityRepository.delete(city);
    }

}
