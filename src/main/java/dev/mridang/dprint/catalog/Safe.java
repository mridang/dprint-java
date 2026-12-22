package dev.mridang.dprint.catalog;

/** Is the class for safe changes. */
public class Safe {
  /** Creates it. */
  public Safe() {}

  /** Doc comment that is reworded. */
  public void doc() {}

  /** Final method that stops being final. */
  public final void unfinal() {}

  /**
   * Parameter that is renamed.
   *
   * @param old the old
   */
  public void rename(int old) {}

  /** Is an interface. */
  public interface Iface {
    /** Method that stays. */
    void stays();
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

    @Override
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
  }

  /** Is an enum. */
  public enum E {
    /** The a. */
    A
  }
}
