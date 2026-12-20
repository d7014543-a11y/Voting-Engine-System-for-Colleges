
public class VotingManager {

    private StudentLinkedList students =
            new StudentLinkedList();

    private Candidate[] candidates =
            new Candidate[100];

    private int candidateCount = 0;

    private CandidateBST candidateTree =
            new CandidateBST();

    private VotingHashTable votedStudents =
            new VotingHashTable(503);

    private VotingQueue requestQueue =
            new VotingQueue(200);

    private ActivityStack activities =
            new ActivityStack(100);


    // Add Student
    public boolean addStudent(Student student) {

        if (!students.add(student)) {
            System.out.println("Student ID already exists.");
            return false;
        }

        activities.push("Added student ID " + student.getId());

        System.out.println("Student added successfully.");

        return true;
    }


    // Add Candidate
    public boolean addCandidate(Candidate candidate) {

        if (candidateCount == candidates.length) {
            System.out.println("Candidate capacity is full.");
            return false;
        }

        int index = Searching.linearSearch(
                candidates,
                candidateCount,
                candidate.getId()
        );

        if (index != -1) {
            System.out.println("Candidate ID already exists.");
            return false;
        }

        candidates[candidateCount++] = candidate;

        candidateTree.insert(candidate);

        activities.push("Added candidate ID " + candidate.getId());

        System.out.println("Candidate added successfully.");

        return true;
    }


    // Find Student
    public Student findStudent(int id) {
        return students.find(id);
    }


    // Display Students
    public void displayStudents() {
        students.display();
    }


    // Display Candidates
    public void displayCandidates() {
        candidateTree.displayInOrder();
    }


    // Search Candidate using Linear Search
    public void searchCandidate(int id) {

        int index = Searching.linearSearch(
                candidates,
                candidateCount,
                id
        );

        if (index == -1) {
            System.out.println("Candidate not found.");
        }
        else {
            System.out.println(
                    "Candidate found: " + candidates[index]
            );
        }
    }


    // Cast Vote
    public boolean castVote(int studentId, int candidateId) {

        Student student = students.find(studentId);

        if (student == null) {
            System.out.println("Student is not registered.");
            return false;
        }

        if (votedStudents.contains(studentId)) {
            System.out.println("This student has already voted.");
            return false;
        }

        int candidateIndex = Searching.linearSearch(
                candidates,
                candidateCount,
                candidateId
        );

        if (candidateIndex == -1) {
            System.out.println("Invalid candidate ID.");
            return false;
        }

        if (!requestQueue.enqueue(studentId)) {
            System.out.println("Voting request queue is full.");
            return false;
        }

        int approvedId = requestQueue.dequeue();

        if (approvedId != studentId ||
                !votedStudents.add(studentId)) {

            System.out.println("Unable to process vote.");
            return false;
        }

        candidates[candidateIndex].addVote();

        activities.push(
                "Student " + studentId +
                        " voted for candidate " + candidateId
        );

        System.out.println(
                "Vote submitted successfully. Thank you, "
                        + student.getName() + "!"
        );

        return true;
    }


    // Display Election Results using Merge Sort
    public void showResults() {

        if (candidateCount == 0) {
            System.out.println("No candidates available.");
            return;
        }

        Candidate[] result = new Candidate[candidateCount];

        int totalVotes = 0;

        for (int i = 0; i < candidateCount; i++) {
            result[i] = candidates[i];
            totalVotes += candidates[i].getVotes();
        }

        if (totalVotes == 0) {
            System.out.println("No votes recorded yet.");
            return;
        }

        Sorting.mergeSort(result);

        System.out.println(
                "\n===== ELECTION RESULTS (MERGE SORT) ====="
        );

        for (int i = 0; i < result.length; i++) {
            System.out.println((i + 1) + ". " + result[i]);
        }

        if (result.length > 1 &&
                result[0].getVotes() == result[1].getVotes()) {

            System.out.println(
                    "The election is tied for the highest vote count."
            );
        }
        else {
            System.out.println(
                    "Winner: " + result[0].getName()
                            + " with " + result[0].getVotes()
                            + " vote(s)."
            );
        }
    }


    // Display Admin Activities
    public void showActivities() {
        activities.display();
    }


    // Time and Space Complexity Analysis
    public void showComplexity() {

        System.out.println(
                "\n===== TIME AND SPACE COMPLEXITY ====="
        );

        System.out.println("\n1. Linear Search");
        System.out.println("Best Time: O(1)");
        System.out.println("Worst Time: O(n)");
        System.out.println("Space: O(1)");

        System.out.println("\n2. Merge Sort");
        System.out.println("Time: O(n log n)");
        System.out.println("Space: O(n)");

        System.out.println("\n3. Linked List");
        System.out.println("Search: O(n)");
        System.out.println("Add at End: O(n)");
        System.out.println("Space: O(n)");

        System.out.println("\n4. Hash Table");
        System.out.println("Average Search: O(1)");
        System.out.println("Worst Search: O(n)");
        System.out.println("Space: O(m)");

        System.out.println("\n5. Binary Search Tree");
        System.out.println("Average Insertion: O(log n)");
        System.out.println("Worst Insertion: O(n)");
        System.out.println("Space: O(n)");

        System.out.println("\n6. Stack");
        System.out.println("Push: O(1)");
        System.out.println("Display: O(n)");
        System.out.println("Space: O(n)");

        System.out.println("\n7. Circular Queue");
        System.out.println("Enqueue: O(1)");
        System.out.println("Dequeue: O(1)");
        System.out.println("Space: O(n)");

        System.out.println(
                "\n===================================="
        );
    }
}
