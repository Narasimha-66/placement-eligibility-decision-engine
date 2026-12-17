public class BacklogRule extends EligibilityRule{
    public String getRuleName(){
        return "Backlog";
    }
    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getBacklogs()<=job.getMaximumBacklogs();
    }
}