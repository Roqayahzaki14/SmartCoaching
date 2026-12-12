 
package smartcoaching.logic;

/**
 *
 * @author roqayahzaki
 */
public class PlanItem {
    public final Exercise exercise;
    public final int sets, reps;
    public PlanItem(Exercise exercise, int sets, int reps) {
        this.exercise = exercise; this.sets = sets; this.reps = reps;
    }
}
