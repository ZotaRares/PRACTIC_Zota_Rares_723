package RaceControl.repository;
import java.util.List;
import RaceControl.model.Fahrer;
import com.fasterxml.jackson.core.type.TypeReference;

public class FahrerRepo extends BaseRepository{
    public List<Fahrer> findAll() throws Exception {
        return loadList("drivers.json", new TypeReference<List<Fahrer>>() {});
    }
}
