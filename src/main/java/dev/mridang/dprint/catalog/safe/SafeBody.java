package dev.mridang.dprint.catalog.safe;

/** Has a protected field. */
public class SafeBody {
  /** Creates it. */
  public SafeBody() {}

  /** Is protected. */
  public int count;

  /** Is new. */
  protected void added() {}

  /** Is another constant. */
  public static final String OTHER = "x";

  private static class Hidden {}

  /** Is a new nested class. */
  public static class Nested {
    /** Creates it. */
    public Nested() {}
  }

  /** Is a constant. */
  public static final int LIMIT = 1;
}
