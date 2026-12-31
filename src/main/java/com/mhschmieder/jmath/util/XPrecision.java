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

import org.hipparchus.util.Precision;

import java.math.RoundingMode;

/**
 * This class provides methods that deal with more complex precision logic than
 * the standard math library's rounding methods. Many of the methods in this
 * utility class are convenience wrappers for calling Hipparchus's Precision
 * methods, which is why this class is given a unique name to simplify imports.
 */
public final class XPrecision {

    // Smallest relative spacing for doubles.
    public static final double EPSILON_SMALL = 1.110_223_024_625_15e-16;

    // Largest relative spacing for doubles.
    public static final double EPSILON_LARGE = 2.220_446_049_250_3e-16;

    /**
     * The default constructor is disabled, as this is a static utilities class.
     */
    private XPrecision() {
    }

    /**
     * Rounds a float to the specified number of decimal places.
     *
     * @param number                The float to be rounded
     * @param numberOfDecimalPlaces The number of decimal places to preserve in
     *                              rounding
     * @return A float rounded to the specified decimal place
     */
    public static float roundDecimal( final float number,
                                      final int numberOfDecimalPlaces )
            throws IllegalArgumentException {
        // Use the classroom rounding method, not the one recommended by the
        // Hipparchus library that is mostly relevant to USA-based financial
        // institutions (specifically, ROUND_EVEN from Java RoundingMode enum).
        return roundDecimal( number,
                             numberOfDecimalPlaces,
                             RoundingMode.HALF_UP );
    }

    /**
     * Rounds a float to the specified number of decimal places given a provided
     * rounding mode.
     *
     * @param number                The float to be rounded
     * @param numberOfDecimalPlaces The number of decimal places to preserve in
     *                              rounding
     * @param roundingMode          The rounding mode to use, compatible with
     *                              BigDecimal
     * @return A float rounded to the specified decimal place with specific
     *         rounding
     */
    public static float roundDecimal( final float number,
                                      final int numberOfDecimalPlaces,
                                      final RoundingMode roundingMode )
            throws IllegalArgumentException {
        // Number of digits after decimal point < 0, is invalid input, so return
        // the number unchanged.
        if ( numberOfDecimalPlaces < 0 ) {
            throw new IllegalArgumentException();
        }

        // Use Hipparchus to do the rounding, which wraps BigDecimal with safe
        // edge case detection and handling for zero decimal places, etc.
        return Precision.round( number, numberOfDecimalPlaces, roundingMode );
    }

    /**
     * Rounds a double to the specified number of decimal places.
     *
     * @param number                The double to be rounded
     * @param numberOfDecimalPlaces The number of decimal places to preserve in
     *                              rounding
     * @return A double rounded to the specified decimal place
     */
    public static double roundDecimal( final double number,
                                       final int numberOfDecimalPlaces )
            throws IllegalArgumentException {
        // Use the classroom rounding method, not the one recommended by the
        // Hipparchus library that is mostly relevant to USA-based financial
        // institutions (specifically, ROUND_EVEN from Java RoundingMode enum).
        return roundDecimal( number,
                             numberOfDecimalPlaces,
                             RoundingMode.HALF_UP );
    }

    /**
     * Rounds a double to the specified number of decimal places given a
     * provided rounding mode.
     *
     * @param number                The double to be rounded
     * @param numberOfDecimalPlaces The number of decimal places to preserve in
     *                              rounding
     * @param roundingMode          The rounding mode to use, compatible with
     *                              BigDecimal
     * @return A double rounded to the specified decimal place with specific
     *         rounding
     */
    public static double roundDecimal( final double number,
                                       final int numberOfDecimalPlaces,
                                       final RoundingMode roundingMode )
            throws IllegalArgumentException {
        // Number of digits after decimal point < 0, is invalid input, so return
        // the number unchanged.
        if ( numberOfDecimalPlaces < 0 ) {
            throw new IllegalArgumentException();
        }

        // Use Hipparchus to do the rounding, which wraps BigDecimal with safe
        // edge case detection and handling for zero decimal places, etc.
        return Precision.round( number, numberOfDecimalPlaces, roundingMode );
    }

