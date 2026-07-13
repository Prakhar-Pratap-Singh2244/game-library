package com.prakhar.springboot.gamelibrary.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class GameLibrary {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;
  private String title;
  private String developer;
  private String genre;
  private String platform;
  private int yearRelease;

  public GameLibrary() {}

  @Override
  public String toString() {
    return "GameLibrary{" +
        "id=" + id +
        ", title='" + title + '\'' +
        ", developer='" + developer + '\'' +
        ", genre='" + genre + '\'' +
        ", platform='" + platform + '\'' +
        ", yearRelease=" + yearRelease +
        '}';
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDeveloper() {
    return developer;
  }

  public void setDeveloper(String developer) {
    this.developer = developer;
  }

  public String getGenre() {
    return genre;
  }

  public void setGenre(String genre) {
    this.genre = genre;
  }

  public String getPlatform() {
    return platform;
  }

  public void setPlatform(String platform) {
    this.platform = platform;
  }

  public int getYearRelease() {
    return yearRelease;
  }

  public void setYearRelease(int yearRelease) {
    this.yearRelease = yearRelease;
  }
}
