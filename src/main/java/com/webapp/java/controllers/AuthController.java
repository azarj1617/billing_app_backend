package com.webapp.java.controllers;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.webapp.java.controllers.DTOModels.DataSendVO;
import com.webapp.java.controllers.DTOModels.LoginVO;
import com.webapp.java.controllers.DTOModels.User;
import com.webapp.java.controllers.Services.RefreshTokenService;
import com.webapp.java.controllers.Services.UserService;
import com.webapp.java.security.JwtUtil;

import io.jsonwebtoken.security.InvalidKeyException;

@RestController
@RequestMapping("/auth")
public class AuthController {
//	@Autowired
	private final UserService userService;
	private JwtUtil jwtUtil;
	private final RefreshTokenService refreshTokenService;

//
	public AuthController(UserService userService, RefreshTokenService refreshTokenService, JwtUtil jwtUtil) {
		this.userService = userService;
		this.refreshTokenService = refreshTokenService;
		this.jwtUtil = jwtUtil;
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginVO login){
		User user = userService.validateUser(login.getUsername(), login.getPassword());
		DataSendVO<Map<String, Object>> response = new DataSendVO<>();
		try {
		if (user != null) {
			if (user.getUserStatus().equals("1")) {
				// user exists in DB
				String token = jwtUtil.generateAccessToken(login.getUsername(), String.valueOf(user.getUserId()));
//            String refreshToken = refreshTokenService.createRefreshToken(login.getUsername());

				response.setStatus("SUCCESS");
				response.setStatusCode(200);
				response.setMessage("Login successfully");
				Map<String, Object> map = new HashMap<>();
				map.put("accessToken", token);
				response.setData(map);
				// return token + refresh token
				return ResponseEntity.ok(response);
			} else {
				response.setStatus("FAILURE");
				response.setStatusCode(200);
				response.setMessage("Inactive User");
				return ResponseEntity.ok(response);
			}
		} else {
			// invalid username or password
			response.setStatus("FAILURE");
			response.setStatusCode(200);
			response.setMessage("Invalid credentials");
			return ResponseEntity.ok(response);
		}
		}catch (Exception e) {
			response.setStatus("FAILURE");
			response.setStatusCode(200);
			response.setMessage("Something wrong!");
			return ResponseEntity.ok(response);
		}
	}

	@PostMapping("/refresh")
	public ResponseEntity<?> refresh(@RequestBody Map<String, String> request) {
		String refreshToken = request.get("refreshToken");
		if (!refreshTokenService.isValid(refreshToken)) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid refresh token");
		}
		String username = refreshTokenService.getUsername(refreshToken);
		String newJwt = null;
		try {
			newJwt = jwtUtil.generateAccessToken(username, "1");
		} catch (InvalidKeyException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ResponseEntity.ok(Collections.singletonMap("accessToken", newJwt));
	}
}
