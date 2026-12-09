package com.toutye.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The price of one message.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class PriceQuote {
    @JsonProperty("currency")
    private String currency;
    @JsonProperty("country")
    private String country;
    @JsonProperty("market")
    private String market;
    @JsonProperty("category")
    private String category;
    @JsonProperty("free")
    private boolean free;
    @JsonProperty("priceMicros")
    private long priceMicros;

    private PriceQuote() {
    }

    /**
     * Your wallet currency.
     *
     * @return the currency
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * The recipient's country, from the phone.
     *
     * @return the country
     */
    public String getCountry() {
        return country;
    }

    /**
     * Meta's pricing market; null when the message is free.
     *
     * @return the market
     */
    public String getMarket() {
        return market;
    }

    /**
     * The category.
     *
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * The free.
     *
     * @return the free
     */
    public boolean isFree() {
        return free;
    }

    /**
     * What your wallet is charged for one message, in micros.
     *
     * @return the priceMicros
     */
    public long getPriceMicros() {
        return priceMicros;
    }

    @Override
    public String toString() {
        return "PriceQuote{" + "currency=" + currency + ", " + "country=" + country + ", " + "market=" + market + ", " + "category=" + category + ", " + "free=" + free + ", " + "priceMicros=" + priceMicros + "}";
    }
}
