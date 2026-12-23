package org.example.etablissementservice.utils.files;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public interface EleveFileParser {
    boolean supported(String fileName);
    List<LineImport> read(InputStream content) throws IOException;
}
