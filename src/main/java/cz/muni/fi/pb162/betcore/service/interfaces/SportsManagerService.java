package cz.muni.fi.pb162.betcore.service.interfaces;

import cz.muni.fi.pb162.betcore.model.event.Event;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

/**
 * Service for managing the lifecycle of sporting events, including persistence.
 *
 * @author Šimon Požgay
 */
public interface SportsManagerService {
    String JSON_PATH = "src/main/resources/data/events.json";

    /**
     * Persists a new event to storage.
     *
     * @param event the event to add
     * @throws IOException if writing to storage fails
     */
    void addEvent(Event event) throws IOException;

    /**
     * Updates an existing event in storage.
     *
     * @param event the event to update (matched by name)
     * @throws IOException if writing to storage fails
     */
    void editEvent(Event event) throws IOException;

    /**
     * Removes an event from storage.
     *
     * @param event the event to delete
     * @throws IOException if writing to storage fails
     */
    void deleteEvent(Event event) throws IOException;

    /**
     * Returns all events currently in storage.
     *
     * @return list of all events
     * @throws FileNotFoundException if the storage file cannot be found
     */
    List<Event> getAllEvents() throws FileNotFoundException;

    /**
     * Returns the event with the given name, or {@code null} if not found.
     *
     * @param eventName the name to search for
     * @return matching event, or {@code null}
     * @throws FileNotFoundException if the storage file cannot be found
     */
    Event getEventByName(String eventName) throws FileNotFoundException;
}
