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
     * The default constructor is disabled, as this is a static utilities class.
     */
    private XMath() {
    }

    /**
     * Returns the simple square of an integer.
     *
     * @param x the integer to square
     * @return the simple square of an integer
     */
    public static int square( final int x ) {
        return x * x;
    }

    /**
     * Returns the simple square of a long.
     *
     * @param x the long integer to square
     * @return the simple square of a long
     */
    public static long square( final long x ) {
        return x * x;
    }

    /**
     * Returns the simple square of a float.
     *
     * @param x the single-precision number to square
     * @return the simple square of a float
     */
    public static float square( final float x ) {
        return x * x;
    }

    /**
     * Returns the simple square of a double.
     *
     * @param x the double-precision number to square
     * @return the simple square of a double
     */
    public static double square( final double x ) {
        return x * x;
    }

    /**
     * Returns the base 2 logarithmic value of the input parameter, as a double.
     *
     * @param x the numeric value to convert to a base 2 logarithmic value
     * @return the base 2 logarithmic value of the input parameter, as a double
     */
    public static double log2( final double x ) {
        return StrictMath.log( x ) * MathConstants.LN2_SCALE;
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
     * 1, 2, or 5). If the provided value is not strictly positive, returns NaN.
     * <p>
     * NOTE: This is a fairly generic implementation for simplicity and a
     *  certain degree of automation, meant to complement existing methods in
     *  {@link StrictMath}. If you need more control, use the methods in this
     *  library's {@link XPrecision} class, which wrap the ones from Hipparchus.
     * </p>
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
