package dp.behavioral.templatemethod;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Modifier;
import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateMethodTest {

    @Test
    void csvImporterSkipsHeaderAndInvalidRows() {
        List<String> rows = new CsvImporter().importFrom("name,city\nAda, London\nbroken\nLin,Beijing");
        assertEquals(List.of("Ada -> London", "Lin -> Beijing"), rows);
    }

    @Test
    void pipeImporterUsesTheSameSkeletonWithDifferentSteps() {
        List<String> rows = new PipeImporter().importFrom("ada|London\n\nbroken\nlin|Beijing");
        assertEquals(List.of("ADA => London", "LIN => Beijing"), rows);
    }

    @Test
    void lambdaImporterFillsTheVariableStep() {
        assertEquals(List.of("a -> b"), new LambdaImporter(l -> l.split(";")).importFrom("a;b"));
    }

    @Test
    void theTemplateMethodItselfCannotBeOverridden() throws Exception {
        int mods = DataImporter.class.getMethod("importFrom", String.class).getModifiers();
        assertEquals(true, Modifier.isFinal(mods));
        assertThrows(NoSuchMethodException.class, () -> CsvImporter.class.getDeclaredMethod("importFrom", String.class));
    }
}
