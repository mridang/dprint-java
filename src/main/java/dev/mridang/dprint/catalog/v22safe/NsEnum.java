package dev.mridang.dprint.catalog.v22safe;

/** Is an enum that gains private state. */
public enum NsEnum {
  /** The a. */
  A(1);

  private final int v;

  NsEnum(int v) {
    this.v = v;
  }
}
