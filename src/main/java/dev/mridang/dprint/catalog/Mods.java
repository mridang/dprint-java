package dev.mridang.dprint.catalog;

import java.io.FileNotFoundException;
import java.io.IOException;

/** Is the class for throws and modifier changes. */
public class Mods {
  /** Creates it. */
  public Mods() {}

  /**
   * Gains a checked exception.
   *
   * @throws IOException never
   */
  public void thr1() throws IOException {}

  /**
   * Loses a checked exception.
   */
  public void thr2() {}

  /**
   * Broadens a checked exception.
   *
   * @throws IOException never
   */
  public void thr3() throws IOException {}

  /**
   * Gains an unchecked exception.
   *
   * @throws IllegalStateException never
   */
  public void thr4() throws IllegalStateException {}

  /**
   * Narrows a checked exception.
   *
   * @throws FileNotFoundException never
   */
  public void thr5() throws FileNotFoundException {}

  /** Becomes final. */
  public final void fin() {}

  /** Is abstract. */
  public abstract static class AbsCls {
    /** Creates it. */
    public AbsCls() {}

    /** Abstract method that stays. */
    public abstract void stays();

    /** Abstract method that is new. */
    public abstract void added();
  }

  /** Becomes final. */
  public static final class WillFinal {
    /** Creates it. */
    public WillFinal() {}
  }

  /** Becomes abstract. */
  public abstract static class WillAbstract {
    /** Creates it. */
    public WillAbstract() {}
  }

  /** Static becomes instance. */
  public void s2i() {}

  /** Instance becomes static. */
  public static void i2s() {}

  /** Becomes final. */
  public final int ff = 0;

  /** Static becomes instance. */
  public int s2iField;

  /** Is an interface. */
  public interface Iface {
    /** Default method that becomes abstract. */
    void d2a();

    /** Method that stays. */
    void stays();

    /** Method that is new. */
    void newReq();
  }
}
