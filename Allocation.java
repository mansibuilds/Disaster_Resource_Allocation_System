public class Allocation {

    Affectedarea area;
    Resource resource;

    public Allocation(Affectedarea area, Resource resource) {
        this.area = area;
        this.resource = resource;
    }

    public int allocateFood() {
        return Math.min(area.foodRequired, resource.food);
    }

    public int allocatewater() {
        return Math.min(area.waterRequired, resource.water);
    }

    public int allocatemedicines() {
        return Math.min(area.medicinesRequired, resource.medicines);
    }

    public int allocateRescueTeams() {
        return Math.min(area.rescueTeamsRequired, resource.rescueTeams);
    }

    public int pendingFood() {
        return area.foodRequired - allocateFood();
    }

    public int pendingWater() {
        return area.waterRequired - allocatewater();
    }

    public int pendingMedicines() {
        return area.medicinesRequired - allocatemedicines();
    }

    public int pendingRescueTeams() {
        return area.rescueTeamsRequired - allocateRescueTeams();
    }

    public void updateresource() {

        int food = allocateFood();
        int water = allocatewater();
        int medicines = allocatemedicines();
        int teams = allocateRescueTeams();

        resource.food -= food;
        resource.water -= water;
        resource.medicines -= medicines;
        resource.rescueTeams -= teams;
    }
}
