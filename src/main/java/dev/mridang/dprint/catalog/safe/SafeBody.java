package dev.mridang.dprint.catalog.safe;

/** Is a class that gains members. */
public class SafeBody {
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
  public static final String CONST = "c";

  /** Is protected. */
  public int count;

  /** Creates it. */
  public SafeBody() {}
}
