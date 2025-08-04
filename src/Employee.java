public class Employee {

    String name;
    int age;
    String city;
    float joiningPercentage;
    char performanceGrade;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public float getJoiningPercentage() {
        return joiningPercentage;
    }

    public void setJoiningPercentage(float joiningPercentage) {
        this.joiningPercentage = joiningPercentage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getPerformanceGrade() {
        return performanceGrade;
    }

    public void setPerformanceGrade(float joiningPercentage) {
        if(joiningPercentage>90)
        {
            this.performanceGrade = 'A';
        } else if (joiningPercentage>=75 && joiningPercentage<90)
        {
            this.performanceGrade ='B';
        }
        else if (joiningPercentage>=60 && joiningPercentage<74)
        {
            this.performanceGrade ='C';
        }
        else {
            this.performanceGrade ='D';
        }
    }

    public void displayInformation()
    {
        System.out.println("Employee: "+name+"| Age: "+age+"| City: "+city);
        System.out.println("Joining Percentage: "+joiningPercentage);
        System.out.println("Performance Grade: "+performanceGrade);

        switch(performanceGrade) {
            case 'A':
                System.out.println("HR Feedback: Star Performer");
                 break;
            case 'B':
                System.out.println("HR Feedback: Strong Start");
                break;
            case 'C':
                System.out.println("HR Feedback: Satisfactory");
                break;
            default:
                System.out.println("HR Feedback: Needs Mentorship");
                break;
        }
//        HR Feedback: Strong Start
    }


}
