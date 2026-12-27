public class History {
private Question question;
private boolean chosenOption;
private String optionBias;
private int biasScore;

  public History (Question question, boolean chosenOption, 
                  String optionBias, int biasScore) {
    this.question = question;
    this.chosenOption = chosenOption;
    this.optionBias = optionBias;
    this.biasScore = biasScore;
  }

  // Getter
  public Question getQuestion() {
    return question;
  }
  public boolean getChosenOption() {
    return chosenOption;
  }
  public String getOptionBias() {
    return optionBias;
  }
  public int getBiasScore() {
    return biasScore;
  }
}
    
