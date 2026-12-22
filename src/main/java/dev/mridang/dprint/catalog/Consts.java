package dev.mridang.dprint.catalog;

/** Is the class for constant, annotation and move changes. */
public class Consts {
  /** Creates it. */
  public Consts() {}

  /** Is a string. */
  public static final String C1 = "two";

  /** Is a boolean. */
  public static final boolean C2 = false;

  /** Is a char. */
  public static final char C3 = 'b';

  /** Stops being final. */
  public static int C4 = 1;

  /** Stops being static. */
  public final int C5 = 1;

  /** Becomes long. */
  public static final long C6 = 1;

  /** Is a double. */
  public static final double C15 = 2.5;

  /** Is an annotation. */
  public @interface Ann {
    /**
     * Loses its default.
     *
     * @return the value
     */
    String d();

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

    /**
     * Changes type.
     *
     * @return the value
     */
    int t() default 1;
  }

  /** Is a parent. */
  public static class Parent {
    /** Creates it. */
    public Parent() {}

  }

  /** Is a child. */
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
