package cz.muni.fi.pb162.betcore.util.adapters;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import cz.muni.fi.pb162.betcore.model.participant.Individual;
import cz.muni.fi.pb162.betcore.model.participant.Participant;
import cz.muni.fi.pb162.betcore.model.participant.Team;

import java.lang.reflect.Type;

/**
 * Gson adapter for serialization and deserialization of {@link Participant} subtypes.
 *
 * @author Šimon Požgay
 */
public class ParticipantAdapter implements JsonSerializer<Participant>, JsonDeserializer<Participant> {
    private final Gson gson;

    public ParticipantAdapter() {
        gson = new Gson();
    }

    @Override
    public JsonElement serialize(Participant participant, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject obj = gson.toJsonTree(participant, participant.getClass()).getAsJsonObject();
        obj.addProperty("type", participant.getClass().getSimpleName());
        return obj;
    }

    @Override
    public Participant deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject obj = jsonElement.getAsJsonObject();
        String participantType = obj.get("type").getAsString();
        return switch (participantType) {
            case "Individual" -> gson.fromJson(obj, Individual.class);
            case "Team" -> gson.fromJson(obj, Team.class);
            default -> throw new JsonParseException("Unknown participant type: " + participantType);
        };
    }
}
