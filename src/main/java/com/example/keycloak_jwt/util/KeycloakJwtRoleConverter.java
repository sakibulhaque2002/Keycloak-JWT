package com.example.keycloak_jwt.util;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

public class KeycloakJwtRoleConverter implements Converter<Jwt, Collection<GrantedAuthority>> {

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        Object realmAccess = jwt.getClaim("realm_access");
        if (realmAccess instanceof java.util.Map) {
            java.util.Map<?,?> realm = (java.util.Map<?,?>) realmAccess;
            Object roles = realm.get("roles");
            if (roles instanceof List) {
                @SuppressWarnings("unchecked")
                List<String> roleNames = (List<String>) roles;
                return roleNames.stream()
                        .map(r -> new SimpleGrantedAuthority("ROLE_" + r.toUpperCase()))
                        .collect(Collectors.toList());
            }
        }
        return Collections.emptyList();
    }
}
