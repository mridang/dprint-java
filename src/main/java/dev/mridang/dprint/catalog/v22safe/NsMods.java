package dev.mridang.dprint.catalog.v22safe;

import java.io.IOException;

/** Holds members that change in safe ways. */
public class NsMods {
  /** Is a counter. */
  public volatile int vol;

  /** Is initialised. */
  public int init = 2;

  /** Creates it. */
  public NsMods() {}

  /** Is not suppressed. */
  @SuppressWarnings("unchecked")
  public void supp() {}

  /**
   * Is not annotated.
   *
   * @param a the value
   */
  public void marked(@NsMark String a) {}

  /**
   * Is deprecated.
   *
   * @deprecated use something else
   */
  @Deprecated(since = "2")
  public void dep2() {}

  /**
   * Has a see tag.
   *
   * @see #supp()
   */
  public void seeTag() {}

  /**
   * Throws a broad exception.
   *
   * @throws Exception on failure
   * @throws IOException on io failure
   */
  public void broad() throws Exception, IOException {}

  /**
   * Throws in one order.
   *
   * @throws InterruptedException when interrupted
   * @throws IOException on failure
   */
  public void order() throws InterruptedException, IOException {}
}
