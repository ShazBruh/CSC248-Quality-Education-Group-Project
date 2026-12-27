public class Question {
  private String fullQuestion; //soalan displayed kat user
  private String questionType // baseline, deep dive, tie breaker
  private String yesBias; // trait diberi kalau user pilih yes
  private String noBias; // trait diberi kalau user pilih no

  // Constructor
  public Question (String fullQuestion, String questionType,
                   String yedBias, String noBias) {
    this.fullQuestion = fullQuestion;
    this.questionType = questionType;
    this.yesBias = yesBias;
    this.noBias = noBias;
  }

  //Getter
  public String getFullQuestion() {
    return fullQuestion;
  }
  public String getQuestionType() {
    return questionType;
  }
  public String getYesBias() {
    return yesBias;
  }
  public String getNoBias() {
    return noBias;
  }
}
