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

import org.apache.commons.math3.complex.Complex;

/**
 * This class provides methods that go beyond the scope of usual Math extensions
 * from well-known libraries and typically are more complex in their logic.
 */
public final class MathUtilities {

    /**
     * The default constructor is disabled, as this is a static utilities class.
     */
    private MathUtilities() {
    }

    /**
     * Returns a new {@link Complex} object from an existing {@link Complex}.
     *
     * @param z A {@link Complex} object to use for cloning
     * @return A new {@link Complex} object cloned from a reference
     *         {@link Complex}
     */
    public static Complex cloneComplex( final Complex z ) {
        return new Complex( z.getReal(), z.getImaginary() );
    }

    /**
     * Returns a new {@link Complex} as the square of a referenced
     * {@link Complex} value.
     *
     * @param z A {@link Complex} object to use for computing the square
     * @return <tt>Complex</tt> square z1 * z1
     */
    public static Complex sqrComplex( final Complex z ) {
        return new Complex( XMath.square( z.getReal() ) - XMath.square( z.getImaginary() ),
                            2.0d * ( z.getReal() * z.getImaginary() ) );
    }

    /**
     * Returns the L2 norm of a {@code Complex} number, which is the sum of the
     * squares of the real and imaginary parts.
     *
     * @param z A {@link Complex} object to use to compute the norm
     * @return a {@code double} containing the norm of the {@code Complex}
     *         number
     */
    public static double norm( final Complex z ) {
        return ( XMath.square( z.getReal() ) + XMath.square( z.getImaginary() ) );
    }

    /**
     * Returns the phase of a {@code Complex} number. Note that this method
     * duplicates the functionality of the {@code arg()} method.
     *
     * @param z A {@link Complex} object to measure for phase
     * @return Phase of <tt>Complex</tt> object in <i> radians</i>
     */
    public static double phase( final Complex z ) {
        return StrictMath.atan2( z.getImaginary(), z.getReal() );
    }

    /**
     * Compares two <code>Complex</code> values numerically according to their
     * absolute values.
     *
     * @param complex        the <code>Complex</code> value to be compared to.
     * @param anotherComplex the <code>Complex</code> to use for comparing to
     *                       the first.
     * @return the value <code>0</code> if the absolute value of the argument
     *         <code>anotherComplex</code> is equal to the absolute value of
     *         this <code>Complex</code>; a value less than <code>0</code> if
     *         the absolute value of this <code>Complex</code> is numerically
     *         less than the <code>Complex</code> argument; and as the absolute
     *         value of this <code>Complex</code> is numerically greater than
     *         the <code>Complex</code> argument. (signed comparison).
     * @see java.lang.Comparable
     */
    public static int compare( final Complex complex,
                               final Complex anotherComplex ) {
        final double thisVal = complex.abs();
        final double anotherVal = anotherComplex.abs();

        return ( Double.compare( thisVal, anotherVal ) );
    }
}
