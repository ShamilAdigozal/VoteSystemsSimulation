package myClass;

import myEnums.Candidate;
import myEnums.VoteStatus;

public class User {
    private final String id;
    private final String name;
    private Candidate votedFor;
    private VoteStatus status;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        this.status = VoteStatus.NOT_VOTED;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Candidate getVotedFor() {
        return votedFor;
    }
    public VoteStatus getStatus(){
        return status;
    }
   public synchronized boolean vote(Candidate candidate){
         if(this.status==VoteStatus.VOTED){
             return false;
         }
         this.votedFor=candidate;
         this.status=VoteStatus.VOTED;
         return true;
   }

    @Override
    public String toString() {
        return name + " [" + status + "] " +
                (votedFor != null ? "→ " + votedFor : "");
    }
}
