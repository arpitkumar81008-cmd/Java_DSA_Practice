/**
 * LeetCode #1603 — Design Parking System
 * Link: https://leetcode.com/problems/design-parking-system/
 * Solved: 2026-12-27
 */
public class LC1603_DesignParkingSystem_2026_12_27 {

    /**
     * Iteration 1 (Switch-case with separate capacity & current counters):
     * Benchmark: 8 ms (Beats 87.92%) | 46.17 MB (Beats 93.42%)
     * Note: Fixed original `static` fields to instance fields so multiple parking lots don't overwrite each other.
     */
    static class ParkingSystemV1 {
        private int big;
        private int medium;
        private int small;
        private int bigCurrent = 0;
        private int mediumCurrent = 0;
        private int smallCurrent = 0;

        public ParkingSystemV1(int big, int medium, int small) {
            this.big = big;
            this.medium = medium;
            this.small = small;
        }

        public boolean addCar(int carType) {
            switch (carType) {
                case 1:
                    if (big > bigCurrent) {
                        bigCurrent++;
                        return true;
                    }
                    break;
                case 2:
                    if (medium > mediumCurrent) {
                        mediumCurrent++;
                        return true;
                    }
                    break;
                case 3:
                    if (small > smallCurrent) {
                        smallCurrent++;
                        return true;
                    }
                    break;
            }
            return false;
        }
    }

    /**
     * Iteration 2 (Final — Encapsulated int[] slot array + post-decrement one-liner):
     * Time: O(1) | Space: O(1) | Benchmark: 7 ms (Beats 100.00%) | 46.26 MB (Beats 87.85%)
     */
    static class ParkingSystem {
        private int[] space;

        public ParkingSystem(int big, int medium, int small) {
            space = new int[]{0, big, medium, small};
        }

        public boolean addCar(int carType) {
            return (space[carType]--) > 0;
        }
    }

    public static void main(String[] args) {
        ParkingSystem ps = new ParkingSystem(1, 1, 0);
        System.out.println("addCar(1) -> " + ps.addCar(1)); // Expected: true
        System.out.println("addCar(2) -> " + ps.addCar(2)); // Expected: true
        System.out.println("addCar(3) -> " + ps.addCar(3)); // Expected: false
        System.out.println("addCar(1) -> " + ps.addCar(1)); // Expected: false
    }
}
