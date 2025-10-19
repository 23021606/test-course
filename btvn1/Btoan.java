import java.util.*;
import java.io.*;

public class Btoan {
    
    public double calculateShippingCost(double weight, int destination) {                
        if (weight < 0.1 || weight > 10) {
            throw new IllegalArgumentException("0.1 <= x <= 10");
        }
        if (destination < 1 || destination > 1000) {
            throw new IllegalArgumentException("1 <= y <= 1000");
        }
        
        if (weight < 1) {
            // [0.1, 1) 
            if (destination <= 30) {
                return 10;  
            } else if (destination <= 100) {
                return 20;  
            } else {
                return 30; 
            }
        } else if (weight < 5) {
            // [1, 5) 
            if (destination <= 30) {
                return 25;  
            } else if (destination <= 100) {
                return 35;  
            } else {
                return 45; 
            }
        } else {
            // [5, 10] 
            if (destination <= 30) {
                return 40;  
            } else if (destination <= 100) {
                return 50;  
            } else {
                return 60;  
            }
        }
    }
    
    public void runTestCases(List<TestCase> testCases) {
        System.out.println("Weight (kg) | Destination (km) | Expected | Actual | Status");
        System.out.println("=" .repeat(60));
        
        int passed = 0;
        int failed = 0;
        
        for (int i = 0; i < testCases.size(); i++) {
            TestCase tc = testCases.get(i);
            try {
                double actual = calculateShippingCost(tc.weight, tc.destination);
                boolean testPassed = Math.abs(actual - tc.expectedCost) < 0.01;
                
                String status = testPassed ? "PASS" : "FAIL";
                if (testPassed) {
                    passed++;
                } else {
                    failed++;
                }
                
                System.out.printf("T%02d: %.1f kg | %4d km | %8.0f | %6.0f | %s%n",
                    i + 1, tc.weight, tc.destination, tc.expectedCost, actual, status);
                    
            } catch (Exception e) {
                failed++;
                System.out.printf("T%02d: %.1f kg | %4d km | %8.0f | ERROR: %s%n",
                    i + 1, tc.weight, tc.destination, tc.expectedCost, e.getMessage());
            }
        }
        
        System.out.println("=" .repeat(60));
        System.out.printf("RESULTS: %d PASSED, %d FAILED%n", passed, failed);
        System.out.printf("SUCCESS RATE: %.1f%%%n", 100.0 * passed / testCases.size());
    }
    
    /**
     * Test case data structure
     */
    static class TestCase {
        double weight;
        int destination;
        double expectedCost;
        
        TestCase(double weight, int destination, double expectedCost) {
            this.weight = weight;
            this.destination = destination;
            this.expectedCost = expectedCost;
        }
    }
    
    public static void main(String[] args) {
        Btoan calculator = new Btoan();

        List<TestCase> testCases_singleBoundaries = Arrays.asList(
            new TestCase(5, 1000, 60),
            new TestCase(5, 999, 60),
            new TestCase(5, 500, 60),
            new TestCase(5, 2, 40),
            new TestCase(5, 1, 40),
            new TestCase(10, 500, 60),
            new TestCase(9.9, 500, 60),
            new TestCase(5, 500, 60),
            new TestCase(0.2, 500, 30),
            new TestCase(0.1, 500, 30)
        );

        List<TestCase> testCases_multipleBoundaries = Arrays.asList(
            new TestCase(5, 1000, 60),
            new TestCase(5, 999, 60),
            new TestCase(5, 500, 60),
            new TestCase(5, 2, 40),
            new TestCase(5, 1, 40),
            new TestCase(10, 500, 60),
            new TestCase(9.9, 500, 60),
            new TestCase(10, 1, 40),
            new TestCase(0.2, 500, 30),
            new TestCase(0.1, 500, 30),
            new TestCase(9.9, 1000, 60),
            new TestCase(9.9, 999, 60),
            new TestCase(9.9, 2, 40),
            new TestCase(9.9, 1, 40),
            new TestCase(0.2, 1000, 30),
            new TestCase(0.2, 999, 30),
            new TestCase(0.2, 2, 10),
            new TestCase(0.2, 1, 10),
            new TestCase(0.1, 1000, 30),
            new TestCase(0.1, 999, 30),
            new TestCase(0.1, 2, 10),
            new TestCase(0.1, 1, 10),
            new TestCase(10, 1000, 60),
            new TestCase(10, 999, 60),
            new TestCase(10, 2, 40)
        );
        
        List<TestCase> testCases_decisionTable = Arrays.asList(
            new TestCase(0.5, 15, 10),
            new TestCase(0.5, 65, 20),
            new TestCase(0.5, 550, 30),
            new TestCase(2.0, 15, 25),
            new TestCase(2.0, 65, 35),
            new TestCase(2.0, 550, 45),
            new TestCase(7.5, 15, 40),
            new TestCase(7.5, 65, 50),
            new TestCase(7.5, 550, 60)
        );
        System.out.println("Single Boundary");
        calculator.runTestCases(testCases_singleBoundaries);
        System.out.println("Multiple Boundaries");
        calculator.runTestCases(testCases_multipleBoundaries);
        System.out.println("Decision Table");
        calculator.runTestCases(testCases_decisionTable);


        List<TestCase> testCases_C2_paths = Arrays.asList(
            new TestCase(0.05,  10,  Double.NaN), // P1: weight < 0.1 -> throw
            new TestCase(11.0,  10,  Double.NaN), // P2: weight > 10 -> throw
            new TestCase(2.0,   0,   Double.NaN), // P3: dest < 1 -> throw
            new TestCase(2.0,   1001,Double.NaN), // P4: dest > 1000 -> throw

            new TestCase(0.5,   10,  10.0), // P5: 0.1≤w<1, dest≤30 -> 10
            new TestCase(0.5,   50,  20.0), // P6: 0.1≤w<1, 31..100 -> 20
            new TestCase(0.5,   150, 30.0), // P7: 0.1≤w<1, >100 -> 30

            new TestCase(2.5,   10,  25.0), // P8: 1≤w<5, dest≤30 -> 25
            new TestCase(2.5,   50,  35.0), // P9: 1≤w<5, 31..100 -> 35
            new TestCase(2.5,   150, 45.0), // P10: 1≤w<5, >100 -> 45

            new TestCase(5.0,   10,  40.0), // P11: 5≤w≤10, dest≤30 -> 40
            new TestCase(9.9,   50,  50.0), // P12: 5≤w≤10, 31..100 -> 50
            new TestCase(10.0,  500, 60.0)  // P13: 5≤w≤10, >100 -> 60
        );
        calculator.runTestCases(testCases_C2_paths);

        List<TestCase> testCases_all_use_coverage = Arrays.asList(
            new TestCase(0,  30,  Double.NaN), 
            new TestCase(0.8,  30,  10), 
            new TestCase(2.0,   20,   25), 
            new TestCase(1.0,   0,Double.NaN), 
            new TestCase(0.8,   30,  10.0),
            new TestCase(0.8,   50,  20.0), 
            new TestCase(2.0,   20,  25.0), 
            new TestCase(2.0,   90,  35.0), 
            new TestCase(6.0,   20, 40.0), 
            new TestCase(6.0,   50,  50.0)
        );
        calculator.runTestCases(testCases_all_use_coverage);
    }
}
