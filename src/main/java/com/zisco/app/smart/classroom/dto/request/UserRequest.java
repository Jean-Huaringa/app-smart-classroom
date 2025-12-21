package com.zisco.app.smart.classroom.dto.request;

public record UserRequest(
        Long id,
        Long roleId,
        String firebaseUid,
        Long institutionId,
        String name,
        String email,
        String password,
        String photoUrl
) {
}
