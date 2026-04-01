package cz.muni.fi.pb162.betcore.models.bets.betOffer;

import cz.muni.fi.pb162.betcore.models.Event;
import cz.muni.fi.pb162.betcore.models.bets.betTypes.PlacementBet.PlacementBet;

/**
 *
 * @author Sevastian Slavov
 */

// generate the bets for a given event
public class PlacementBetOffer extends BetOffer{

        public PlacementBetOffer(Event event){
            super(event);
        }
}
