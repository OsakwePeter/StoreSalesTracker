/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author payaf
 */


public class Department {
    public double[][] sales;

    public Department() {
        sales = new double[4][3]; // 4 departments, 3 months
    }

    public void populateArray() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter sales data for each department (up to 4) over 3 months:");

        for (int i = 0; i < sales.length; i++) {
            System.out.print("Enter sales for Department " + (i + 1) + "? (y/n): ");
            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("y")) {
                for (int j = 0; j < 3; j++) {
                    System.out.print("Month " + (j + 1) + ": ");
                    sales[i][j] = input.nextDouble();
                }
                input.nextLine(); // clear buffer
            } else {
                for (int j = 0; j < 3; j++) {
                    sales[i][j] = -1; // use -1 to indicate no data
                }
            }
        }
    }

    public double[] calculateAvgSalesPerMonth() {
        double[] avg = new double[3];

        for (int month = 0; month < 3; month++) {
            double total = 0;
            int count = 0;

            for (int dept = 0; dept < 4; dept++) {
                if (sales[dept][month] >= 0) {
                    total += sales[dept][month];
                    count++;
                }
            }

            avg[month] = (count > 0) ? total / count : 0;
        }

        return avg;
    }

    public double[] calculateAvgSalesPerDepart() {
        double[] avg = new double[4];

        for (int dept = 0; dept < 4; dept++) {
            double total = 0;
            int count = 0;

            for (int month = 0; month < 3; month++) {
                if (sales[dept][month] >= 0) {
                    total += sales[dept][month];
                    count++;
                }
            }

            avg[dept] = (count > 0) ? total / count : 0;
        }

        return avg;
    }

    public int determineHighestMonthlySales(int month) {
        int highestDept = -1;
        double highestSale = -1;

        for (int dept = 0; dept < 4; dept++) {
            if (sales[dept][month - 1] > highestSale) {
                highestSale = sales[dept][month - 1];
                highestDept = dept + 1; // 1-based
            }
        }

        return highestDept;
    }

    public int determineHighestDepartSales(int dept) {
        int highestMonth = -1;
        double highestSale = -1;

        for (int month = 0; month < 3; month++) {
            if (sales[dept - 1][month] > highestSale) {
                highestSale = sales[dept - 1][month];
                highestMonth = month + 1; // 1-based
            }
        }

        return highestMonth;
    }
}

