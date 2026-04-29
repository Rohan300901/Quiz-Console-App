import model.Question;
import java.nio.file.*;
import java.io.*;
import java.io.*;

public class Services {

  public Question[] getQuestionfromTXT() {
    try {
      String content = Files.readString(Paths.get("questions.txt"));
      String questions[] = content.split("%3B");
      Question q[] = new Question[questions.length];
      for (int i = 0; i < questions.length; i++) {
        String lines[] = questions[i].split("\n");
        String tempOptions[] = new String[4];
        for (int j = 1; j <= 4; j++) {
          tempOptions[j - 1] = lines[j];
        }
        int tempAns = getAns(lines[5]);
        Question tempQ = new Question(i, lines[0], tempOptions, tempAns);
        q[i] = tempQ;
      }
      return q;
    } catch (IOException e) {
      e.printStackTrace();
    }
    return new Question[1];
  }

  private int getAns(String s) {
    s = s.trim();
    char[] temp = s.toCharArray();

    int ans = Integer.parseInt(String.valueOf(temp[temp.length - 1]));
    return ans;
  }

  public void addQuestiontoTXT(Question question) {
    try {
      Path path = Paths.get("questions.txt");

      // Build block in your format
      StringBuilder sb = new StringBuilder();

      sb.append(question.getQuestionVal()).append("\n");
      String options[] = question.getOptions();

      for (int i = 0; i < options.length; i++) {
        sb.append(i + 1).append(". ").append(options[i]).append("\n");
      }

      sb.append("ANS:").append(question.getAnswere()).append("%3B");

      // Append to file
      Files.writeString(
          path,
          sb.toString(),
          StandardOpenOption.CREATE,
          StandardOpenOption.APPEND);

      System.out.println("Question added!");

    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
