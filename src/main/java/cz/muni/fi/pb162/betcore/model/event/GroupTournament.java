package cz.muni.fi.pb162.betcore.model.event;

import cz.muni.fi.pb162.betcore.model.participant.Participant;
import cz.muni.fi.pb162.betcore.util.ScoringFormat;

import java.util.*;


/**
 * A round-robin tournament where every participant plays against every other.
 * Final standings are determined by accumulated scores from all matches.
 *
 * @author Šimon Požgay
 */
public class GroupTournament extends Event {
    private final Set<Match> allMatches;
    private final ScoringFormat scoringFormat;

    public GroupTournament(String name, List<Participant> participants, boolean allowsDraw, ScoringFormat scoringFormat) {
        super(name, participants);
        this.scoringFormat = scoringFormat;
        allMatches = new HashSet<Match>();
        generateAllMatches(allowsDraw);
    }

    //assumes there are no home/away matches -> just one match for the 2 teams playing against each other
    private void generateAllMatches(boolean allowsDraw) {
        List<Participant> allParticipants = getParticipants();

        for (int participant1Index = 0; participant1Index < allParticipants.size(); ++participant1Index) {
            for (int participant2Index = participant1Index + 1; participant2Index < allParticipants.size(); ++participant2Index) {
                Match matchToAdd = new Match(allParticipants.get(participant1Index),
                                             allParticipants.get(participant2Index),
                                             allowsDraw, scoringFormat);
                allMatches.add(matchToAdd);
            }
        }
    }

    public Set<Match> getAllMatches() {
        return Collections.unmodifiableSet(allMatches);
    }

    public void getResults() {
        for (Match match : allMatches) {
            match.getResults();
        }
        participants.sort(Comparator.naturalOrder());
        setStatus(EventStatus.FINISHED);
    }
}
