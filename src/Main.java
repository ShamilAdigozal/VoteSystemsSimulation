import myClass.User;
import myClass.VoteService;
import myEnums.Candidate;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        VoteService service=new VoteService();
        //xidmetci obyekti yarat servis
        //istifadeciler qeyde alinsin
        service.registerUser(new User("Ax756JJ","Taleh Baghirov"));
        service.registerUser(new User("AzhsvTa","Nuriyya Latifova"));
        service.registerUser(new User("KX89vsT","Sadagat Bayramli"));
        service.registerUser(new User("RR5ggsL","Gadir Hagverdiyev"));
        // istifadecilerin fin nomreleri massive yigilir
        String[]userIds={"Ax756JJ","AzhsvTa","KX89vsT","RR5ggsL"};
        Runnable terminal1 = () -> {
            for (int i = 0; i < userIds.length; i++) {
                String userId = userIds[i]; //
                Candidate candidate = Candidate.RAFIG_SHIRINOV;
                service.castVote(userId, candidate);
                try {
                     Thread.sleep(700);
                }
                catch (InterruptedException e){
                    e.printStackTrace();
                }

            }
        };

        Runnable terminal2 = () -> {

            for (int i = 0; i < userIds.length; i++) {
                String userId = userIds[i]; // U4, U5, U6
                Candidate candidate = Candidate.TAHIRA_JAFAROVA;
                service.castVote(userId, candidate);
                try {
                    Thread.sleep(600);
                }
                catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        };
        //threadler yaradilir
        Thread thread1=new Thread(terminal1,"Mentege-1");
        Thread thread2=new Thread(terminal2,"Mentege-2");
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println("SƏS VERİLMƏ TAMAMLANDI: NƏTICƏLƏR");
        service.printAllUsers();
        System.out.println("SƏSLƏR");
        service.getResults().forEach((cand, count) ->
                System.out.println(cand + ": " + count + " SƏS"));


    }
}
