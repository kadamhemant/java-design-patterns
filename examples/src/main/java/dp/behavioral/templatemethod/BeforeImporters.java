package dp.behavioral.templatemethod;

import java.util.ArrayList;
import java.util.List;

/**
 * BEFORE: the problem.
 *
 * Two importers share the same skeleton (split lines, skip blanks, parse, validate,
 * format) but each copy-pasted it. Only the parsing line differs. A bug fix or a new
 * step, such as "skip invalid rows", must be applied in every copy.
 */
public class BeforeImporters {

    public static class Csv {
        public List<String> importFrom(String raw) {
            List<String> rows = new ArrayList<>();
            String[] lines = raw.strip().split("\n");
            for (int i = 1; i < lines.length; i++) {          // skip header
                if (lines[i].isBlank()) continue;
                String[] f = lines[i].split(",");              // <-- the only real difference
                if (f.length < 2) continue;
                rows.add(f[0].strip() + " -> " + f[1].strip());
            }
            return rows;
        }
    }

    public static class Pipe {
        public List<String> importFrom(String raw) {
            List<String> rows = new ArrayList<>();
            for (String line : raw.strip().split("\n")) {
                if (line.isBlank()) continue;
                String[] f = line.split("\\|");                // <-- the only real difference
                if (f.length < 2) continue;
                rows.add(f[0].strip() + " -> " + f[1].strip());
            }
            return rows;
        }
    }
}
