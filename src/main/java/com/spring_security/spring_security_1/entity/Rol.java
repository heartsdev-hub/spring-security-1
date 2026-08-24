package com.spring_security.spring_security_1.entity;

import java.util.Set;

public enum Rol {
    ADMINISRADOR(
            Set.of(
                    Permission.USUARIO_READ,
                    Permission.USUARIO_CREATE,
                    Permission.USUARIO_UPDATE,
                    Permission.USUARIO_DELETE,

                    Permission.CATEGORIA_READ,
                    Permission.CATEGORIA_CREATE,
                    Permission.CATEGORIA_UPDATE,
                    Permission.CATEGORIA_DELETE,

                    Permission.PRODUCTO_READ,
                    Permission.PRODUCTO_CREATE,
                    Permission.PRODUCTO_UPDATE,
                    Permission.PRODUCTO_DELETE
            )
    ),
    USER(
            Set.of(
                    Permission.USUARIO_READ,
                    Permission.CATEGORIA_READ
            )
    );

    private final Set<Permission> permissions;

    Rol(Set<Permission> permissions) {
        this.permissions = permissions;
    }
    public Set<Permission> getPermissions(){
        return permissions;
    }
}
