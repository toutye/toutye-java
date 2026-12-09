package com.toutye;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** A transport that answers from a queue and records every request. */
final class FakeTransport implements HttpTransport {
    final List<Request> requests = new ArrayList<>();
    private final Deque<Object> answers = new ArrayDeque<>();

    FakeTransport reply(int status, String body, String... headers) {
        Map<String, List<String>> h = new LinkedHashMap<>();
        for (int i = 0; i + 1 < headers.length; i += 2) {
            h.put(headers[i], Collections.singletonList(headers[i + 1]));
        }
        answers.add(new Response(status, h, body == null ? null : body.getBytes(StandardCharsets.UTF_8)));
        return this;
    }

    FakeTransport fail(IOException e) {
        answers.add(e);
        return this;
    }

    @Override
    public Response send(Request request) throws IOException {
        requests.add(request);
        Object a = answers.poll();
        if (a == null) {
            throw new AssertionError("no answer queued for " + request.getMethod() + " " + request.getUri());
        }
        if (a instanceof IOException) {
            throw (IOException) a;
        }
        return (Response) a;
    }

    Request last() {
        return requests.get(requests.size() - 1);
    }

    String lastBody() {
        byte[] b = last().getBody();
        return b == null ? null : new String(b, StandardCharsets.UTF_8);
    }

    /** A client on this transport that records its waits instead of sleeping. */
    Toutye client(List<Duration> waits) {
        return Toutye.builder().apiKey("tk_test_123").baseUrl("https://api.example.test/").httpTransport(this)
            .sleeper(waits::add).random(() -> 1.0).env(k -> null).build();
    }
}
