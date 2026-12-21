package dev.mridang.dprint.catalog;

import java.io.FileNotFoundException;
import java.io.IOException;

/** Fixtures for throws clauses and modifiers. */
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

  /** Method that becomes final. */
  public final void fin() {}

  /** Abstract class that gains an abstract method. */
  public abstract static class AbsCls {
    /** Creates it. */
    public AbsCls() {}

    /** Abstract method that stays. */
    public abstract void stays();

    /** Abstract method that is new. */
    public abstract void added();
  }

  /** Class that becomes final. */
  public static final class WillFinal {
    /** Creates it. */
    public WillFinal() {}
  }

  /** Class that becomes abstract. */
  public abstract static class WillAbstract {
    /** Creates it. */
    public WillAbstract() {}
  }

  /** Static method that becomes an instance method. */
  public void s2i() {}

  /** Instance method that becomes static. */
  public static void i2s() {}

  /** Field that becomes final. */
  public final int ff = 0;

  /** Static field that becomes an instance field. */
  public int s2iField;

  /** Interface whose members change. */
  public interface Iface {
    /** Default method that becomes abstract. */
    void d2a();

    /** Method that stays. */
    void stays();

    /** Method that is new. */
    void newReq();
  }
}
