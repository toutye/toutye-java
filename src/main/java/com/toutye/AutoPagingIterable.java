package com.toutye;

import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.BiFunction;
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
    private final BiFunction<Instant, String, List<T>> fetch;
    private final Instant startBefore;
    private final String startBeforeId;
    private final Integer limit;
    private final Function<T, Instant> time;
    private final Function<T, String> id;

    AutoPagingIterable(BiFunction<Instant, String, List<T>> fetch, Instant startBefore, String startBeforeId, Integer limit,
                       Function<T, Instant> time, Function<T, String> id) {
        this.fetch = fetch;
        this.startBefore = startBefore;
        this.startBeforeId = startBeforeId;
        this.limit = limit;
        this.time = time;
        this.id = id;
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
            private Instant before = startBefore;
            private String beforeId = startBeforeId;
            private Iterator<T> page;
            private T last;
            private boolean lastPage;
            private boolean done;

            @Override
            public boolean hasNext() {
                while (!done && (page == null || !page.hasNext())) {
                    if (page != null) {
                        if (lastPage || last == null) {
                            done = true;
                            break;
                        }
                        Instant nextBefore = time.apply(last);
                        String nextId = id.apply(last);
                        // Safety guard: a cursor that does not move would loop forever.
                        if (nextBefore == null || (Objects.equals(nextBefore, before) && Objects.equals(nextId, beforeId))) {
                            done = true;
                            break;
                        }
                        before = nextBefore;
                        beforeId = nextId;
                    }
                    List<T> items = fetch.apply(before, beforeId);
                    if (items == null || items.isEmpty()) {
                        done = true;
                        break;
                    }
                    lastPage = limit != null && items.size() < limit;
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
