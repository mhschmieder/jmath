/*
 * MIT License
 *
 * Copyright (c) 2026, 2027 Mark Schmieder. All rights reserved.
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
 * This file is part of the jcommons Library
 *
 * You should have received a copy of the MIT License along with the jcommons
 * Library. If not, see <https://opensource.org/licenses/MIT>.
 *
 * Project: https://github.com/mhschmieder/jcommons
 */
package com.mhschmieder.jmath.random;

import org.apache.commons.rng.UniformRandomProvider;
import org.apache.commons.rng.core.source32.Well44497b;
import org.apache.commons.rng.sampling.distribution.BoxMullerNormalizedGaussianSampler;
import org.apache.commons.rng.sampling.distribution.SharedStateContinuousSampler;

import java.util.Collection;

/**
 * A manager for random numbers, whether using its static singleton random
 * provider instance or calling its methods that accept a preconstructed one.
 * <p>
 * This could arguably be called sa management class as it only has static
 * utility methods, but as it also has a stateful variable, it is a manager.
 */
public final class RandomNumberManager {

    /**
     * Random seed array to use for consistent results on repeat uses of any
     * available distribution model. Reset if repeatable sequence isn't wanted.
     */
    public static int[] randomSeeds;

    /**
     * Reference for random number provider, to make sure there is only one
     * instance each time an application that uses this class is invoked.
     * Otherwise, successive calls would use the same root and generally find
     * the same first random number, defeating the purpose altogether.
     * <p>
     * NOTE: We use the lazy-init approach, waiting until needed to construct.
     */
    private static UniformRandomProvider randomProvider = null;

    /**
     * The default constructor is disabled, as this is a static utilities class.
     */
    private RandomNumberManager() {
    }

    /**
     * Returns a Rayleigh-distributed Gaussian random number.
     *
     * @return a Rayleigh-distributed Gaussian random number
     */
    public static double nextRayleighRandom() {
        // NOTE: Switch to Well19937c as provider if Well44497b is too slow.
        // TODO: Review whether the random seeds get initialized somewhere, in
        //  cases where we are not provided with an already initialized random
        //  provider. This may be OK if it causes RNG to create a default seed.
        if ( randomProvider == null ) {
            randomProvider = new Well44497b( randomSeeds );
        }

        final SharedStateContinuousSampler sampler
                = BoxMullerNormalizedGaussianSampler.of( randomProvider );

        final double x = sampler.sample();
        final double y = sampler.sample();

        // NOTE: This does not follow textbook examples and should probably be
        //  replaced at some point. Apache Commons RNG doesn't have Rayleigh.
        return StrictMath.hypot( x, y );
    }

    /**
     * Returns the next random integer that is a valid collection index.
     * <p>
     * This method guarantees that we always use a valid index between zero and
     * size-1, using a uniform distribution of equal probability for each
     * index.
     *
     * @param pRandomProvider the Random instance to query for next random
     *                        integer
     * @param collection     the collection for which we need a valid index
     * @return the next random integer that is a valid collection index
     */
    public static int getRandomIndex(
            final UniformRandomProvider pRandomProvider,
            final Collection< ? > collection ) {
        return getRandomIndex( pRandomProvider, collection.size() );
    }

    /**
     * Returns the next random integer that is a valid collection index.
     * <p>
     * This method guarantees that we always use a valid index between zero and
     * size-1, using a uniform distribution of equal probability for each
     * index.
     * <p>
     * For this overload of {@code getRandomIndex()}, the collection size is
     * passed in and can be from Collection.size() or from static array length.
     * <p>
     * NOTE: The call to {@code nextInt()} on {@link UniformRandomProvider}
     *  applies the passed argument as an exclusive bound rather than an
     *  inclusive bound, so there is no need to subtract one from the
     *  collection's size.
     *
     * @param pRandomProvider the Random instance to query for next random
     *                        integer
     * @param collectionSize the size of the collection we need an index for
     * @return the next random integer that is a valid collection index
     */
    public static int getRandomIndex(
            final UniformRandomProvider pRandomProvider,
            final int collectionSize ) {
        return pRandomProvider.nextInt( collectionSize );
    }
}
