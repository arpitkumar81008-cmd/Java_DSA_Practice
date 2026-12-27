/**
 * LeetCode #1603 — Design Parking System
 * Link: https://leetcode.com/problems/design-parking-system/
 * Time Complexity: O(1) per addCar call | Space Complexity: O(1)
 * Benchmark: 7 ms (Beats 100.00%) | 46.26 MB (Beats 87.85%)
 * Solved: 2026-12-27
 */
public class LC1603_DesignParkingSystem_2026_12_27 {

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
        ParkingSystem parkingSystem = new ParkingSystem(1, 1, 0);
        System.out.println("addCar(1) -> " + parkingSystem.addCar(1)); // Expected: true
        System.out.println("addCar(2) -> " + parkingSystem.addCar(2)); // Expected: true
        System.out.println("addCar(3) -> " + parkingSystem.addCar(3)); // Expected: false
        System.out.println("addCar(1) -> " + parkingSystem.addCar(1)); // Expected: false
    }
}
