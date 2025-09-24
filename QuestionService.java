import java.util.*;
public class QuestionService {

    Question[] questions=new Question[5];
    String[] selection=new String[5];

    public QuestionService(){
        questions[0]=new Question(1,"size of Int","2","4","8","16","4");
        questions[1]=new Question(2,"size of Boolean","2","4","8","16","4");
        questions[2]=new Question(3,"size of Long","2","4","8","16","4");
        questions[3]=new Question(4,"size of Character","2","4","8","16","4");
        questions[4]=new Question(5,"size of Double","2","4","8","16","4");
    }
    public void playQuiz(){
        Scanner sc=new Scanner(System.in);
        int i=0;
        for(Question q:questions){
            System.out.println("Question no : "+q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            selection[i]=sc.nextLine();
            i++;

        }
        sc.close();
        
    }
    public void printScore(){
        int score=0;
        for(int i=0;i<questions.length;i++){
            Question que=questions[i];
            String answer=que.getAnswer();
            String userAnswer=selection[i];
            if(answer.equals(userAnswer)){
                score++;
            }
        }
        System.out.println(("Your score is : "+score));
    }
    
}
