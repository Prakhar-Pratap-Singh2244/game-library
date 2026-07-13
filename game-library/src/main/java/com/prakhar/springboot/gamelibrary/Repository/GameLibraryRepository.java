package com.prakhar.springboot.gamelibrary.Repository;

import com.prakhar.springboot.gamelibrary.Entity.GameLibrary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameLibraryRepository extends JpaRepository<GameLibrary, Long> {
  public GameLibrary findByTitle(String title);
  public GameLibrary findByDeveloper(String developer);
  public GameLibrary findByGenre(String genre);
  public GameLibrary findByPlatform(String platform);
}
