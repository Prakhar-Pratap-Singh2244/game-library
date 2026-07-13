package com.prakhar.springboot.gamelibrary.Service;

import com.prakhar.springboot.gamelibrary.Entity.GameLibrary;
import java.util.List;

public interface GameLibraryService {

  GameLibrary saveGameLibrary(GameLibrary gameLibrary);

  List<GameLibrary> fetchGameLibrary();

  GameLibrary fetchGameLibraryByTitle(String title);

  GameLibrary fetchGameLibraryByDeveloper(String developer);

  void deleteGameLibraryById(Long id);

  GameLibrary fetchGameLibraryByGenre(String genre);

  GameLibrary fetchGameLibraryByPlatform(String platform);

  GameLibrary updateGameLibrary(Long id, GameLibrary gameLibrary);
}
