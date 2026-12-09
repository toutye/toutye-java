package com.toutye;

import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Sends one HTTP request. The default uses {@code java.net.http.HttpClient}; give your own to
 * {@link Toutye.Builder#httpTransport(HttpTransport)} for tests or a proxy.
 */
public interface HttpTransport {
    /**
     * Sends the request and returns the answer, whatever its status.
     *
     * @param request the request
     * @return the answer
     * @throws IOException when there is no answer (connection failure, timeout)
     * @throws InterruptedException when the thread is interrupted
     */
    Response send(Request request) throws IOException, InterruptedException;

    /**
     * An HTTP request.
     */
    final class Request {
        private final String method;
        private final URI uri;
        private final Map<String, String> headers;
        private final byte[] body;
        private final Duration timeout;

        /**
         * Creates a request.
         *
         * @param method the method, such as GET
         * @param uri the full address
         * @param headers the headers
         * @param body the body, or null for none
         * @param timeout the time allowed for this attempt
         */
        public Request(String method, URI uri, Map<String, String> headers, byte[] body, Duration timeout) {
            this.method = method;
            this.uri = uri;
            this.headers = Collections.unmodifiableMap(new LinkedHashMap<>(headers));
            this.body = body == null ? null : body.clone();
            this.timeout = timeout;
        }

        /**
         * The method.
         *
         * @return the method
         */
        public String getMethod() {
            return method;
        }

        /**
         * The full address, query included.
         *
         * @return the address
         */
        public URI getUri() {
            return uri;
        }

        /**
         * The headers.
         *
         * @return an unmodifiable map
         */
        public Map<String, String> getHeaders() {
            return headers;
        }

        /**
         * A header, looked up without regard to case.
         *
         * @param name the header name
         * @return the value, or null
         */
        public String header(String name) {
            for (Map.Entry<String, String> e : headers.entrySet()) {
                if (e.getKey().equalsIgnoreCase(name)) {
                    return e.getValue();
                }
            }
            return null;
        }

        /**
         * The body.
         *
         * @return a copy of the body, or null when there is none
         */
        public byte[] getBody() {
            return body == null ? null : body.clone();
        }

        /**
         * The time allowed for this attempt.
         *
         * @return the timeout
         */
        public Duration getTimeout() {
            return timeout;
        }
    }

    /**
     * An HTTP answer.
     */
    final class Response {
        private final int status;
        private final Map<String, List<String>> headers;
        private final byte[] body;

        /**
         * Creates an answer.
         *
         * @param status the HTTP status
         * @param headers the headers
         * @param body the body, or null for none
         */
        public Response(int status, Map<String, List<String>> headers, byte[] body) {
            this.status = status;
            this.headers = headers == null ? Collections.emptyMap() : Collections.unmodifiableMap(new LinkedHashMap<>(headers));
            this.body = body == null ? new byte[0] : body.clone();
        }

        /**
         * The HTTP status.
         *
         * @return the status
         */
        public int getStatus() {
            return status;
        }

        /**
         * The headers.
         *
         * @return an unmodifiable map
         */
        public Map<String, List<String>> getHeaders() {
            return headers;
        }

        /**
         * The first value of a header, looked up without regard to case.
         *
         * @param name the header name
         * @return the value, or null
         */
        public String header(String name) {
            for (Map.Entry<String, List<String>> e : headers.entrySet()) {
                if (e.getKey() != null && e.getKey().equalsIgnoreCase(name) && e.getValue() != null && !e.getValue().isEmpty()) {
                    return e.getValue().get(0);
                }
            }
            return null;
        }

        /**
         * The body.
         *
         * @return a copy of the body, empty when there is none
         */
        public byte[] getBody() {
            return body.clone();
        }
    }
}
