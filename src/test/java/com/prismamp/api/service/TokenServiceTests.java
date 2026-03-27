package com.prismamp.api.service;

import com.prismamp.api.config.AppProperties;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TokenServiceTests {

  private TokenService tokenService;

  @BeforeEach
  void setUp() throws NoSuchAlgorithmException, InvalidKeyException {
    AppProperties appProperties = new AppProperties();
    appProperties.setSecretJwt(
        "HDANOI9Kk5+BYR+pIIxnkX5eykOYk3J4M+l45C2g3WABAb5aUlgVTVPPBYIruSxAJ8QNCJzPQJNCaIvhHI6QoQ==");
    tokenService = new TokenService(appProperties);
  }

  @Test
  void testGetLogs() {
    TokenService.Token result = this.tokenService.generateToken(null);
    String bearer = result.getBearer();
    Assertions.assertEquals(192, bearer.length());
    TokenService.ValidToken validToken = this.tokenService.verifyToken(bearer);
    Assertions.assertTrue(validToken.isValid());
  }
}
