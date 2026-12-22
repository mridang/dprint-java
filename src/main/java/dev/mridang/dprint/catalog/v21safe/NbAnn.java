package dev.mridang.dprint.catalog.v21safe;

/** Is an annotation that gains a meta-annotation. */
public @interface NbAnn {
  /**
   * Is a value.
   *
   * @return the value
   */
  String a() default "";
}
