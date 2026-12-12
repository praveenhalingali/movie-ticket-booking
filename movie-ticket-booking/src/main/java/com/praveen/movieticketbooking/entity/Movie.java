package com.praveen.movieticketbooking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="movies")
public class Movie {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String description, genre, language, imageUrl;
 private Integer duration;
 private LocalDate releaseDate;
 public Movie() {}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getGenre(){return genre;} public void setGenre(String v){genre=v;}
 public String getLanguage(){return language;} public void setLanguage(String v){language=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
 public Integer getDuration(){return duration;} public void setDuration(Integer v){duration=v;}
 public LocalDate getReleaseDate(){return releaseDate;} public void setReleaseDate(LocalDate v){releaseDate=v;}
}
