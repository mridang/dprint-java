package dev.mridang.dprint.catalog;

/** Is the class for removals. */
public class Removals {
  /** Creates it. */
  public Removals() {}

  /**
   * Overload that stays.
   *
   * @param a the a
   */
  public void over(int a) {}

  /** Method that is renamed. */
  public void renamedTo() {}

  /** Is an interface. */
  public interface Api {
    /** Method that stays. */
    void stays();
  }

  /** Nested class that is renamed. */
  public static class NewName {
    /** Creates it. */
    public NewName() {}
  }

  /** Is an annotation. */
  public @interface Opts {
    /**
     * The a.
     *
     * @return a
     */
    String a() default "";
  }
}
