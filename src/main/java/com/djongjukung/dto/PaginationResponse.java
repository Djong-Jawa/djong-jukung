package com.djongjukung.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class PaginationResponse<T> {

    @JsonProperty("code")
    public String code;

    @JsonProperty("message")
    public String message;

    @JsonProperty("data")
    public List<T> data;

    @JsonProperty("next_page")
    public boolean nextPage;

    @JsonProperty("current_page")
    public int currentPage;

    @JsonProperty("max_data_per_page")
    public int maxDataPerPage;

    @JsonProperty("max_page")
    public long maxPage;

    public PaginationResponse(String code, String message, List<T> data,
                               boolean nextPage, int currentPage,
                               int maxDataPerPage, long maxPage) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.nextPage = nextPage;
        this.currentPage = currentPage;
        this.maxDataPerPage = maxDataPerPage;
        this.maxPage = maxPage;
    }

    public static <T> PaginationResponse<T> success(List<T> data, int currentPage,
                                                      int maxDataPerPage, long totalCount) {
        long maxPage = (long) Math.ceil((double) totalCount / maxDataPerPage);
        boolean nextPage = currentPage < maxPage;
        return new PaginationResponse<>("00", "success", data, nextPage, currentPage, maxDataPerPage, maxPage);
    }

    public static <T> PaginationResponse<T> error(String code, String message) {
        return new PaginationResponse<>(code, message, List.of(), false, 0, 0, 0);
    }
}

