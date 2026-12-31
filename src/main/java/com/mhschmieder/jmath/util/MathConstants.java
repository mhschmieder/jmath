/*
 * MIT License
 *
 * Copyright (c) 2020, 2027 Mark Schmieder. All rights reserved.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 *
 * This file is part of the jmath Library
 *
 * You should have received a copy of the MIT License along with the jmath
 * Library. If not, see <https://opensource.org/licenses/MIT>.
 *
 * Project: https://github.com/mhschmieder/jmath
 */
package com.mhschmieder.jmath.util;

import org.hipparchus.complex.Complex;

/**
 * Container for mathematical constants.
 */
public final class MathConstants {

    /**
     * Constant representing <i><b>i</b></i>, the square root of -1. (For
     * electrical engineers, who use the "J" terminology instead of "I").
     */
    public static final Complex J = Complex.I;

    // For use in calculating log base 2. An ln(x) times this is a log base 2.
    public static final double LN2 = StrictMath.log( 2.0d );
    public static final double LN2_SCALE = 1.0d / LN2;

    // For use in calculating log base 10. An ln(x) times this is a log base 10.
    public static final double LN10 = StrictMath.log( 10.0d );
    public static final double LN10_SCALE = 1.0d / LN10;

    // Smallest relative spacing for doubles.
    public static final double EPSILON_SMALL = 1.110_223_024_625_15e-16;

    // Largest relative spacing for doubles.
    public static final double EPSILON_LARGE = 2.220_446_049_250_3e-16;

    // Common ratios, cached for efficiency.
    // NOTE: Redundant ratios are provided for equation clarity.
    public static final double ONE_HALF = 0.5d;
    public static final double ONE_THIRD = 1.0d / 3.0d;
    public static final double ONE_FOURTH = 0.25d;
    public static final double ONE_FIFTH = 0.2d;
    public static final double ONE_SIXTH = 1.0d / 6.0d;
    public static final double ONE_SEVENTH = 1.0d / 7.0d;
    public static final double ONE_EIGHTH = 0.125d;
    public static final double ONE_NINTH = 1.0d / 9.0d;
    public static final double ONE_ELEVENTH = 1.0d / 11.0d;
    public static final double ONE_TWELFTH = 1.0d / 12.0d;
    public static final double TWO_HALVES = 1.0d;
    public static final double TWO_THIRDS = 2.0d / 3.0d;
    public static final double TWO_FOURTHS = ONE_HALF;
    public static final double TWO_FIFTHS = 0.4d;
    public static final double TWO_SIXTHS = ONE_THIRD;
    public static final double TWO_SEVENTHS = 2.0d / 7.0d;
    public static final double TWO_EIGHTHS = ONE_FOURTH;
    public static final double TWO_NINTHS = 2.0d / 9.0d;
    public static final double THREE_HALVES = 1.5d;
    public static final double THREE_THIRDS = 1.0d;
    public static final double THREE_FOURTHS = 0.75d;
    public static final double THREE_FIFTHS = 0.6d;
    public static final double THREE_SIXTHS = ONE_HALF;
    public static final double THREE_SEVENTHS = 3.0d / 7.0d;
    public static final double THREE_EIGHTHS = 3.0d * ONE_EIGHTH;
    public static final double THREE_NINTHS = ONE_THIRD;
    public static final double FOUR_EIGHTHS = ONE_HALF;
    public static final double FIVE_EIGHTHS = 5.0d * ONE_EIGHTH;
    public static final double SIX_EIGHTHS = THREE_FOURTHS;
    public static final double SEVEN_EIGHTHS = 7.0d * ONE_EIGHTH;

    // Common square roots, cached for efficiency.
    public static final double SQRT_TWO = StrictMath.sqrt( 2.0d );
    public static final double SQRT_THREE = StrictMath.sqrt( 3.0d );

    // Euler's constant.
    public static final double EULERS_CONSTANT = 0.577_215_664_901_532_86d;

    // Trigonometric constants.
    public static final double HALF_PI = 0.5d * StrictMath.PI;
    public static final double TWO_PI = StrictMath.TAU;
    public static final double THREE_PI = 3.0d * StrictMath.PI;
    public static final double FOUR_PI = 4.0d * StrictMath.PI;
    public static final double FIVE_PI = 5.0d * StrictMath.PI;
    public static final double SIX_PI = 6.0d * StrictMath.PI;
    public static final double SEVEN_PI = 7.0d * StrictMath.PI;
    public static final double EIGHT_PI = 8.0d * StrictMath.PI;
    public static final double SQRT_TAU = StrictMath.sqrt( StrictMath.TAU );

    // Gamma coefficients.
    public static final double[] GAMMA_COEFFICIENTS = {
            1.000_000_000_190_015d,
            76.180_091_729_471_46d,
            -86.505_320_329_416_77d,
            24.014_098_240_830_91d,
            -1.231_739_572_450_155d,
            0.120_865_097_386_617_9d,
            -0.539_523_938_495_3e-5
    };

    /**
     * The default constructor is disabled, as this is a static constants class.
     */
    private MathConstants() {
    }
}
