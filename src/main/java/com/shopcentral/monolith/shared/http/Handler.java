package com.shopcentral.monolith.shared.http;

/**
 * Handles one request. Return the response body, which is written as JSON with status 200, or a
 * {@link Response} to choose the status. Throw {@link HttpProblem} for an error the client should see.
 */
@FunctionalInterface
public interface Handler {

    Object handle(Request request) throws Exception;
}
