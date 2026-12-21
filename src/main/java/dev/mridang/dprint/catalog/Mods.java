package dev.mridang.dprint.catalog;

import java.io.FileNotFoundException;
import java.io.IOException;

/** Fixtures for throws clauses and modifiers. */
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

  /** Method that becomes final. */
  public void fin() {}

  /** Abstract class that gains an abstract method. */
  public abstract static class AbsCls {
    /** Creates it. */
    public AbsCls() {}

    /** Abstract method that stays. */
    public abstract void stays();
  }

  /** Class that becomes final. */
  public static class WillFinal {
    /** Creates it. */
    public WillFinal() {}
  }

  /** Class that becomes abstract. */
  public static class WillAbstract {
    /** Creates it. */
    public WillAbstract() {}
  }

  /** Static method that becomes an instance method. */
  public static void s2i() {}

  /** Instance method that becomes static. */
  public void i2s() {}

  /** Field that becomes final. */
  public int ff;

  /** Static field that becomes an instance field. */
  public static int s2iField;

  /** Interface whose members change. */
  public interface Iface {
    /** Default method that becomes abstract. */
    default void d2a() {}

    /** Method that stays. */
    void stays();
  }
}
