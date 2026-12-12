import Types.Settings;

public class ProcessSettings {

    String filename;

    public ProcessSettings(String nameoffile) {
        this.filename = nameoffile;
    }

    public Settings returnValues() {
        // future update
        return new Settings(1, 100, 3, 10);
    }

}
