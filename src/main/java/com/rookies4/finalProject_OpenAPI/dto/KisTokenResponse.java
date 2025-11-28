package com.rookies4.finalProject_OpenAPI.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Maps the token response payload from the Korea Investment & Securities Open API.
 */
public record KisTokenResponse(
		@JsonProperty("access_token") String accessToken,
		@JsonProperty("token_type") String tokenType,
		@JsonProperty("expires_in") Long expiresIn,
		@JsonProperty("scope") String scope,
		@JsonProperty("access_token_token_expired") String accessTokenTokenExpired) {
}


