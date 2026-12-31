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
 * General methods for working with trigonometry, such as transcendental
 * functions not included in the standard Math classes (secant, cotangent,
 * cosecant). Such functions are too specific to trigonometry to include in
 * {@link XMath}. This functionality is not considered to be Euclidean Geometry
 * so it belongs here, and is subject to change if better solutions are found.
 */
public final class Trigonometry {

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

    /**
     * The default constructor is disabled, as this is a static utilities class.
     */
    private Trigonometry() {
    }

    // Trigonometric functions.
    public static double sec( final double x ) {
        // TODO: Also check for non-computable values by first unwrapping the
        //  period of the angle.
        if ( !Double.isFinite( x ) ) {
            return Double.NaN;
        }

        final double cosx = StrictMath.cos( x );
        if ( cosx == 0.0d ) {
            return Double.NaN;
        }

        return 1.0d / cosx;
    }

    public static double cot( final double x ) {
        // TODO: Also check for non-computable values by first unwrapping the
        //  period of the angle.
        if ( !Double.isFinite( x ) ) {
            return Double.NaN;
        }

        final double tanx = StrictMath.tan( x );
        if ( tanx == 0.0d ) {
            return Double.NaN;
        }

        return 1.0d / tanx;
    }

    public static double csc( final double x ) {
        // TODO: Also check for non-computable values by first unwrapping the
        //  period of the angle.
        if ( !Double.isFinite( x ) ) {
            return Double.NaN;
        }

        final double sinx = StrictMath.sin( x );
        if ( sinx == 0.0d ) {
            return Double.NaN;
        }

        return 1.0d / StrictMath.sin( x );
    }

    // Return the function sinc(x), where sinc(x) is defined as sin(x) / x.
    public static double sinc( final double x ) {
        return ( StrictMath.abs( x ) < 1.0e-30 )
               ? 1.0d
               : StrictMath.sin( x ) / x;
    }
}
