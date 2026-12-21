package dev.mridang.dprint.catalog;

/** Fixtures for changes that are not breaking. */
public class Safe {
  /** Creates it. */
  public Safe() {}

  /** Method that is final today. */
  public final void unfinal() {}

  /**
   * Parameter that is renamed.
   *
   * @param old the old
   */
  public void rename(int old) {}

  /** Doc comment that is reworded. */
  public void doc() {}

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

    @Override
    public void run() {}
  }

  /** Final class that stops being final. */
  public static final class WasFinal {
    /** Creates it. */
    public WasFinal() {}
  }

  /** Abstract class that stops being abstract. */
  public abstract static class WasAbstract {
    /** Creates it. */
    public WasAbstract() {}
  }

  /** Interface that gains members. */
  public interface Iface {
    /** Method that stays. */
    void stays();
  }

  /** Annotation that gains an element. */
  public @interface Ann {
    /**
     * Stays.
     *
     * @return the value
     */
    String s() default "";
  }

  /** Enum that gains a constant at the end. */
  public enum E {
    /** The a. */
    A
  }
}
