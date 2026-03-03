package com.pesexpo.common.valueobject;

import lombok.Builder;import java.util.UUID;

@Builder
public record CustomerId (
        UUID value
){
    @Override
    public String toString() {
        return value.toString();
    }
}
