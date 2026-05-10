package cz.muni.fi.pb162.betcore.service;

import cz.muni.fi.pb162.betcore.model.event.Event;

import java.io.FileNotFoundException;
import java.util.List;

public interface SportsManagerService {
    String JSON_PATH = "src/main/resources/data/events.json";
    void addEvent(Event event);
    void editEvent(Event event);
    void deleteEvent(Event event);
    List<Event> getAllEvents();
}
