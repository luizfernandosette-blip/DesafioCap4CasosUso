package com.devsuperior.movieflix.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.movieflix.dto.GenreDTO;
import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Transactional(readOnly = true)
    public MovieDetailsDTO findById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        return toMovieDetailsDTO(movie);
    }

    @Transactional(readOnly = true)
    public Page<MovieCardDTO> findByGenre(Long genreId, Pageable pageable) {
        Page<Movie> page = movieRepository.findByGenre(genreId, pageable);
        return page.map(this::toMovieCardDTO);
    }

    private MovieCardDTO toMovieCardDTO(Movie movie) {
        MovieCardDTO dto = new MovieCardDTO();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setSubTitle(movie.getSubTitle());
        dto.setYear(movie.getYear());
        dto.setImgUrl(movie.getImgUrl());
        return dto;
    }

    private MovieDetailsDTO toMovieDetailsDTO(Movie movie) {
        MovieDetailsDTO dto = new MovieDetailsDTO();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setSubTitle(movie.getSubTitle());
        dto.setYear(movie.getYear());
        dto.setImgUrl(movie.getImgUrl());
        dto.setSynopsis(movie.getSynopsis());
        
        GenreDTO genreDTO = new GenreDTO();
        genreDTO.setId(movie.getGenre().getId());
        genreDTO.setName(movie.getGenre().getName());
        dto.setGenre(genreDTO);
        
        return dto;
    }
}
