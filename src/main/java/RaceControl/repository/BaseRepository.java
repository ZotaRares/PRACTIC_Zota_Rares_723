package RaceControl.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

public abstract class BaseRepository {

    private final ObjectMapper mapper = new ObjectMapper();

    protected <T> List<T> loadList(String fileName, TypeReference<List<T>> type)
            throws Exception {

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream(fileName);

        if (is == null) {
            throw new RuntimeException("Resource not found: " + fileName);
        }

        return mapper.readValue(is, type);
    }
}

