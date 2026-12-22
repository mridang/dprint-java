package dev.mridang.dprint.catalog;

/** Is the class for safe changes. */
public class Safe {
  /** Creates it. */
  public Safe() {}

  /**
   * Constructor that is new.
   *
   * @param a the a
   */
  public Safe(int a) {}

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

  /** Final method that stops being final. */
  public void unfinal() {}

  /**
   * Parameter that is renamed.
   *
   * @param fresh the fresh
   */
  public void rename(int fresh) {}

  /** Is an interface. */
  public interface Iface {
    /** Method that stays. */
    void stays();

    /** Static method that is new. */
    static void stat() {}

    /** Default method that is new. */
    default void fresh() {}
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

  /** Constant that is new. */
  public static final int NEW_CONST = 1;

  /** Base class for the override. */
  public static class Base {
    /** Creates it. */
    public Base() {}

    /** Is overridden. */
    public void run() {}
  }

  /** Class that overrides. */
  public static class Overrider extends Base {
    /** Creates it. */
    public Overrider() {}

    /** Overridden method. */
    public void run() {}
  }

  /** Is an annotation. */
  public @interface Ann {
    /**
     * The s.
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

  /** Is an enum. */
  public enum E {
    /** The a. */
    A,
    /** The b. */
    B
  }
}
