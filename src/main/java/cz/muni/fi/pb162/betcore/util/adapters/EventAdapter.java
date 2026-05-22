package cz.muni.fi.pb162.betcore.util.adapters;

import com.google.gson.*;
import cz.muni.fi.pb162.betcore.model.event.Event;
import cz.muni.fi.pb162.betcore.model.event.GroupTournament;
import cz.muni.fi.pb162.betcore.model.event.Match;
import cz.muni.fi.pb162.betcore.model.event.Race;
import cz.muni.fi.pb162.betcore.model.participant.Participant;

import java.lang.reflect.Type;

/**
 * Gson adapter for serialization and deserialization of {@link Event} subtypes.
 *
 * @author Šimon Požgay
 */
public class EventAdapter implements JsonSerializer<Event>,
        JsonDeserializer<Event> {
    private final Gson gson;

    public EventAdapter() {
        gson = new GsonBuilder()
                .registerTypeAdapter(Participant.class, new ParticipantAdapter())
                .create();
    }

    @Override
    public Event deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject obj = jsonElement.getAsJsonObject();
        String eventType = obj.get("type").getAsString();
        return switch (eventType) {
            case "Match" -> gson.fromJson(obj, Match.class);
            case "Race" -> gson.fromJson(obj, Race.class);
            case "GroupTournament" -> gson.fromJson(obj, GroupTournament.class);
            default -> throw new JsonParseException("Unknown event type: " + eventType);
        };
    }

    @Override
    public JsonElement serialize(Event event, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject obj = gson.toJsonTree(event, event.getClass()).getAsJsonObject();
        obj.addProperty("type", event.getClass().getSimpleName());
        return obj;
    }
}
