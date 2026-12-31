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
 * This file is part of the jmath library
 *
 * You should have received a copy of the MIT License along with the jmath
 * library. If not, see <https://opensource.org/licenses/MIT>.
 *
 * Project: https://github.com/mhschmieder/jmath
 */
package com.mhschmieder.jmath.util;

/**
 * This class provides methods that go slightly beyond the scope of core Java's
 * StrictMath utilities, such as additional numeric methods like square(). The
 * naming conventions are designed to follow those of Hipparchus's Complex class
 * so that there is familiarity between dealing with complex and real numbers.
 */
public final class XMath {

    /**
     * Euler's constant, usually denoted by Gamma (&gamma;).
     */
    public static final double EULERS_CONSTANT = 0.577_215_664_901_532_86d;

    // For use in calculating log base 2. An ln(x) times this is a log base 2.
    public static final double LN2 = StrictMath.log( 2.0d );
    public static final double LN2_SCALE = 1.0d / LN2;

    // For use in calculating log base 10. An ln(x) times this is a log base 10.
    public static final double LN10 = StrictMath.log( 10.0d );
    public static final double LN10_SCALE = 1.0d / LN10;

    // Common ratios, cached for efficiency.
    // NOTE: Redundant ratios are provided for equation clarity.
    public static final double ONE_HALF = 0.5d;
    public static final double FOUR_EIGHTHS = ONE_HALF;
    public static final double THREE_SIXTHS = ONE_HALF;
    public static final double TWO_FOURTHS = ONE_HALF;
    public static final double ONE_THIRD = 1.0d / 3.0d;
    public static final double THREE_NINTHS = ONE_THIRD;
    public static final double TWO_SIXTHS = ONE_THIRD;
    public static final double ONE_FOURTH = 0.25d;
    public static final double TWO_EIGHTHS = ONE_FOURTH;
    public static final double ONE_FIFTH = 0.2d;
    public static final double ONE_SIXTH = 1.0d / 6.0d;
    public static final double ONE_SEVENTH = 1.0d / 7.0d;
    public static final double ONE_EIGHTH = 0.125d;
    public static final double SEVEN_EIGHTHS = 7.0d * ONE_EIGHTH;
    public static final double FIVE_EIGHTHS = 5.0d * ONE_EIGHTH;
    public static final double THREE_EIGHTHS = 3.0d * ONE_EIGHTH;
    public static final double ONE_NINTH = 1.0d / 9.0d;
    public static final double ONE_ELEVENTH = 1.0d / 11.0d;
    public static final double ONE_TWELFTH = 1.0d / 12.0d;
    public static final double TWO_HALVES = 1.0d;
    public static final double TWO_THIRDS = 2.0d / 3.0d;
    public static final double TWO_FIFTHS = 0.4d;
    public static final double TWO_SEVENTHS = 2.0d / 7.0d;
    public static final double TWO_NINTHS = 2.0d / 9.0d;
    public static final double THREE_HALVES = 1.5d;
    public static final double THREE_THIRDS = 1.0d;
    public static final double THREE_FOURTHS = 0.75d;
    public static final double SIX_EIGHTHS = THREE_FOURTHS;
    public static final double THREE_FIFTHS = 0.6d;
    public static final double THREE_SEVENTHS = 3.0d / 7.0d;

    // Common square roots, cached for efficiency.
    public static final double SQRT_TWO = StrictMath.sqrt( 2.0d );
    public static final double SQRT_THREE = StrictMath.sqrt( 3.0d );

    /**
     * The default constructor is disabled, as this is a static utilities class.
     */
    private XMath() {
    }

    /**
     * Returns the edge-case-aware square of an int, using StrictMath.pow().
     *
     * @param x the integer to square
     * @return the simple square of an integer
     */
    public static int square( final int x ) {
        return StrictMath.powExact( x, 2 );
    }

    /**
     * Returns the edge-case-aware square of a long, using StrictMath.pow().
     *
     * @param x the long integer to square
     * @return the simple square of a long
     */
    public static long square( final long x ) {
        return StrictMath.powExact( x, 2 );
    }

