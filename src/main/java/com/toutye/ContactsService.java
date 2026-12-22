package com.toutye;

import com.toutye.model.Contact;
import com.toutye.model.ContactErase;
import com.toutye.model.ContactList;
import com.toutye.param.ContactConsentParams;
import com.toutye.param.ContactCreateParams;
import com.toutye.param.ContactListParams;
import com.toutye.param.ContactUpdateParams;
import java.util.Map;

/**
 * Contacts: {@code /v1/contacts}.
 */
public final class ContactsService {
    private final Requester r;

    ContactsService(Requester r) {
        this.r = r;
    }

    /**
     * Creates a contact.
     *
     * @param params the params
     * @return the answer
     */
    public Contact create(ContactCreateParams params) {
        return create(params, null);
    }

    /**
     * Creates a contact. The API reads no idempotency key here, so the call is not retried.
     *
     * @param params the params
     * @param options the options, or null
     * @return the answer
     */
    public Contact create(ContactCreateParams params, RequestOptions options) {
        return r.json("POST", "/v1/contacts", null, params, Contact.class, null);
    }

    /**
     * One page of contacts, newest first.
     *
     * @return the answer
     */
    public ContactList list() {
        return list(null);
    }

    /**
     * One page of contacts, newest first.
     *
     * @param params the params, or null
     * @return the answer
     */
    public ContactList list(ContactListParams params) {
        return r.json("GET", "/v1/contacts", params == null ? null : params.toQueryParams(), null, ContactList.class, null);
    }

    /**
     * Every contact, page after page, fetched as you iterate.
     *
     * @return the items
     */
    public AutoPagingIterable<Contact> listAutoPaging() {
        return listAutoPaging(null);
    }

    /**
     * Every contact matching the filters, page after page, fetched as you iterate.
     *
     * @param params filters, or null
     * @return the items
     */
    public AutoPagingIterable<Contact> listAutoPaging(ContactListParams params) {
        ContactListParams p = params == null ? ContactListParams.builder().build() : params;
        return new AutoPagingIterable<>((before, beforeId) -> {
            Map<String, String> q = p.toQueryParams();
            Paging.setCursor(q, before, beforeId);
            ContactList page = r.json("GET", "/v1/contacts", q, null, ContactList.class, null);
            return new AutoPagingIterable.Page<>(page.getData(), page.hasMore());
        }, p.getBefore(), p.getBeforeId(), Contact::getCreatedAt, Contact::getId);
    }

    /**
     * A contact.
     *
     * @param id the id
     * @return the answer
     */
    public Contact get(String id) {
        return r.json("GET", "/v1/contacts/" + Requester.id(id), null, null, Contact.class, null);
    }

    /**
     * Changes a contact; what is unset stays as it is.
     *
     * @param id the id
     * @param params the params
     * @return the answer
     */
    public Contact update(String id, ContactUpdateParams params) {
        return r.json("PATCH", "/v1/contacts/" + Requester.id(id), null, params, Contact.class, null);
    }

    /**
     * Asks to erase a person's data. It is done within minutes: the event contact.erased says when.
     *
     * @param id the id
     * @return the answer
     */
    public ContactErase delete(String id) {
        return r.json("DELETE", "/v1/contacts/" + Requester.id(id), null, null, ContactErase.class, null);
    }

    /**
     * Records a contact's consent or opt-out.
     *
     * @param id the id
     * @param params the params
     * @return the answer
     */
    public Contact setConsent(String id, ContactConsentParams params) {
        return setConsent(id, params, null);
    }

    /**
     * Records a contact's consent or opt-out. The API reads no idempotency key here, so the call is not retried.
     *
     * @param id the id
     * @param params the params
     * @param options the options, or null
     * @return the answer
     */
    public Contact setConsent(String id, ContactConsentParams params, RequestOptions options) {
        return r.json("POST", "/v1/contacts/" + Requester.id(id) + "/consent", null, params, Contact.class, null);
    }
}
