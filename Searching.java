public class Searching {

    public static int linearSearch(
            Candidate[] candidates,
            int count,
            int targetId) {

        for (int i = 0; i < count; i++) {

            if (candidates[i].getId() == targetId) {
                return i;
            }
        }

        return -1;
    }
}