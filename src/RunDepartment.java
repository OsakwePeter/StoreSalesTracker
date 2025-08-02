/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author payaf
 */
public class RunDepartment {
    public static void main(String[] args) {
        Department dep = new Department();
        dep.populateArray();

        System.out.println("\n--- Average Sales per Department ---");
        double[] deptAverages = dep.calculateAvgSalesPerDepart();
        for (int i = 0; i < deptAverages.length; i++) {
            if (deptAverages[i] > 0) {
                System.out.println("Department " + (i + 1) + ": " + deptAverages[i]);
            }
        }

        System.out.println("\n--- Average Sales per Month ---");
        double[] monthAverages = dep.calculateAvgSalesPerMonth();
        for (int i = 0; i < monthAverages.length; i++) {
            System.out.println("Month " + (i + 1) + ": " + monthAverages[i]);
        }

        System.out.println("\n--- Highest Sales per Department ---");
        for (int i = 1; i <= 4; i++) {
            boolean hasData = deptAverages[i - 1] > 0;
            if (hasData) {
                int bestMonth = dep.determineHighestDepartSales(i);
                System.out.println("Department " + i + " highest in Month " + bestMonth);
            }
        }

        System.out.println("\n--- Highest Sales per Month ---");
        for (int i = 1; i <= 3; i++) {
            int topDept = dep.determineHighestMonthlySales(i);
            System.out.println("Month " + i + " highest sales by Department " + topDept);
        }
    }
}
