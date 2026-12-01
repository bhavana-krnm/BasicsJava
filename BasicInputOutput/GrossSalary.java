package BasicInputOutput;

class GrossSalary{
    public static void main(String[] args) {
        double ctc=600000;
        double HRAper=20;
        double DAper=10;
        double monthlySalary=ctc/12;
        double HRA=(monthlySalary*HRAper)/100;
        double DA=(monthlySalary*DAper)/100;
        double grossSalary=monthlySalary+HRA+DA;
        System.out.println("Gross Salary="+grossSalary);
    }
}