package com.shopcentral.monolith.shared.http;

/** A body with an explicit status, for the handlers that answer something other than 200. */
public record Response(int status, Object body) {

    public static Response created(Object body) {
        return new Response(201, body);
    }

    public static Response noContent() {
        return new Response(204, null);
    }
}
