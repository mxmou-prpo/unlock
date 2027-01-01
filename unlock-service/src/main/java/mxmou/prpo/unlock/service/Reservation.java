package mxmou.prpo.unlock.service;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

public class Reservation {
    public String id;

    @JsonProperty("user_id")
    public String userId;

    public int room;

    @JsonProperty("date_from")
    public OffsetDateTime dateFrom;

    @JsonProperty("date_to")
    public OffsetDateTime dateTo;
}
