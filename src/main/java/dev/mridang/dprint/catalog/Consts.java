package dev.mridang.dprint.catalog;

/** Fixtures for constants, annotations, moves and deprecation. */
public class Consts {
  /** Creates it. */
  public Consts() {}

  /** String constant whose value changes. */
  public static final String C1 = "two";

  /** Boolean constant whose value changes. */
  public static final boolean C2 = false;

  /** Char constant whose value changes. */
  public static final char C3 = 'b';

  /** Constant that stops being final. */
  public static int C4 = 1;

  /** Constant that stops being static. */
  public final int C5 = 1;

  /** Constant whose type changes. */
  public static final long C6 = 1;

  /** Double constant whose value changes. */
  public static final double C15 = 2.5;

  /** Annotation whose elements change. */
  public @interface Ann {
    /**
     * Default is removed.
     *
     * @return the value
     */
    String d();

    /**
     * Type changes.
     *
     * @return the value
     */
    int t() default 1;

    /**
     * Stays.
     *
     * @return the value
     */
    String s() default "x";

    /**
     * New.
     *
     * @return the value
     */
    String n();
  }

  /** Parent class whose method moves to a subclass. */
  public static class Parent {
    /** Creates it. */
    public Parent() {}

  }

  /** Child class. */
  public static class Child extends Parent {
    /** Creates it. */
    public Child() {}

    /** Method that moves down. */
    public void moveDown() {}
  }

  /**
   * Method that becomes deprecated.
   *
   * @deprecated use something else
   */
  @Deprecated
  public void dep1() {}

  /**
   * Method that becomes deprecated for removal.
   *
   * @deprecated use something else
   */
  @Deprecated(forRemoval = true)
  public void dep2() {}
}
