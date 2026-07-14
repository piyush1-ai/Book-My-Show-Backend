package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.entity.Movie;
import com.cfs.BookMyShow.entity.Show;
import com.cfs.BookMyShow.entity.Theater;
import com.cfs.BookMyShow.repository.MovieRepository;
import com.cfs.BookMyShow.repository.ShowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;

    public Movie addMovie(Movie movie){
        return movieRepository.save(movie);
    }
    public List<Movie> getAllMovies(){
        return movieRepository.findAll();
    }
    public Movie getMovieById(Long id){
        return movieRepository.findById(id)
                .orElseThrow(()->new RuntimeException("movie is not found with this id:"+id));
    }
    public List<Movie> searchByTitle(String title){
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Movie> getByGenre(String genre){
        return movieRepository.findByGenre(genre);
    }

    public List<Movie> getByLanguage(String language){
        return movieRepository.findByLanguage(language);
    }

    // update movie
    public Movie updateMovie(Long id , Movie updatedMovie){
        Movie movie = getMovieById(id);
        movie.setGenre(updatedMovie.getGenre());
        movie.setDescription(updatedMovie.getDescription());
        movie.setLanguage(updatedMovie.getLanguage());
        movie.setDurationMinutes(updatedMovie.getDurationMinutes());
        movie.setPosterUrl(updatedMovie.getPosterUrl());
        movie.setReleaseDate(updatedMovie.getReleaseDate());
        movie.setTitle(updatedMovie.getTitle());
        movie.setRating(updatedMovie.getRating());

         return movieRepository.save(movie);
    }
    // delete movie
    public void deleteMovie(Long id){
        Movie movie = getMovieById(id);
        List<Show> existingShows = showRepository.findByMovieId(id);
        if (!existingShows.isEmpty()){
            throw new RuntimeException("Cannot delete movie with id " + id +
                    " because it has " + existingShows.size() + " existing show(s)");
        }
        movieRepository.delete(movie);
    }


}
