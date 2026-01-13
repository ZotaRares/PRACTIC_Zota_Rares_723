package RaceControl.repository;

import RaceControl.model.Strafe;
import RaceControl.model.StrafeGrund;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.List;

public class StrafeRepo extends BaseRepository{
    public List<Strafe> findAll() throws Exception {
        return loadList("penalties.json", new TypeReference<List<Strafe>>() {});
    }
}

