public class CircularTourProblem {
    // Returns the zero-based starting petrol pump index, or -1 if impossible.
    public static int findStartingPoint(int[] petrol, int[] distance) {
        if (petrol == null || distance == null ||
                petrol.length != distance.length) {
            throw new IllegalArgumentException("Arrays must have equal lengths");
        }

        int totalSurplus = 0;
        int currentSurplus = 0;
        int start = 0;

        for (int i = 0; i < petrol.length; i++) {
            int difference = petrol[i] - distance[i];
            totalSurplus += difference;
            currentSurplus += difference;

            if (currentSurplus < 0) {
                start = i + 1;
                currentSurplus = 0;
            }
        }

        return totalSurplus >= 0 && start < petrol.length ? start : -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};

        int answer = findStartingPoint(petrol, distance);
        if (answer == -1) {
            System.out.println("Circular tour is not possible");
        } else {
            System.out.println("Starting pump index: " + answer);
        }
    }
}
