package com.toutye;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

/** The default transport, on java.net.http.HttpClient. */
final class JdkHttpTransport implements HttpTransport {
    private final HttpClient client;

    JdkHttpTransport(Duration connectTimeout) {
        this.client = HttpClient.newBuilder()
            .connectTimeout(connectTimeout)
            .followRedirects(HttpClient.Redirect.NEVER)
            .build();
    }

    @Override
    public Response send(Request request) throws IOException, InterruptedException {
        byte[] body = request.getBody();
        HttpRequest.BodyPublisher publisher = body == null
            ? HttpRequest.BodyPublishers.noBody()
            : HttpRequest.BodyPublishers.ofByteArray(body);
        HttpRequest.Builder b = HttpRequest.newBuilder(request.getUri())
            .timeout(request.getTimeout())
            .method(request.getMethod(), publisher);
        for (Map.Entry<String, String> h : request.getHeaders().entrySet()) {
            b.header(h.getKey(), h.getValue());
        }
        HttpResponse<byte[]> r = client.send(b.build(), HttpResponse.BodyHandlers.ofByteArray());
        return new Response(r.statusCode(), r.headers().map(), r.body());
    }
}
