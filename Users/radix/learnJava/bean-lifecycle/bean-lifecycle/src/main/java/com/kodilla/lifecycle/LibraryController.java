package com.kodilla.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController {

    private final ApplicationContext context;

    // Wstrzyknięcie kontekstu aplikacji przez konstruktor.
    public LibraryController(ApplicationContext context) {
        this.context = context;
    }

    @GetMapping("/library")
    public String getLibrary() {

        // Pobranie beana z kontenera Spring.
        LibraryManager manager =
                context.getBean(LibraryManager.class);

        return "LibraryManager: " + manager;
    }
}