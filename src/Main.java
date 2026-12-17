import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String name=sc.next();
        double percentage=sc.nextDouble();
        int backlogs=sc.nextInt();
        int graduationYear=sc.nextInt();

        Candidate candidate=new Candidate(name, percentage, backlogs, graduationYear);

        Job job=new Job("Infosys", "Java Developer",65.0,0,2026);

        //boolean percentagePass=candidate.getPercentage()>=job.getMinimumPercentage();
//        boolean backlogPass=candidate.getBacklogs()<=job.getMaximumBacklogs();
          //boolean yearPass=candidate.getGraduationYear()==job.getRequiredGraduationYear();

        System.err.println("================================");
        System.err.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("================================");
        System.err.println("");
        
        System.out.println("Candidate: "+candidate.getName());
        System.out.println("Company: "+job.getCompany());
        System.out.println("Role: "+job.getRole());
        System.out.println();
        EligibilityChecker e=new EligibilityChecker();
        boolean eligible =e.evaluate(candidate, job);

        System.out.println("Final Result:      "+(eligible?"ELIGIBLE":"NOT ELIGIBLE"));
        System.out.println("================================");
        

        sc.close();
    
    }
}