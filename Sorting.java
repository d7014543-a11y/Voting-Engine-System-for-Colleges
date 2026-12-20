public class Sorting {

    public static void mergeSort(Candidate[] a) {

        if (a == null || a.length <= 1) {
            return;
        }

        Candidate[] temp = new Candidate[a.length];

        mergeSort(a, temp, 0, a.length - 1);
    }

    private static void mergeSort(
            Candidate[] a,
            Candidate[] temp,
            int left,
            int right) {

        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(a, temp, left, mid);
        mergeSort(a, temp, mid + 1, right);

        merge(a, temp, left, mid, right);
    }

    private static void merge(
            Candidate[] a,
            Candidate[] temp,
            int left,
            int mid,
            int right) {

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {

            if (a[i].getVotes() >= a[j].getVotes()) {
                temp[k++] = a[i++];
            }
            else {
                temp[k++] = a[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = a[i++];
        }

        while (j <= right) {
            temp[k++] = a[j++];
        }

        for (int x = left; x <= right; x++) {
            a[x] = temp[x];
        }
    }
}