    /**
     * Rounds up a float to the specified number of decimal places.
     *
     * @param number                The float to be rounded
     * @param numberOfDecimalPlaces The number of decimal places to preserve in
     *                              rounding
     * @return A float rounded up to the specified decimal place
     */
    public static float roundUpDecimal( final float number,
                                        final int numberOfDecimalPlaces )
            throws IllegalArgumentException {
        return roundDecimal( number,
                             numberOfDecimalPlaces,
                             RoundingMode.UP );
    }

    /**
     * Rounds up a double to the specified number of decimal places.
     *
     * @param number                The double to be rounded
     * @param numberOfDecimalPlaces The number of decimal places to preserve in
     *                              rounding
     * @return A double rounded up to the specified decimal place
     */
    public static double roundUpDecimal( final double number,
                                         final int numberOfDecimalPlaces )
            throws IllegalArgumentException {
        return roundDecimal( number,
                             numberOfDecimalPlaces,
                             RoundingMode.UP );
    }

    /**
     * Rounds down a float to the specified number of decimal places.
     *
     * @param number                The float to be rounded
     * @param numberOfDecimalPlaces The number of decimal places to preserve in
     *                              rounding
     * @return A float rounded down to the specified decimal place
     */
    public static float roundDownDecimal( final float number,
                                          final int numberOfDecimalPlaces )
            throws IllegalArgumentException {
        return roundDecimal( number,
                             numberOfDecimalPlaces,
                             RoundingMode.DOWN );
    }

    /**
     * Rounds down a double to the specified number of decimal places.
     *
     * @param number                The double to be rounded
     * @param numberOfDecimalPlaces The number of decimal places to preserve in
     *                              rounding
     * @return A double rounded down to the specified decimal place
     */
    public static double roundDownDecimal( final double number,
                                           final int numberOfDecimalPlaces )
            throws IllegalArgumentException {
        return roundDecimal( number,
                             numberOfDecimalPlaces,
                             RoundingMode.DOWN );
    }

    // Return the number of fractional digits required to display the given
    // number. No number larger than 16 is returned (if more than 16 digits are
    // required, 16 is returned).
    public static int getNumberOfFractionalDigits( final double num ) {
        int numdigits = 0;
        double numAdjusted = num;
        while ( ( numdigits <= 15 ) && ( numAdjusted != StrictMath.floor(
                numAdjusted ) ) ) {
            numAdjusted *= 10.0d;
            numdigits += 1;
        }
        return numdigits;
    }

    // Return the number of integer digits required to display the given number.
    // No number larger than 16 is returned (if more than 16 digits are
    // required, 16 is returned).
    public static int getNumberOfIntegerDigits( final double num ) {
        int numdigits = 0;
        double numAdjusted = num;
        while ( ( numdigits <= 15 ) && ( ( int ) numAdjusted != 0.0 ) ) {
            numAdjusted /= 10.0d;
            numdigits += 1;
        }
        return numdigits;
    }

