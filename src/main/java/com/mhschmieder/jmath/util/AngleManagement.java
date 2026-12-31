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
 * General methods for managing angles, such as dealing with 360 degree
 * periodicity and normalization. As such actions are not specific to
 * trigonometry or world coordinates, and are not considered part of Euclidean
 * geometry, they are given a dedicated utility class meant to provide common
 * necessary angle handling that isn't part of {@link StrictMath}.
 */
public final class AngleManagement {

    /**
     * The default constructor is disabled, as this is a static utilities class.
     */
    private AngleManagement() {
    }

    /**
     * Flip an angle to its opposite compass value, and unwrap the resulting
     * value.
     *
     * @param angleDegrees angle to flip
     * @return an angle in degrees that is flipped to its opposite compass
     *         value
     */
    public static double flipAngleDegrees( final double angleDegrees ) {
        final double flippedAngleDegrees = angleDegrees - 180.0d;

        return unwrapAngleDegrees( flippedAngleDegrees );
    }

    /**
     * Unwraps an angle to just within the inclusive-exclusive range of
     * [ 0, 360 ) degrees. A typical use is to avoid the potential ambiguity of
     * both zero and 360 degrees showing up in a coordinate set. Also use this
     * to unwrap period in any context (including trigonometry).
     * <p>
     * This method's results cannot be achieved using normalizeAngleDegrees() as
     * we could end up unnecessarily adding 360 degrees to all positive angles.
     *
     * @param angleDegrees angle to unwrap
     * @return an angle in degrees that is unwrapped to be in the [ 0, 360 )
     *         range
     */
    public static double unwrapAngleDegrees( final double angleDegrees ) {
        double unwrappedAngleDegrees = angleDegrees;

        while ( unwrappedAngleDegrees < 0.0d ) {
            unwrappedAngleDegrees += 360.0d;
        }

        while ( unwrappedAngleDegrees >= 360.0d ) {
            unwrappedAngleDegrees -= 360.0d;
        }

        return unwrappedAngleDegrees;
    }

    /**
     * Normalize an angle in a 2&pi; wide interval around a center value.
     * <p>
     * This method is needed when calculations are to stay in degrees other than
     * radians; if in radians, use Hipparchus's FastMath.normalizeAngle().
     * <p>
     * A typical use is to unwrap phase, by passing zero as the center angle.
     *
     * @param angleDegrees       angle to normalize
     * @param centerAngleDegrees center of the desired 2&pi; interval for the
     *                           result
     * @return an angle in degrees that is normalized between
     *         centerAngleDegrees-180 degrees and 180-centerAngleDegrees
     */
    public static double normalizeAngleDegrees(
            final double angleDegrees,
            final double centerAngleDegrees ) {
        double normalizedAngleDegrees = angleDegrees;

        while ( normalizedAngleDegrees < centerAngleDegrees - 180.0d ) {
            normalizedAngleDegrees += 360.0d;
        }

        while ( normalizedAngleDegrees > 180.0d - centerAngleDegrees ) {
            normalizedAngleDegrees -= 360.0d;
        }

        return normalizedAngleDegrees;
    }

    /**
     * Unwraps an angle to a specified range, as long as that range is at least
     * a full period (360 degrees). This is not the same as the standard unwrap
     * method as it isn't bound to [0, 360 ) and can include the maximum angle.
     * <p>
     * This method is most useful as enforcer of clamping and conversion or
     * normalization of user entered values in a GUI text editor or angle
     * slider.
     *
     * @param angleDegrees        angle to unwrap
     * @param minimumAngleDegrees the minimum angle to bound the period
     *                            unwrapping
     * @param maximumAngleDegrees the maximum angle to bound the period
     *                            unwrapping
     * @return an angle in degrees that is unwrapped to be in a [ min, max ]
     *         range
     */
    public static double unwrapAngleRangeDegrees(
            final double angleDegrees,
            final double minimumAngleDegrees,
            final double maximumAngleDegrees ) {
        if ( ( maximumAngleDegrees - minimumAngleDegrees ) < 360.0d ) {
            return angleDegrees;
        }

        double unwrappedAngleDegrees = angleDegrees;

        while ( unwrappedAngleDegrees < minimumAngleDegrees ) {
            unwrappedAngleDegrees += 360.0d;
        }

        while ( unwrappedAngleDegrees > maximumAngleDegrees ) {
            unwrappedAngleDegrees -= 360.0d;
        }

        return unwrappedAngleDegrees;
    }
}
