package com.esliceu.streams.exercises;

import com.esliceu.streams.domain.Movie;
import com.esliceu.streams.service.InMemoryMovieService;
import com.esliceu.streams.service.MovieService;

import java.util.Arrays;
import java.util.List;


record Exercici1Result(String name, int nMovies){
}

public class Exercise1 {
	private static final MovieService movieService = InMemoryMovieService.getInstance();

	public static void main(String[] args) {
		// Find the number of movies of each director
        List<Exercici1Result> result = movieService.findAllDirectors().stream()
                .map(director -> {
                    List<Movie> movies = movieService
                            .findAllMoviesByDirectorId(director.getId())
                            .stream().toList();
                    return new Exercici1Result(director.getName(), movies.size());
                })
                .toList();
        System.out.println(result);
	}
}
