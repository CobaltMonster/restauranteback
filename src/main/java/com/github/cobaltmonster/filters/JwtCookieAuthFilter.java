package com.github.cobaltmonster.filters;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;

@Provider
public class JwtCookieAuthFilter implements ContainerRequestFilter {

    @Override
    public void filter(ContainerRequestContext ctx) {
        String cookie = ctx.getHeaderString("Cookie");
        if (cookie != null && cookie.contains("token=")) {
            String token = extract(cookie, "token");
            ctx.getHeaders().putSingle("Authorization", "Bearer " + token);
        }
    }

    private String extract(String cookie, String name) {
        for (String part : cookie.split(";")) {
            var trimmed = part.trim();
            if (trimmed.startsWith(name + "=")) {
                return trimmed.substring((name + "=").length());
            }
        }
        return null;
    }
}
