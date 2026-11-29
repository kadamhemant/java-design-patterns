package dp.behavioral.templatemethod;

/** AFTER: comma-separated files with a header row. Supplies one step and one hook. */
public class CsvImporter extends DataImporter {

    @Override
    protected String[] parse(String line) {
        return line.split(",");
    }

    @Override
    protected boolean hasHeader() {
        return true;
    }
}
