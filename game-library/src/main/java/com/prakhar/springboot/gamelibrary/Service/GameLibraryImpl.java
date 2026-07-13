package com.prakhar.springboot.gamelibrary.Service;

import com.prakhar.springboot.gamelibrary.Entity.GameLibrary;
import com.prakhar.springboot.gamelibrary.Repository.GameLibraryRepository;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GameLibraryImpl implements GameLibraryService {

  @Autowired
  private GameLibraryRepository gameLibraryRepository;

  @Override
  public GameLibrary saveGameLibrary(GameLibrary gameLibrary) {
    return gameLibraryRepository.save(gameLibrary);
  }

  @Override
  public List<GameLibrary> fetchGameLibrary() {
    return gameLibraryRepository.findAll();
  }

  @Override
  public GameLibrary fetchGameLibraryByTitle(String title) {
    return gameLibraryRepository.findByTitle(title);
  }

  @Override
  public GameLibrary fetchGameLibraryByDeveloper(String developer) {
    return gameLibraryRepository.findByDeveloper(developer);
  }

  @Override
  public void deleteGameLibraryById(Long id) {
     gameLibraryRepository.deleteById(id);
  }

  @Override
  public GameLibrary fetchGameLibraryByGenre(String genre) {
    return gameLibraryRepository.findByGenre(genre);
  }

  @Override
  public GameLibrary fetchGameLibraryByPlatform(String platform) {
    return gameLibraryRepository.findByPlatform(platform);
  }

  @Override
  public GameLibrary updateGameLibrary(Long id, GameLibrary gameLibrary) {
GameLibrary gbDB = gameLibraryRepository.findById(id).get();
if (Objects.nonNull(gameLibrary.getTitle()) && !"".equalsIgnoreCase(gameLibrary.getTitle())) {
gbDB.setTitle(gameLibrary.getTitle());
}
    if (Objects.nonNull(gameLibrary.getGenre()) && !"".equalsIgnoreCase(gameLibrary.getGenre())) {
      gbDB.setGenre(gameLibrary.getGenre());
    }
    if (Objects.nonNull(gameLibrary.getDeveloper()) && !"".equalsIgnoreCase(gameLibrary.getDeveloper())) {
      gbDB.setDeveloper(gameLibrary.getDeveloper());
    }
    if (Objects.nonNull(gameLibrary.getPlatform()) && !"".equalsIgnoreCase(gameLibrary.getPlatform())) {
      gbDB.setPlatform(gameLibrary.getPlatform());
    }
    return gameLibraryRepository.save(gbDB);
  }


}
