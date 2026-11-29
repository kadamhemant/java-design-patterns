package dp.behavioral.templatemethod;

/** AFTER: pipe-separated files. Overrides the format hook too, to show hooks are optional. */
public class PipeImporter extends DataImporter {

    @Override
    protected String[] parse(String line) {
        return line.split("\\|");
    }

    @Override
    protected String format(String[] fields) {
        return fields[0].strip().toUpperCase() + " => " + fields[1].strip();
    }
}
