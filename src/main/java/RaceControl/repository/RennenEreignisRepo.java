package RaceControl.repository;
import RaceControl.model.RennenEreignis;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.List;


public class RennenEreignisRepo extends BaseRepository {
    public List<RennenEreignis> findAll() throws Exception {
        return loadList("events.json", new TypeReference<List<RennenEreignis>>() {});
    }
}
