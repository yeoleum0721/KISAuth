package com.rookies4.finalProject_OpenAPI.config;

import java.net.URI;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.validation.constraints.NotBlank;

/**
 * Holds the configuration required to talk to the Korea Investment & Securities Open API.
 */
@Validated
@ConfigurationProperties(prefix = "kis.api")
public record KisApiProperties(
		@NotBlank String baseUrl,
		@NotBlank String virtualBaseUrl,
		@NotBlank String tokenPath,
		@NotBlank String appKey,
		@NotBlank String appSecret) {

	public URI tokenUri(boolean useVirtualServer) {
		final String base = useVirtualServer ? virtualBaseUrl : baseUrl;
		return UriComponentsBuilder.fromHttpUrl(base)
				.path(tokenPath.startsWith("/") ? tokenPath : "/" + tokenPath)
				.build(true)
				.toUri();
	}
}


