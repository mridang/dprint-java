package dev.mridang.dprint.catalog;

import java.io.FileNotFoundException;
import java.io.IOException;

/** Is the class for throws and modifier changes. */
public class Mods {
  /** Creates it. */
  public Mods() {}

  /** Gains a checked exception. */
  public void thr1() {}

  /**
   * Loses a checked exception.
   *
   * @throws IOException never
   */
  public void thr2() throws IOException {}

  /**
   * Broadens a checked exception.
   *
   * @throws FileNotFoundException never
   */
  public void thr3() throws FileNotFoundException {}

  /** Gains an unchecked exception. */
  public void thr4() {}

  /**
   * Narrows a checked exception.
   *
   * @throws IOException never
   */
  public void thr5() throws IOException {}

  /** Becomes final. */
  public void fin() {}

  /** Is abstract. */
  public abstract static class AbsCls {
    /** Creates it. */
    public AbsCls() {}

    /** Abstract method that stays. */
    public abstract void stays();
  }

  /** Becomes final. */
  public static class WillFinal {
    /** Creates it. */
    public WillFinal() {}
  }

  /** Becomes abstract. */
  public static class WillAbstract {
    /** Creates it. */
    public WillAbstract() {}
  }

  /** Static becomes instance. */
  public static void s2i() {}

  /** Instance becomes static. */
  public void i2s() {}

  /** Becomes final. */
  public int ff;

  /** Static becomes instance. */
  public static int s2iField;

  /** Is an interface. */
  public interface Iface {
    /** Default method that becomes abstract. */
    default void d2a() {}

    /** Method that stays. */
    void stays();
  }
}
