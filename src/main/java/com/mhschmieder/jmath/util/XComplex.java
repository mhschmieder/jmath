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

import org.hipparchus.complex.Complex;

/**
 * This class provides methods that are missing from Hipparchus Complex, such as
 * the direct cpopy of one Complex to another (vs. breaking it up into parts).
 */
public final class XComplex {

    /**
     * Constant representing <i><b>i</b></i>, the square root of -1.
     * <p>
     * For electrical engineers, who use the "J" terminology instead of "I".
     */
    public static final Complex J = Complex.I;

    /**
     * The default constructor is disabled, as this is a static utilities class.
     */
    private XComplex() {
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
     * Returns the phase of a {@code Complex} number. Note that this method
     * duplicates the functionality of the {@code Complex.getArgument()} method,
     * except that it allows the user to switch on that vs. making a direct call
     * to {@code StrictMath.atan2()} to be more compatible with other call to
     * StrictMath in the Real Number Domain, along with lower resolution of PI.
     * <p>
     * The "argument" of a Complex Number is also its phase, but the latter term
     * is more commonly used in physics and acoustics domains. It is the angle
     * phi between the positive real axis and the point representing the number
     * in the complex plane. This is why {@code atan2} is the general solution.
     *
     * @param z A {@link Complex} object to measure for phase
     * @param useStrictMath {@code true} if we should call StrictMath.atan2;
     *                      {@code false} if we should call Complex.getArgument
     * @return Phase of {@code Complex} object in <i>radians</i>
     */
    public static double phase( final Complex z ,
                                final boolean useStrictMath ) {
        return useStrictMath
                ? StrictMath.atan2( z.getImaginaryPart(), z.getRealPart() )
               : z.getArgument();
    }
}
