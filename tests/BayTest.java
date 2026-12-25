package com.jeremykenedy.fireworksbay;

import java.util.Arrays;
import java.util.Random;

public final class BayTest {
  private static void check(boolean condition) {
    if (!condition) throw new AssertionError();
  }

  public static void main(String[] args) {
    String[] values = new String[BayOptions.SCHEMA.length];
    for (int row = 0; row < values.length; row++) values[row] = BayOptions.SCHEMA[row][2];
    BayOptions defaults = new BayOptions(values, new Random(1), false);
    check(
        defaults.scene == 0
            && defaults.water == 0
            && defaults.zoom == 1
            && defaults.speed == 1
            && defaults.brightness == 1);
    check(!BayOptions.supported(null, "random"));
    check(!BayOptions.supported("scene", null));
    check(!BayOptions.supported("scene", "invalid"));
    check(!BayOptions.supported("randomize_all", "random"));
    check(BayOptions.supported("randomize_all", "true"));
    check(BayOptions.supported("randomize_all", "false"));
    for (int row = 0; row < values.length; row++) {
      String[] spec = BayOptions.SCHEMA[row];
      check(BayOptions.row(spec[0]) == row);
      for (int option = 3; option < spec.length; option++) {
        values[row] = spec[option];
        check(BayOptions.supported(spec[0], values[row]));
        BayOptions resolved = new BayOptions(values, new Random(1), false);
        check(resolved.speed > 0 && resolved.brightness > 0);
      }
      values[row] = null;
      BayOptions fallback = new BayOptions(values, new Random(1), false);
      check(fallback.speed > 0);
      values[row] = spec[2];
      check(BayOptions.supported(spec[0], "random"));
    }
    Arrays.fill(values, "random");

    values[0] = "canopy";
    values[1] = "detail";
    values[3] = "night";
    values[5] = "frost";
    values[4] = "waves";
    BayOptions custom = new BayOptions(values, new Random(0), false);
    check(
        custom.scene == 2
            && custom.color == 2
            && custom.water == 2
            && custom.brightness < .5
            && custom.zoom > 1);
    values[0] = "random";
    values[2] = "random";
    boolean slow = false, fast = false;
    for (int seed = 0; seed < 100; seed++) {
      BayOptions opts = new BayOptions(values, new Random(seed * 73), seed % 2 == 0);
      check(opts.scene >= 0 && opts.scene <= 2 && opts.zoom >= 1 && opts.color >= 0);
      slow |= opts.speed < 1;
      fast |= opts.speed > 1;
    }
    check(slow && fast);
    values[0] = "invalid";
    check(new BayOptions(values, new Random(5), false).scene == 0);
  }
}
