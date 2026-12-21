package dev.mridang.dprint.catalog;

/** Fixtures for removals. */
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

  /** Interface whose members are removed. */
  public interface Api {
    /** Method that stays. */
    void stays();
  }

  /** Nested class that is renamed. */
  public static class NewName {
    /** Creates it. */
    public NewName() {}
  }

  /** Annotation whose element is removed. */
  public @interface Opts {
    /**
     * The a.
     *
     * @return a
     */
    String a() default "";
  }
}