    /**
     * Returns the edge-case-aware square of a float, using StrictMath.pow().
     * <p>
     * NOTE: This method must up-scale the returned value to avoid overflow.
     *
     * @param x the single-precision number to square
     * @return the simple square of a float
     */
    public static double square( final float x ) {
        return StrictMath.pow( x, 2 );
    }

    /**
     * Returns the edge-case-aware square of a double, using StrictMath.pow().
     *
     * @param x the double-precision number to square
     * @return the simple square of a double
     */
    public static double square( final double x ) {
        return StrictMath.pow( x, 2 );
    }

    /**
     * Returns the base 2 logarithmic value of the input parameter, as a double.
     *
     * @param x the numeric value to convert to a base 2 logarithmic value
     * @return the base 2 logarithmic value of the input parameter, as a double
     */
    public static double log2( final double x ) {
        return StrictMath.log( x ) * LN2_SCALE;
    }

    /**
     * Splits a double-precision floating-point number into fractional and
     * integer parts, similar to C's modf.
     * <p>
     * Handles NaN, infinities, and signed zeros.
     *
     * @param value The number to split into fractional and integer parts
     * @return ModfResult containing fractional and integer parts
     */
    public static ModfResult modf( final double value ) {
        // Handle NaN and infinity directly.
        if ( Double.isNaN( value ) ) {
            return new ModfResult( Double.NaN, Double.NaN );
        }
        if ( Double.isInfinite( value ) ) {
            return new ModfResult( StrictMath.copySign(
                    0.0d, value ), value );
        }

        // Extract the integer part using truncation toward zero.
        final double integerPart = ( value >= 0.0d )
                             ? StrictMath.floor( value )
                             : StrictMath.ceil( value );

        // The fractional part preserves the sign of the original number.
        double fractionalPart = value - integerPart;
        if ( fractionalPart == 0.0d ) {
            fractionalPart = StrictMath.copySign( 0.0d, value );
        }

        return new ModfResult( fractionalPart, integerPart );
    }

    /**
     * Returns the provided number rounded up to the nearest power of ten (times
     * 1, 2, or 5). If the provided value is not strictly positive, returns the
     * value unchanged.
     * <p>
     * NOTE: This is a fairly generic implementation for simplicity and a
     *  certain degree of automation, meant to complement existing methods in
     *  {@link StrictMath}. If you need more control, use the methods in this
     *  library's {@link XPrecision} class, which wrap the ones from Hipparchus.
     * <p>
     * TODO: Review this method, especially for how it handles zero and negative
     *  values, as this was borrowed from an older third-party library and it
     *  doesn't seem very useful compared to what is in {@link XPrecision}.
     *
     * @param val the value to round up
     * @return the provided number rounded up to the nearest power of ten
     */
    public static double roundUp( final double val ) {
        if ( val <= 0.0d ) {
            return Double.NaN;
        }

        final double base10Exponent = getBase10Exponent( val );
        double valAdjusted = val;
        valAdjusted *= StrictMath.pow( 10.0d, -base10Exponent );
        if ( valAdjusted > 5.0d ) {
            valAdjusted = 10.0d;
        }
        else if ( valAdjusted > 2.0d ) {
            valAdjusted = 5.0d;
        }
        else if ( valAdjusted > 1.0d ) {
            valAdjusted = 2.0d;
        }
        valAdjusted *= StrictMath.pow( 10.0d, base10Exponent );
        return valAdjusted;
    }

    /**
     * Returns the base 10 exponent of the provided number. If the provided
     * value is not strictly positive, returns zero for no impact upstream.
     * <p>
     * TODO: Review whether the revised implementation of getExponent() in the
     *  StrictMath class is meant for the same calling contexts as this version.
     *
     * @param val the value whose base 10 exponent is requested
     * @return the base 10 exponent of the provided number
     */
    public static double getBase10Exponent( final double val ) {
        if ( val <= 0.0d ) {
            return 0L;
        }

        return StrictMath.floor( StrictMath.log10( val ) );
    }

    // Return the mantissa of a number represented by mantissa * 2^ (exponent).
    public static double getMantissa( final double number ) {
        final int exponent = StrictMath.getExponent( number );
        return number / StrictMath.pow( 2.0d, exponent );
    }
}
