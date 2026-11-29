package dp.behavioral.templatemethod;

import java.util.function.Function;

/**
 * Modern Java twist: when only one step varies, pass it in as a lambda instead of
 * subclassing. The skeleton still lives in {@link DataImporter}; the variable step is
 * a {@link Function}. (This leans toward Strategy: composition instead of inheritance.)
 */
public class LambdaImporter extends DataImporter {

    private final Function<String, String[]> parser;

    public LambdaImporter(Function<String, String[]> parser) {
        this.parser = parser;
    }

    @Override
    protected String[] parse(String line) {
        return parser.apply(line);
    }
}
