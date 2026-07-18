package com.bellatrix.resourceserver.entity.dto;


public record ResetPasswordDto(String oldPassword, String newPassword) {

}
