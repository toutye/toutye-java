package com.toutye.param;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A location message's content.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class LocationContent {
    @JsonProperty("latitude")
    private final Double latitude;
    @JsonProperty("longitude")
    private final Double longitude;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("address")
    private final String address;

    private LocationContent(Builder b) {
        this.latitude = b.latitude;
        this.longitude = b.longitude;
        this.name = b.name;
        this.address = b.address;
    }

    /**
     * A new builder.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder holding these values, to make a changed copy.
     *
     * @return the builder
     */
    public Builder toBuilder() {
        return new Builder()
            .latitude(latitude)
            .longitude(longitude)
            .name(name)
            .address(address);
    }

    /**
     * A location with no name or address.
     *
     * @param latitude the latitude
     * @param longitude the longitude
     * @return the content
     */
    public static LocationContent of(double latitude, double longitude) {
        return builder().latitude(latitude).longitude(longitude).build();
    }

    /**
     * Latitude.
     *
     * @return the latitude, or null when unset
     */
    public Double getLatitude() {
        return latitude;
    }

    /**
     * Longitude.
     *
     * @return the longitude, or null when unset
     */
    public Double getLongitude() {
        return longitude;
    }

    /**
     * The place's name.
     *
     * @return the name, or null when unset
     */
    public String getName() {
        return name;
    }

    /**
     * The place's address.
     *
     * @return the address, or null when unset
     */
    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "LocationContent{" + "latitude=" + latitude + ", " + "longitude=" + longitude + ", " + "name=" + name + ", " + "address=" + address + "}";
    }

    /**
     * Builds {@link LocationContent}.
     */
    public static final class Builder {
        private Double latitude;
        private Double longitude;
        private String name;
        private String address;

        private Builder() {
        }

        /**
         * Latitude.
         *
         * @param latitude the value, or null to unset
         * @return this builder
         */
        public Builder latitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }

        /**
         * Longitude.
         *
         * @param longitude the value, or null to unset
         * @return this builder
         */
        public Builder longitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }

        /**
         * The place's name.
         *
         * @param name the value, or null to unset
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The place's address.
         *
         * @param address the value, or null to unset
         * @return this builder
         */
        public Builder address(String address) {
            this.address = address;
            return this;
        }

        /**
         * Builds the params.
         *
         * @return the params
         */
        public LocationContent build() {
            return new LocationContent(this);
        }
    }
}
