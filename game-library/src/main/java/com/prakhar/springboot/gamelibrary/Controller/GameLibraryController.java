package com.prakhar.springboot.gamelibrary.Controller;

import com.prakhar.springboot.gamelibrary.Entity.GameLibrary;
import com.prakhar.springboot.gamelibrary.Service.GameLibraryService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GameLibraryController {
  @Autowired private GameLibraryService gameLibraryService;

  @PostMapping("/gamelibrary")
  public GameLibrary saveGameLibrary(@RequestBody GameLibrary gameLibrary) {
    return gameLibraryService.saveGameLibrary(gameLibrary);
  }

  @GetMapping("/gamelibrary")
  public List<GameLibrary> fetchGameLibraryList() {
    return gameLibraryService.fetchGameLibrary();
  }

  @GetMapping("/gamelibrary/title/{title}")
  public GameLibrary fetchGameLibraryByTitle(@PathVariable("title") String title) {
    return gameLibraryService.fetchGameLibraryByTitle(title);
  }

  @GetMapping("/gamelibrary/developer/{developer}")
  public GameLibrary fetchGameLibraryByDeveloper(@PathVariable("developer") String developer) {
    return gameLibraryService.fetchGameLibraryByDeveloper(developer);
  }

  @GetMapping("/gamelibrary/genre/{genre}")
  public GameLibrary fetchGameLibraryByGenre(@PathVariable("genre") String genre) {
    return gameLibraryService.fetchGameLibraryByGenre(genre);
  }

  @GetMapping("/gamelibrary/platform/{platform}")
  public GameLibrary fetchGameLibraryByPlatform(@PathVariable("platform") String platform) {
    return gameLibraryService.fetchGameLibraryByPlatform(platform);
  }

  @PutMapping("/gamelibrary/{id}")
  public GameLibrary updateGameLibrary(
      @PathVariable("id") Long id, @RequestBody GameLibrary gameLibrary) {
    return updateGameLibrary(id, gameLibrary);
  }

  @DeleteMapping("/gamelibrary/{id}")
  public GameLibrary deleteGameLibraryById(@PathVariable("id") Long id) {
    gameLibraryService.deleteGameLibraryById(id);
    return null;
  }
}
