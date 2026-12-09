package com.toutye;

import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * Every item of a list, page after page, fetched lazily as you iterate. Each call to
 * {@link #iterator()} starts again from the first page.
 *
 * @param <T> the item type
 */
public final class AutoPagingIterable<T> implements Iterable<T> {
    private final Function<Instant, List<T>> fetch;
    private final Instant start;
    private final Function<T, Instant> cursor;

    AutoPagingIterable(Function<Instant, List<T>> fetch, Instant start, Function<T, Instant> cursor) {
        this.fetch = fetch;
        this.start = start;
        this.cursor = cursor;
    }

    /**
     * The items as a sequential, lazy stream.
     *
     * @return the stream
     */
    public Stream<T> stream() {
        return StreamSupport.stream(spliterator(), false);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Instant before = start;
            private Iterator<T> page;
            private T last;
            private boolean done;

            @Override
            public boolean hasNext() {
                while (!done && (page == null || !page.hasNext())) {
                    if (page != null) {
                        Instant next = last == null ? null : cursor.apply(last);
                        if (next == null || Objects.equals(next, before)) {
                            done = true;
                            break;
                        }
                        before = next;
                    }
                    List<T> items = fetch.apply(before);
                    if (items == null || items.isEmpty()) {
                        done = true;
                        break;
                    }
                    page = items.iterator();
                }
                return !done;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                last = page.next();
                return last;
            }
        };
    }
}
