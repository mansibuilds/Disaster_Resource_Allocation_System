public class Affectedarea {
    public String areaName;
    public String disastertype;
    public int population;
    public int severity;
    public int foodRequired;
    public int waterRequired;
    public int medicinesRequired;
    public int rescueTeamsRequired;

    public Affectedarea(String areaName, String disastertype,
            int population, int severity, int foodRequired,
            int waterRequired, int medicinesRequired,
            int rescueTeamsRequired) {

        this.areaName = areaName;
        this.disastertype = disastertype;
        this.population = population;
        this.severity = severity;
        this.foodRequired = foodRequired;
        this.waterRequired = waterRequired;
        this.medicinesRequired = medicinesRequired;
        this.rescueTeamsRequired = rescueTeamsRequired;
    }

    public int calculatePriority() {
        return population * severity;
    }
}
