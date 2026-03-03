package com.pesexpo.common.valueobject;

import lombok.Builder;

@Builder
public record EventHistory(
        Class<?> payloadType,
        Object payload
) {}