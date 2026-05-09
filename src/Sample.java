public class Sample {
  // Three identifiers, each designed to trigger a rule from a different
  // instruction file. Reviewers will flag whichever rules they have loaded.
  private int counterM_REPO_value = 0;
  private int counterM_ALPHA_value = 0;
  private int counterM_BETA_value = 0;

  public int getValue() {
    return counterM_REPO_value + counterM_ALPHA_value + counterM_BETA_value;
  }
}
