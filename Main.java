
import model.Question;
import java.io.*;
import java.util.*;

class Main {
  public static void main(String[] args) {
    Services services = new Services();
    Question q[] = services.getQuestionfromTXT();
    int score = 0;
    Scanner sc = new Scanner(System.in);
    System.out.println(
        "Welcome to Java Quiz. You can Start you quiz with clicking \'S\' Key... and If you want to Add Question Write \'Add\'... ");
    String _startKey = sc.nextLine();
    if (_startKey.equals("S")) {
      for (int i = 0; i < q.length; i++) {
        q[i].printQuestion();
        System.out.println("Now Press any Number between 1-4");
        int a = sc.nextInt();
        if (a != q[i].getAnswere()) {
          System.out.println("Oops!!! Wrong Answere");
        } else {
          System.out.println("Yayy!! Right Answere");
          score++;
        }
      }
      System.out.println("Your Score is : " + score + "/" + q.length);
    } else if (_startKey.equalsIgnoreCase("Add")) {
      Question addQuestion = new Question();
      System.out.println("Now You can Add Questions Here, Now write the Question and Press Enter...");
      String questionValue = sc.nextLine();
      addQuestion.setQuestionVal(questionValue);
      String options[] = new String[4];
      System.out.println("Enter the First Option : ");
      options[0] = sc.nextLine();
      System.out.println("Enter the Second Option : ");
      options[1] = sc.nextLine();
      System.out.println("Enter the Third Option : ");
      options[2] = sc.nextLine();
      System.out.println("Enter the Last Option");
      options[3] = sc.nextLine();
      addQuestion.setOptions(options);
      System.out.println("Now Enter the Correct Answere (e.g. 1-4) : ");
      int inputAns = sc.nextInt();
      addQuestion.setAnswere(inputAns);
      services.addQuestiontoTXT(addQuestion);

    } else {
      return;
    }
  }
}
