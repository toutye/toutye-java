package com.toutye;

import com.toutye.model.Conversation;
import com.toutye.model.ConversationList;
import com.toutye.model.ConversationWithMessages;
import com.toutye.param.ConversationGetParams;
import com.toutye.param.ConversationHandoverParams;
import com.toutye.param.ConversationListParams;
import java.util.Map;

/**
 * Conversations: {@code /v1/conversations}.
 */
public final class ConversationsService {
    private final Requester r;

    ConversationsService(Requester r) {
        this.r = r;
    }

    /**
     * One page of conversations, newest first.
     *
     * @return the answer
     */
    public ConversationList list() {
        return list(null);
    }

    /**
     * One page of conversations, newest first.
     *
     * @param params the params, or null
     * @return the answer
     */
    public ConversationList list(ConversationListParams params) {
        return r.json("GET", "/v1/conversations", params == null ? null : params.toQueryParams(), null, ConversationList.class, null);
    }

    /**
     * Every conversation, page after page, fetched as you iterate.
     *
     * @return the items
     */
    public AutoPagingIterable<Conversation> listAutoPaging() {
        return listAutoPaging(null);
    }

    /**
     * Every conversation matching the filters, page after page, fetched as you iterate.
     *
     * @param params filters, or null
     * @return the items
     */
    public AutoPagingIterable<Conversation> listAutoPaging(ConversationListParams params) {
        ConversationListParams p = params == null ? ConversationListParams.builder().build() : params;
        return new AutoPagingIterable<>((before, beforeId) -> {
            Map<String, String> q = p.toQueryParams();
            Paging.setCursor(q, before, beforeId);
            ConversationList page = r.json("GET", "/v1/conversations", q, null, ConversationList.class, null);
            return new AutoPagingIterable.Page<>(page.getData(), page.hasMore());
        }, p.getBefore(), p.getBeforeId(), Conversation::getCreatedAt, Conversation::getId);
    }

    /**
     * A conversation with its latest messages.
     *
     * @param id the id
     * @return the answer
     */
    public ConversationWithMessages get(String id) {
        return get(id, null);
    }

    /**
     * A conversation with its latest messages.
     *
     * @param id the id
     * @param params the params, or null
     * @return the answer
     */
    public ConversationWithMessages get(String id, ConversationGetParams params) {
        return r.json("GET", "/v1/conversations/" + Requester.id(id), params == null ? null : params.toQueryParams(), null, ConversationWithMessages.class, null);
    }

    /**
     * Closes a conversation.
     *
     * @param id the id
     * @return the answer
     */
    public Conversation close(String id) {
        return close(id, null);
    }

    /**
     * Closes a conversation. With request options (an idempotency key makes it safe to retry).
     *
     * @param id the id
     * @param options the options, or null
     * @return the answer
     */
    public Conversation close(String id, RequestOptions options) {
        return r.json("POST", "/v1/conversations/" + Requester.id(id) + "/close", null, null, Conversation.class, Paging.key(options));
    }

    /**
     * Hands a conversation to your team.
     *
     * @param id the id
     * @return the answer
     */
    public Conversation handover(String id) {
        return handover(id, null);
    }

    /**
     * Hands a conversation to your team.
     *
     * @param id the id
     * @param params the params, or null
     * @return the answer
     */
    public Conversation handover(String id, ConversationHandoverParams params) {
        return handover(id, params, null);
    }

    /**
     * Hands a conversation to your team. With request options (an idempotency key makes it safe to retry).
     *
     * @param id the id
     * @param params the params, or null
     * @param options the options, or null
     * @return the answer
     */
    public Conversation handover(String id, ConversationHandoverParams params, RequestOptions options) {
        return r.json("POST", "/v1/conversations/" + Requester.id(id) + "/handover", null, params == null ? ConversationHandoverParams.builder().build() : params, Conversation.class, Paging.key(options));
    }
}
