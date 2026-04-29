package model;

public class Question {
  private int questionId;
  private String questionVal;
  private String options[];
  private int answere;
  private int point;

  public Question(int qid, String q, String op[], int ans) {
    point = 1;
    this.questionId = qid;
    this.questionVal = q;
    this.options = op;
    this.answere = ans;
  }

  public Question() {

  }

  public int getQuestionId() {
    return questionId;
  }

  public void setQuestionId(int questionId) {
    this.questionId = questionId;
  }

  public String getQuestionVal() {
    return questionVal;
  }

  public void setQuestionVal(String questionVal) {
    this.questionVal = questionVal;
  }

  public String[] getOptions() {
    return options;
  }

  public void setOptions(String[] options) {
    this.options = options;
  }

  public int getAnswere() {
    return answere;
  }

  public void setAnswere(int answere) {
    this.answere = answere;
  }

  public int getPoint() {
    return point;
  }

  public void printQuestion() {
    System.out.println(questionId + ". " + questionVal + "    ");
    for (String op : options) {
      System.out.println(op);
    }
  }
}
