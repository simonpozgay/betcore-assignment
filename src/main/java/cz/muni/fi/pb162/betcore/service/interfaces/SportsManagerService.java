package cz.muni.fi.pb162.betcore.service.interfaces;

import cz.muni.fi.pb162.betcore.model.event.Event;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public interface SportsManagerService {
    String JSON_PATH = "src/main/resources/data/events.json";
    void AddEvent(Event event) throws IOException;
    void EditEvent(Event event) throws IOException;
    void DeleteEvent(Event event) throws IOException;
    List<Event> GetAllEvents() throws FileNotFoundException;
    Event GetEventByName(String eventName) throws FileNotFoundException;
}
