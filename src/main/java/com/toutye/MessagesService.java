package com.toutye;

import com.toutye.model.BatchAnswer;
import com.toutye.model.Message;
import com.toutye.model.MessageList;
import com.toutye.param.MessageListParams;
import com.toutye.param.MessageSendBatchParams;
import com.toutye.param.MessageSendParams;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Messages: {@code /v1/messages}.
 */
public final class MessagesService {
    private final Requester r;

    MessagesService(Requester r) {
        this.r = r;
    }

    /**
     * Sends a message (or schedules it). Always sends an Idempotency-Key, so it is safe to retry.
     *
     * @param params the message
     * @return the message, queued
     */
    public Message send(MessageSendParams params) {
        return send(params, null);
    }

    /**
     * Sends a message with request options. The Idempotency-Key is the option's key, else the
     * params' idempotencyKey, else a new random one.
     *
     * @param params the message
     * @param options the options, or null
     * @return the message, queued
     */
    public Message send(MessageSendParams params, RequestOptions options) {
        Objects.requireNonNull(params, "params");
        String key = options != null && options.getIdempotencyKey() != null ? options.getIdempotencyKey()
            : params.getIdempotencyKey() != null ? params.getIdempotencyKey()
            : UUID.randomUUID().toString();
        return r.json("POST", "/v1/messages", null, params, Message.class, key);
    }

    /**
     * Sends many messages in one request, with an Idempotency-Key header (a new one unless given in
     * the options). Each message without an idempotencyKey also gets a new one, so the batch is
     * safe to retry.
     *
     * @param params the messages
     * @return what was accepted and refused
     */
    public BatchAnswer sendBatch(MessageSendBatchParams params) {
        return sendBatch(params, null);
    }

    /**
     * Sends many messages in one request, with request options.
     *
     * @param params the messages
     * @param options the options, or null
     * @return what was accepted and refused
     */
    public BatchAnswer sendBatch(MessageSendBatchParams params, RequestOptions options) {
        Objects.requireNonNull(params, "params");
        List<MessageSendParams> keyed = new ArrayList<>();
        if (params.getMessages() != null) {
            for (MessageSendParams m : params.getMessages()) {
                keyed.add(m == null || m.getIdempotencyKey() != null ? m
                    : m.toBuilder().idempotencyKey(UUID.randomUUID().toString()).build());
            }
        }
        MessageSendBatchParams body = params.getMessages() == null ? params : params.toBuilder().messages(keyed).build();
        String key = options != null && options.getIdempotencyKey() != null ? options.getIdempotencyKey() : UUID.randomUUID().toString();
        return r.json("POST", "/v1/messages/batch", null, body, BatchAnswer.class, key);
    }

    /**
     * One page of messages, newest first.
     *
     * @return the page
     */
    public MessageList list() {
        return list(null);
    }

    /**
     * One page of messages, newest first.
     *
     * @param params filters, or null
     * @return the page
     */
    public MessageList list(MessageListParams params) {
        return r.json("GET", "/v1/messages", params == null ? null : params.toQueryParams(), null, MessageList.class, null);
    }

    /**
     * Every message, page after page, fetched as you iterate.
     *
     * @return the messages
     */
    public AutoPagingIterable<Message> listAutoPaging() {
        return listAutoPaging(null);
    }

    /**
     * Every message matching the filters, page after page, fetched as you iterate.
     *
     * @param params filters, or null
     * @return the messages
     */
    public AutoPagingIterable<Message> listAutoPaging(MessageListParams params) {
        MessageListParams p = params == null ? MessageListParams.builder().build() : params;
        return new AutoPagingIterable<>((before, beforeId) -> {
            Map<String, String> q = p.toQueryParams();
            Paging.setCursor(q, before, beforeId);
            MessageList page = r.json("GET", "/v1/messages", q, null, MessageList.class, null);
            return new AutoPagingIterable.Page<>(page.getData(), page.hasMore());
        }, p.getBefore(), p.getBeforeId(), Message::getCreatedAt, Message::getId);
    }

    /**
     * A message.
     *
     * @param id the message id
     * @return the message
     */
    public Message get(String id) {
        return r.json("GET", "/v1/messages/" + Requester.id(id), null, null, Message.class, null);
    }

    /**
     * Cancels a scheduled or queued message.
     *
     * @param id the message id
     * @return the message
     */
    public Message cancel(String id) {
        return cancel(id, null);
    }

    /**
     * Cancels a scheduled or queued message, with request options.
     *
     * @param id the message id
     * @param options the options, or null
     * @return the message
     */
    public Message cancel(String id, RequestOptions options) {
        return r.json("POST", "/v1/messages/" + Requester.id(id) + "/cancel", null, null, Message.class, Paging.key(options));
    }

    /**
     * Erases a message's content.
     *
     * @param id the message id
     * @return the message
     */
    public Message erase(String id) {
        return r.json("DELETE", "/v1/messages/" + Requester.id(id), null, null, Message.class, null);
    }
}
