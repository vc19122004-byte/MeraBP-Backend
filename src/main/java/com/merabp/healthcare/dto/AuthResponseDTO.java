package com.merabp.healthcare.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

// Null fields are omitted from JSON response
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthResponseDTO {

    private String message;
    private String accessToken;
    private String refreshToken;

    // Only present when status = NEEDS_ONBOARDING
    // Short-lived, holds Google profile, not a real session token
    private String onboardingToken;
    private String name;
    // Only present when status = NEEDS_ONBOARDING
    // Tells the frontend which screen to navigate to
    private String status;

    private LocalDateTime otpExpiresAt;

    // ── Factory methods ───────────────────────────────────────────────────────

    // Message only — e.g. "Registration successful. Please verify your email."
    public static AuthResponseDTO message(String message) {
        AuthResponseDTO dto = new AuthResponseDTO();
        dto.message = message;
        return dto;
    }

    // Access token only — e.g. password reset flow
    public static AuthResponseDTO withToken(String message, String accessToken) {
        AuthResponseDTO dto = new AuthResponseDTO();
        dto.message     = message;
        dto.accessToken = accessToken;
        return dto;
    }

    // Full token pair — normal login/register success
    public static AuthResponseDTO withTokens(String message,
                                             String accessToken,
                                             String refreshToken) {
        AuthResponseDTO dto = new AuthResponseDTO();
        dto.message      = message;
        dto.accessToken  = accessToken;
        dto.refreshToken = refreshToken;
        return dto;
    }

    public static AuthResponseDTO otp(String message, LocalDateTime otpExpiresAt) {
        AuthResponseDTO dto = new AuthResponseDTO();
        dto.message     = message;
        dto.otpExpiresAt = otpExpiresAt;
        return dto;
    }

    // Onboarding required — new Google user, needs DOB + gender + T&C
    public static AuthResponseDTO onboarding(String onboardingToken, String name) {
        AuthResponseDTO dto = new AuthResponseDTO();
        dto.status          = "NEEDS_ONBOARDING";
        dto.message         = "Please complete your profile to continue.";
        dto.onboardingToken = onboardingToken;
        dto.name = name;
        return dto;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public String getMessage()         { return message; }
    public String getAccessToken()     { return accessToken; }
    public String getRefreshToken()    { return refreshToken; }
    public String getOnboardingToken() { return onboardingToken; }
    public String getStatus()          { return status; }
    public LocalDateTime getOtpExpiresAt() { return otpExpiresAt; }
    public String getName() { return name; }


    // ── Setters ───────────────────────────────────────────────────────────────
    public void setMessage(String message)               { this.message = message; }
    public void setAccessToken(String accessToken)       { this.accessToken = accessToken; }
    public void setRefreshToken(String refreshToken)     { this.refreshToken = refreshToken; }
    public void setOnboardingToken(String token)         { this.onboardingToken = token; }
    public void setStatus(String status)                 { this.status = status; }
    public void setOtpExpiresAt(LocalDateTime otpExpiresAt) { this.otpExpiresAt = otpExpiresAt; }
    public void setName(String name) { this.name = name; }
}