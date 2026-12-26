import java.util.ArrayList;

public class DataStore {

    public static final ArrayList<Affectedarea> affectedAreas =
            new ArrayList<Affectedarea>();

    public static Resource resource = null;

    private DataStore() {
        // Prevent creating DataStore objects
    }
}