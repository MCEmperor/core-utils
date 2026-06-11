package org.mcemperor.util;

import java.math.BigInteger;
import java.util.stream.Stream;

/**
 * Represents a generic mathematical range defined by two comparable points.
 * <p>
 * The interface is designed for self-referential generics, allowing methods to accept or return the specific subtype of
 * Range, enabling fluid and consistent range operations.
 *
 * @param <S> The specific type of the Range implementation. This parameter ensures that methods operating on other
 * ranges can accept the exact same range type, maintaining type safety and consistency (the "Self-Referential Type" or
 * "F-Bounded Polymorphism"). It must extend {@code Range<S, T>}.
 * @param <T> The type of the points that define the boundaries of the range. This type must implement {@code
 * Comparable<T>} so that the boundaries can be logically ordered and compared, for example, {@code Integer} or {@code
 * LocalDate}
 */
public interface Range<S extends Range<S, T>, T extends Comparable<? super T>> {

    /**
     * Checks if this range "touches" or "abuts" the provided other range.
     * <p>
     * Two ranges are considered to touch if they either overlap or meet at a single, exclusive point without
     * overlapping. This definition often means that the exclusive end of one range is equal to the exclusive start of
     * the other, or vice-versa.
     * <p>
     * For example, the closed integer range <em>[1, 5]</em> touches the closed range <em>[6, 8]</em> because the
     * integers 5 and 6 are consecutive.
     * <p>
     * Note: Implementations must precisely define what constitutes "touching" based on their inclusion/exclusion logic
     * for the start and end points.
     *
     * @param other The other range of the same specific type {@code S} to check for adjacency.
     * @return {@code true} if this range and the {@code other} range are adjacent but do not overlap;
     * {@code false} otherwise
     */
    boolean touches(S other);

    /**
     * Returns whether the provided value lies within this range.
     *
     * @param value The value to test.
     * @return {@code true} if the value lies within this range, {@code false} otherwise.
     */
    default boolean spans(T value) {
        return (lowerBound() == null || lowerBound().compareTo(value) <= 0)
            && (upperBound() == null || upperBound().compareTo(value) >= 0);
    }

    /**
     * Returns whether this range completely spans, that is, completely covers, the provided range.
     *
     * @param other The other range to check.
     * @return {@code true} if this range completely spans the given range, {@code false} otherwise.
     */
    default boolean spans(S other) {
        return spans(other.lowerBound()) && spans(other.upperBound());
    }

    /**
     * Returns a stream consisting of all elements within this range.
     *
     * @return The stream of elements within this range.
     */
    Stream<T> stream();

    /**
     * Shifts the range with the given distance.
     * <p>
     * If the number is positive, then the range is shifted to the right. If the number is negative, then the range is
     * shifted to the left. If the distance is zero, then no adjustments to the range are made.
     *
     * @param distance The distance to shift.
     * @return A new range of type {@code S} with the adjusted values.
     */
    S shift(BigInteger distance);

    /**
     * Returns the lower bound of this range, or {@code null} if it has none.
     *
     * @return The lower bound, possibly null.
     */
    T lowerBound();

    /**
     * Returns the upper bound of this range, or {@code null} if it has none.
     *
     * @return The upper bound, possibly null.
     */
    T upperBound();

    /**
     * Returns the size of this range.
     * <p>
     * If the range has no lower or upper bound, this method returns {@code null}.
     *
     * @return The size.
     */
    BigInteger size();
}
