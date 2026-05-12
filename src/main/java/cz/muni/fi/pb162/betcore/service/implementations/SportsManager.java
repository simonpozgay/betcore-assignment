package cz.muni.fi.pb162.betcore.service.implementations;

import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import cz.muni.fi.pb162.betcore.model.event.Event;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import cz.muni.fi.pb162.betcore.service.interfaces.SportsManagerService;
import cz.muni.fi.pb162.betcore.util.adapters.EventAdapter;

/**
 * Implements {@link SportsManagerService} with JSON file-based persistence.
 *
 * @author Šimon Požgay
 */
public class SportsManager implements SportsManagerService {

    private final Gson gson;

    public SportsManager() {
        gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(Event.class, new EventAdapter())
                .create();
    }

    @Override
    public void addEvent(Event event) throws IOException {
        List<Event> eventsFromJson = loadJsonEvents();
        if (!eventsFromJson.contains(event)) {
            eventsFromJson.add(event);
        }
        saveJsonEvents(eventsFromJson);
    }

    @Override
    public void editEvent(Event event) throws IOException {
        List<Event> eventsFromJson = loadJsonEvents();
        eventsFromJson.replaceAll(
                currentEvent -> currentEvent.equals(event) ?
                                       event : currentEvent
        );
        saveJsonEvents(eventsFromJson);
    }

    @Override
    public void deleteEvent(Event event) throws IOException {
        List<Event> eventsFromJson = loadJsonEvents();
        eventsFromJson.remove(event);
        saveJsonEvents(eventsFromJson);
    }

    @Override
    public List<Event> getAllEvents() throws FileNotFoundException {
        return loadJsonEvents();
    }

    @Override
    public Event getEventByName(String eventName) throws FileNotFoundException {
        List<Event> eventsFromJson = loadJsonEvents();
        for (Event event : eventsFromJson) {
            if (event.getName().equals(eventName)) {
                return event;
            }
        }
        return null;
    }

    private List<Event> loadJsonEvents() throws FileNotFoundException {
        File jsonStorage = new File(JSON_PATH);
        if (!jsonStorage.exists()) {
            return new ArrayList<>();
        }
        try (Reader reader = new FileReader(jsonStorage)) {
            List<Event> eventsFromJson = gson.fromJson(reader,
                    new TypeToken<List<Event>>() {}.getType());
            return eventsFromJson == null ? new ArrayList<>() : eventsFromJson;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void saveJsonEvents(List<Event> events) throws IOException {
        File jsonStorage = new File(JSON_PATH);
        jsonStorage.getParentFile().mkdirs();
        jsonStorage.createNewFile();

        try (Writer writer = new FileWriter(jsonStorage)) {
            gson.toJson(events,
                    new TypeToken<List<Event>>() {}.getType(),
                    writer);
        }
    }
}
