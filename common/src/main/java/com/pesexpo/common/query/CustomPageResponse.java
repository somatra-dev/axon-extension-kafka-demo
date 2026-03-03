package com.pesexpo.common.query;


import lombok.Builder;

@Builder
public record CustomPageResponse(
        Object content,
        int pageNumber,
        int pageSize,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last
) {
}
