//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to HDFC Life!");
        Employee emp1 = new Employee();
        emp1.setAge(22);
        emp1.setName("Priya Mehra");
        emp1.setCity("Pune");
        emp1.setJoiningPercentage(86.7f);

        emp1.setPerformanceGrade(emp1.getJoiningPercentage());
        emp1.displayInformation();

        System.out.println("--- Prime Employee Codes ---");
        for(int i=2;i<=50;i++){
            boolean isPrime = true;

            for(int j=2;j<i;j++){
                if(i%j==0){
                    isPrime=false;
                    break;
                }
            }
            if (isPrime)
            {
                System.out.print(" "+i);
            }
        }
        System.out.println();

        System.out.println("--- Badge Pattern ---");
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=i;j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        float monthlyCTC = 58000.50f;
        int monthlyCTCI = (int) monthlyCTC;
        int annualCTC= monthlyCTCI;
        annualCTC += 10000;

//        Monthly CTC (float): 58000.50
//        Monthly CTC (int): 58000
//        Annual CTC (after bonus): 706000

        System.out.println("Monthly CTC(float): "+monthlyCTC);
        System.out.println("Monthly CTC(int): "+monthlyCTCI);
        System.out.println("Annual CTC (after bonus): "+annualCTC);

        }
    }
