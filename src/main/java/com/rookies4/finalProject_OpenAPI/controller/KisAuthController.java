package com.rookies4.finalProject_OpenAPI.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rookies4.finalProject_OpenAPI.dto.KisTokenResponse;
import com.rookies4.finalProject_OpenAPI.service.KisAuthService;

/**
 * Exposes an endpoint that issues KIS Open API access tokens on demand.
 */
@RestController
@RequestMapping("/api/kis")
@RequiredArgsConstructor
public class KisAuthController {

	private final KisAuthService kisAuthService;

	@PostMapping("/token")
	public ResponseEntity<KisTokenResponse> issueToken(
			@RequestParam(name = "virtual", defaultValue = "false") boolean useVirtualServer,
            @RequestParam String userEmail) {
		return ResponseEntity.ok(kisAuthService.issueToken(useVirtualServer, userEmail));
	}
}


