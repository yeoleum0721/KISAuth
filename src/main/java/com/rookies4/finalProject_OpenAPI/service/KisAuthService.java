package com.rookies4.finalProject_OpenAPI.service;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;
import java.util.Map;

import com.rookies4.finalProject_OpenAPI.entity.User;
import com.rookies4.finalProject_OpenAPI.exception.BusinessException;
import com.rookies4.finalProject_OpenAPI.exception.ErrorCode;
import com.rookies4.finalProject_OpenAPI.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;
import org.springframework.boot.web.client.RestTemplateBuilder;

import com.rookies4.finalProject_OpenAPI.config.KisApiProperties;
import com.rookies4.finalProject_OpenAPI.dto.KisTokenResponse;

/**
 * Handles authentication against the Korea Investment & Securities Open API.
 */
@Service
public class KisAuthService {

	private static final Logger log = LoggerFactory.getLogger(KisAuthService.class);

	private final RestTemplate restTemplate;
	private final KisApiProperties properties;
	private final UserRepository userRepository;

	public KisAuthService(RestTemplateBuilder restTemplateBuilder, KisApiProperties properties,
			UserRepository userRepository) {
		this.restTemplate = restTemplateBuilder
				.setConnectTimeout(Duration.ofSeconds(5))
				.setReadTimeout(Duration.ofSeconds(10))
				.build();
		this.properties = properties;
		this.userRepository = userRepository;
	}

	/**
	 * Base64로 인코딩된 문자열을 디코딩합니다.
	 * @param encoded 인코딩된 문자열
	 * @return 디코딩된 문자열
	 */
	private String decodeBase64(String encoded) {
		if (encoded == null || encoded.isEmpty()) {
			return encoded;
		}
		try {
			byte[] decodedBytes = Base64.getDecoder().decode(encoded);
			return new String(decodedBytes, StandardCharsets.UTF_8);
		} catch (IllegalArgumentException e) {
			log.warn("Base64 디코딩 실패, 원본 값 사용: {}", e.getMessage());
			return encoded; // 디코딩 실패 시 원본 반환
		}
	}

	public KisTokenResponse issueToken(boolean useVirtualServer, String userEmail) {
		URI uri = properties.tokenUri(useVirtualServer);

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(()-> new BusinessException(ErrorCode.USER_NOT_FOUND, "해당 이메일의 사용자를 찾을 수 없습니다."));

		// 인코딩된 appkey와 appsecret을 디코딩
		String decodedAppkey = decodeBase64(user.getAppkey());
		String decodedAppsecret = decodeBase64(user.getAppsecret());

		Map<String, String> payload = Map.of(
				"grant_type", "client_credentials",
				"appkey", decodedAppkey,
				"appsecret", decodedAppsecret);

		HttpEntity<Map<String, String>> request = new HttpEntity<>(payload, headers);

		try {
			ResponseEntity<KisTokenResponse> response =
					restTemplate.exchange(uri, HttpMethod.POST, request, KisTokenResponse.class);
			KisTokenResponse body = response.getBody();
			if (body == null) {
				throw new IllegalStateException("Token response body is empty");
			}
			return body;
		} catch (RestClientResponseException e) {
			log.error("KIS token issuance failed: {}", e.getResponseBodyAsString(), e);
			throw new IllegalStateException("KIS token issuance failed: " + e.getStatusText(), e);
		} catch (RestClientException e) {
			log.error("KIS token issuance failed: {}", e.getMessage(), e);
			throw new IllegalStateException("KIS token issuance failed: " + e.getMessage(), e);
		}
	}
}


