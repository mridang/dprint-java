package dev.mridang.dprint.catalog.v22safe;

import java.io.IOException;

/** Holds members that change in safe ways. */
public class NsMods {
  /** Is a counter. */
  public int vol;

  /** Is initialised. */
  public int init = 1;

  /** Creates it. */
  public NsMods() {}

  /** Is not suppressed. */
  public void supp() {}

  /**
   * Is not annotated.
   *
   * @param a the value
   */
  public void marked(String a) {}

  /**
   * Is deprecated.
   *
   * @deprecated use something else
   */
  @Deprecated
  public void dep2() {}

  /** Has no see tag. */
  public void seeTag() {}

  /**
   * Throws a broad exception.
   *
   * @throws Exception on failure
   */
  public void broad() throws Exception {}

  /**
   * Throws in one order.
   *
   * @throws IOException on failure
   * @throws InterruptedException when interrupted
   */
  public void order() throws IOException, InterruptedException {}
}
