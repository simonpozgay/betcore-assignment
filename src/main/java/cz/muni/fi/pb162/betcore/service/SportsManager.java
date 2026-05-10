package cz.muni.fi.pb162.betcore.service;

import cz.muni.fi.pb162.betcore.model.event.Event;

import java.util.List;
import com.google.gson.Gson;

public class SportsManager implements SportsManagerService {

    private final Gson gson;

    public SportsManager() {
        gson = new Gson();
    }

    @Override
    public void AddEvent(Event event) {
        List<Event> eventsFromJson = gson.f
    }

    @Override
    public void EditEvent(Event event) {

    }

    @Override
    public void DeleteEvent(Event event) {

    }

    @Override
    public void GetAllEvents() {

    }
}
