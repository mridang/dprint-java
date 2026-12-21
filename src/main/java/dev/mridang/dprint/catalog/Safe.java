package dev.mridang.dprint.catalog;

/** Fixtures for changes that are not breaking. */
public class Safe {
  /** Creates it. */
  public Safe() {}

  /**
   * Constructor that is new.
   *
   * @param a the a
   */
  public Safe(int a) {}

  /** Method that is final today. */
  public void unfinal() {}

  /**
   * Parameter that is renamed.
   *
   * @param fresh the fresh
   */
  public void rename(int fresh) {}

  /** Method that is new. */
  public void added() {}

  /**
   * Overload that is new.
   *
   * @param a the a
   */
  public void doc(int a) {}

  /** Doc comment, now with different words. */
  public void doc() {}

  /** Constant that is new. */
  public static final int NEW_CONST = 1;

  /** Base class for the override. */
  public static class Base {
    /** Creates it. */
    public Base() {}

    /** Overridden method. */
    public void run() {}
  }

  /** Class that overrides. */
  public static class Sub extends Base {
    /** Creates it. */
    public Sub() {}

    /** Overridden method. */
    public void run() {}
  }

  /** Class that is new. */
  public static class Fresh {
    /** Creates it. */
    public Fresh() {}
  }

  /** Final class that stops being final. */
  public static class WasFinal {
    /** Creates it. */
    public WasFinal() {}
  }

  /** Abstract class that stops being abstract. */
  public static class WasAbstract {
    /** Creates it. */
    public WasAbstract() {}
  }

  /** Interface that gains members. */
  public interface Iface {
    /** Method that stays. */
    void stays();

    /** Static method that is new. */
    static void stat() {}

    /** Default method that is new. */
    default void fresh() {}
  }

  /** Annotation that gains an element. */
  public @interface Ann {
    /**
     * Stays.
     *
     * @return the value
     */
    String s() default "";

    /**
     * New.
     *
     * @return the value
     */
    String extra() default "";
  }

  /** Enum that gains a constant at the end. */
  public enum E {
    /** The a. */
    A,
    /** The b. */
    B
  }
}
