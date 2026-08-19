package QuizConsoleApp;

import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String selection[] = new String[5];

    public QuestionService(){

        questions[0] = new Question(1, "What", "Java", "CPP", "Python", "CSharp", "Java");
        questions[1] = new Question(2, "What2", "Java2", "CPP2", "Python2", "CSharp2", "Java2");
        questions[2] = new Question(3, "What3", "Java3", "CPP3", "Python3", "CSharp3", "Java3");
        questions[3] = new Question(4, "What4", "Java4", "CPP4", "Python4", "CSharp4", "Java4");
        questions[4] = new Question(5, "What5", "Java5", "CPP5", "Python5", "CSharp5", "Java5");
    }

    public void playQuiz(){
        
        int i = 0;
        for(Question q: questions){
            
            System.out.println("Question no.: " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());

            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;


        }

        System.out.println("---- Valaszok ----");
        for (String s: selection){
            System.out.println(s);
        }
        
    }

    public void printScore(){
        int score = 0;

        for(int i = 0; i<questions.length; i++){
            Question que = questions[i];
            String actualAnswer = que.getAnswer();
            String userAnswer = selection[i];

            if(actualAnswer.equals(userAnswer)){
                score++;
            }
        }
        System.out.println("Your score is: "+score);
    }

}

