public class Candidate {
    private int id;
    private String name;
    private String position;
    private int votes;

    public Candidate(int id, String name, String position) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.votes = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getVotes() {
        return votes;
    }

    public void addVote() {
        votes++;
    }

    @Override
    public String toString() {
        return id + " - " + name + " (" + position
                + ") | Votes: " + votes;
    }
}