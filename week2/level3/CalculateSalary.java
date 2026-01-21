/*
Create a program to find the bonus of 10 employees based on their years of service as well as the total bonus amount the 10-year-old company Zara has to pay as a bonus, along with the old and new salary.
Hint => 
Zara decides to give a bonus of 5% to employees whose year of service is more than 5 years or 2% if less than 5 years
Create a Method to determine the Salary and years of service and return the same. Use the Math.random() method to determine the 5-digit salary for each employee and also use the random method to determine the years of service. Define 2D Array to save the salary and years of service.
Write a Method to calculate the new salary and bonus based on the logic defined above and return the new 2D Array of the latest salary and bonus amount 
Write a Method to Calculate the sum of the Old Salary, the Sum of the New Salary, and the Total Bonus Amount and display it in a Tabular Format
*/



class CalculateSalary {

    public static int[][] calculateSalary(int[][] arr) {

        int[][] new_salary = new int[10][2];

        for (int i = 0; i < arr.length; i++) {

            int oldSalary = arr[i][0];
            int years = arr[i][1];
            int bonus;

            if (years > 5) {
                bonus = (int)(0.05 * oldSalary);
            } else {
                bonus = (int)(0.02 * oldSalary);
            }

            new_salary[i][0] = oldSalary + bonus; // new salary
            new_salary[i][1] = bonus;             // bonus
        }

        return new_salary;
    }


    public static void display(int[][] arr, int[][]new_salary){
        System.out.println("Old    New   Bonus");
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i][0] + "    " + new_salary[i][0] + "    " + new_salary[i][1]);
        }
    }

    public static void main(String[] args){
        int[][] arr = new int [10][2];

        for (int i = 0; i < arr.length; i++){
            arr[i][0] = (int)(Math.random() * (99999 - 10000 + 1)) + 10000;
            arr[i][1] = (int)(Math.random() * (30 - 0 + 1)) + 0;
        }

        int[][] new_salary = calculateSalary(arr);

        display(arr, new_salary);


    }
}