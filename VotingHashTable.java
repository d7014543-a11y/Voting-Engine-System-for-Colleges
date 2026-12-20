public class VotingHashTable {

    private int[] ids;
    private boolean[] occupied;

    public VotingHashTable(int capacity) {
        ids = new int[capacity];
        occupied = new boolean[capacity];
    }

    private int hash(int id) {
        return Math.floorMod(id, ids.length);
    }

    public boolean contains(int id) {

        int index = hash(id);
        int start = index;

        while (occupied[index]) {

            if (ids[index] == id) {
                return true;
            }

            index = (index + 1) % ids.length;

            if (index == start) {
                break;
            }
        }

        return false;
    }

    public boolean add(int id) {

        if (contains(id)) {
            return false;
        }

        int index = hash(id);
        int start = index;

        while (occupied[index]) {

            index = (index + 1) % ids.length;

            if (index == start) {
                return false;
            }
        }

        ids[index] = id;
        occupied[index] = true;

        return true;
    }
}