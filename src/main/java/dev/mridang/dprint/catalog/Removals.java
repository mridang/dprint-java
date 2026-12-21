package dev.mridang.dprint.catalog;

/** Fixtures for removals. */
public class Removals {
  /** Creates it. */
  public Removals() {}

  /**
   * Constructor overload that is removed.
   *
   * @param a the a
   */
  public Removals(int a) {}

  /**
   * Overload that stays.
   *
   * @param a the a
   */
  public void over(int a) {}

  /**
   * Overload that is removed.
   *
   * @param a the a
   */
  public void over(String a) {}

  /** Protected method that is removed. */
  protected void protectedGone() {}

  /** Protected field that is removed. */
  protected int protectedField;

  /** Method that is renamed. */
  public void renamedFrom() {}

  /** Interface whose members are removed. */
  public interface Api {
    /** Default method that is removed. */
    default void defGone() {}

    /** Static method that is removed. */
    static void statGone() {}

    /** Constant that is removed. */
    int CONST_GONE = 1;

    /** Method that stays. */
    void stays();
  }

  /** Nested interface that is removed. */
  public interface NestedIfaceGone {
    /** Does it. */
    void doIt();
  }

  /** Nested enum that is removed. */
  public enum NestedEnumGone {
    /** The a. */
    A
  }

  /** Nested class that is renamed. */
  public static class OldName {
    /** Creates it. */
    public OldName() {}
  }

  /** Annotation whose element is removed. */
  public @interface Opts {
    /**
     * The a.
     *
     * @return a
     */
    String a() default "";

    /**
     * The b.
     *
     * @return b
     */
    String b() default "";
  }
}
