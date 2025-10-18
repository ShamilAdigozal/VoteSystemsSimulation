package myClass;

import myEnums.Candidate;
import myEnums.VoteStatus;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class VoteService {
    //istifadecileri bura toplayiriq
    public final ConcurrentHashMap<String,User> users=new ConcurrentHashMap<>();
    public void registerUser(User user){
        //yeni istifadeci id ile qeydiyyat edir
        this.users.put(user.getId(),user);
    }
    public boolean castVote(String userId, Candidate candidate){
        User user=users.get(userId);
        if(user==null){
            //vetendas tapilmadi
            return false;
        }
        //vetendas tapildi ve naimzede sesi verdi
        return user.vote(candidate);

    }
    //Stream api ile neticeleri hesapla
    public Map<Candidate,Long>getResults(){
        return users.values().stream()
                .filter(user->user.getStatus()== VoteStatus.VOTED)
                .collect(Collectors.groupingBy(User::getVotedFor,Collectors.counting()));
    }

    //nece nefer ses vermede istirak etdi
    public long getTotalVotes(){
        return users.values().stream().
                filter(user->user.getStatus()==VoteStatus.VOTED)
                .count();
    }
    //seccilierin umumi siyashisi
    public void printAllUsers(){
        users.values().forEach(System.out::println);
    }
}
