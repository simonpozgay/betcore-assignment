package cz.muni.fi.pb162.betcore.service;

import cz.muni.fi.pb162.betcore.model.event.Event;

public interface SportsManagerService {
    void AddEvent(Event event);
    void EditEvent(Event event);
    void DeleteEvent(Event event);
    void GetAllEvents();
}
