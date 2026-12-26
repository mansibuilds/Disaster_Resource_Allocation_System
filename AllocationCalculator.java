import java.util.ArrayList;
import java.util.Comparator;

public class AllocationCalculator {

    public static class Result {

        public Affectedarea area;

        public int foodAllocated, waterAllocated;
        public int medicinesAllocated, teamsAllocated;

        public int foodPending, waterPending;
        public int medicinesPending, teamsPending;

        public Result(Affectedarea area, Resource stock) {

            this.area = area;

            foodAllocated = Math.min(area.foodRequired, stock.food);
            waterAllocated = Math.min(area.waterRequired, stock.water);
            medicinesAllocated = Math.min(area.medicinesRequired, stock.medicines);
            teamsAllocated = Math.min(area.rescueTeamsRequired, stock.rescueTeams);

            foodPending = area.foodRequired - foodAllocated;
            waterPending = area.waterRequired - waterAllocated;
            medicinesPending = area.medicinesRequired - medicinesAllocated;
            teamsPending = area.rescueTeamsRequired - teamsAllocated;

            stock.food -= foodAllocated;
            stock.water -= waterAllocated;
            stock.medicines -= medicinesAllocated;
            stock.rescueTeams -= teamsAllocated;
        }
    }

    public static class Calculation {

        public ArrayList<Result> results = new ArrayList<>();
        public Resource remaining;

        public Calculation() {

            Resource original = DataStore.resource;

            remaining = new Resource(
                original.food,
                original.water,
                original.medicines,
                original.rescueTeams
            );

            ArrayList<Affectedarea> sorted =
                new ArrayList<>(DataStore.affectedAreas);

            sorted.sort(
                Comparator.comparingInt(
                    Affectedarea::calculatePriority
                ).reversed()
            );

            for (Affectedarea area : sorted) {
                results.add(new Result(area, remaining));
            }
        }
    }

    public static Calculation calculate() {

        if (DataStore.resource == null) {
            return null;
        }

        if (DataStore.affectedAreas.isEmpty()) {
            return null;
        }

        return new Calculation();
    }
}