    /**
     * Returns a step size that is discretized according to the initial value's
     * nearest power of ten. This method is typically used for determining grid
     * line resolution for views and charts. It is a bit of a placeholder hack.
     *
     * @param initialStepSize The initial non-discretized step size to
     *                        discretize
     * @return A step size that is discretized according to an initial value's
     *         nearest power of ten
     */
    public static double getDecimalStepSize( final double initialStepSize ) {
        double discretizedStepSize = 0.000_000_000_1d;

        if ( initialStepSize > 1_000.0d ) {
            discretizedStepSize = discretize( initialStepSize,
                                              1_000.0d );
        }
        else if ( initialStepSize > 100.0d ) {
            discretizedStepSize = discretize( initialStepSize,
                                              100.0d );
        }
        else if ( initialStepSize > 10.0d ) {
            discretizedStepSize = discretize( initialStepSize, 10.0d );
        }
        else if ( initialStepSize > 1.0d ) {
            discretizedStepSize = discretize( initialStepSize, 1.0d );
        }
        else if ( initialStepSize > 0.1d ) {
            discretizedStepSize = discretize( initialStepSize, 0.1d );
        }
        else if ( initialStepSize > 0.01d ) {
            discretizedStepSize = discretize( initialStepSize, 0.01d );
        }
        else if ( initialStepSize > 0.001d ) {
            discretizedStepSize = discretize( initialStepSize,
                                              0.001d );
        }
        else if ( initialStepSize > 0.000_1d ) {
            discretizedStepSize = discretize( initialStepSize, 0.000_1d );
        }
        else if ( initialStepSize > 0.000_01d ) {
            discretizedStepSize = discretize( initialStepSize,
                                              0.000_01d );
        }
        else if ( initialStepSize > 0.000_001d ) {
            discretizedStepSize = discretize( initialStepSize,
                                              0.000_001d );
        }
        else if ( initialStepSize > 0.000_000_1d ) {
            discretizedStepSize = discretize( initialStepSize,
                                              0.000_000_1d );
        }
        else if ( initialStepSize > 0.000_000_01d ) {
            discretizedStepSize = discretize( initialStepSize,
                                              0.000_000_01d );
        }
        else if ( initialStepSize > 0.000_000_001d ) {
            discretizedStepSize = discretize( initialStepSize,
                                              0.000_000_001d );
        }
        else if ( initialStepSize > 0.000_000_000_1d ) {
            discretizedStepSize = discretize( initialStepSize,
                                              0.000_000_000_1d );
        }

        return discretizedStepSize;
    }

    /**
     * Discretizes a float to the nearest multiple of a given multiplier.
     *
     * @param number     The float to be discretized
     * @param multiplier The multiplier to use for discretization
     * @return The nearest multiple of a given multiplier to a specified float
     */
    public static float discretize( final float number,
                                    final float multiplier ) {
        if ( multiplier == 0.0f ) {
            return number;
        }

        return multiplier * StrictMath.round( number / multiplier );
    }

    /**
     * Discretizes a double to the nearest multiple of a given multiplier.
     *
     * @param number     The double to be discretized
     * @param multiplier The multiplier to use for discretization
     * @return The nearest multiple of a given multiplier to a specified double
     */
    public static double discretize( final double number,
                                     final double multiplier ) {
        if ( multiplier == 0.0d ) {
            return number;
        }

        return multiplier * StrictMath.round( number / multiplier );
    }

    /**
     * Discretizes a float to the next highest multiple of a given multiplier.
     *
     * @param number     The float to be discretized
     * @param multiplier The multiplier to use for discretization
     * @return The next highest multiple of a given multiplier to a specified
     *         float
     */
    public static float discretizeUp( final float number,
                                      final float multiplier ) {
        if ( multiplier == 0.0f ) {
            return number;
        }

        return ( float ) ( multiplier * StrictMath.ceil( number / multiplier ) );
    }

    /**
     * Discretizes a double to the next highest multiple of a given multiplier.
     *
     * @param number     The double to be discretized
     * @param multiplier The multiplier to use for discretization
     * @return The next highest multiple of a given multiplier to a specified
     *         double
     */
    public static double discretizeUp( final double number,
                                       final double multiplier ) {
        if ( multiplier == 0.0d ) {
            return number;
        }

        return multiplier * StrictMath.ceil( number / multiplier );
    }

    /**
     * Discretizes a float to the next lowest multiple of a given multiplier.
     *
     * @param number     The float to be discretized
     * @param multiplier The multiplier to use for discretization
     * @return The next lowest multiple of a given multiplier to a specified
     *         float
     */
    public static float discretizeDown( final float number,
                                        final float multiplier ) {
        if ( multiplier == 0.0f ) {
            return number;
        }

        return ( float ) ( multiplier * StrictMath.floor( number / multiplier ) );
    }

    /**
     * Discretizes a double to the next lowest multiple of a given multiplier.
     *
     * @param number     The double to be discretized
     * @param multiplier The multiplier to use for discretization
     * @return The next lowest multiple of a given multiplier to a specified
     *         double
     */
    public static double discretizeDown( final double number,
                                         final double multiplier ) {
        if ( multiplier == 0.0d ) {
            return number;
        }

        return multiplier * StrictMath.floor( number / multiplier );
    }
}
