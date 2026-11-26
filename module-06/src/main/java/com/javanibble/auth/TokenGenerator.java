package com.javanibble.auth;

/** Produces new, unguessable access token values. */
@FunctionalInterface
public interface TokenGenerator {

    String newTokenValue();
}
