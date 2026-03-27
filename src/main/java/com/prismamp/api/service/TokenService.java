package com.prismamp.api.service;

import com.prismamp.api.config.AppProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TokenService {

  private static Logger LOGGER = LogManager.getLogger(TokenService.class);
  private static final SignatureAlgorithm JWT_ALGORITHM = SignatureAlgorithm.HS512;

  private Key key;

  public TokenService(@Autowired AppProperties configuration)
      throws NoSuchAlgorithmException, InvalidKeyException {

    Mac hmac = Mac.getInstance(JWT_ALGORITHM.getJcaName());
    this.key =
        new SecretKeySpec(
            Decoders.BASE64.decode(configuration.getSecretJwt()), JWT_ALGORITHM.getJcaName());
    hmac.init(key);
  }

  public Token generateToken(HashMap<String, Object> tokenValues) {
    LocalDateTime now = LocalDateTime.now();
    ZoneId zone = ZoneId.systemDefault();

    Date createAt = Date.from(now.atZone(zone).toInstant());

    String jwtToken = null;
    try {

      JwtBuilder builder = Jwts.builder();

      if (tokenValues != null) {
        for (Entry<String, Object> entry : tokenValues.entrySet()) {
          builder.claim(entry.getKey(), entry.getValue());
        }
      }

      jwtToken =
          builder
              .setId(UUID.randomUUID().toString())
              .setIssuedAt(createAt)
              .signWith(key, JWT_ALGORITHM)
              .compact();

    } catch (Exception e) {
      LOGGER.error(e.getMessage(), e);
    }

    return new Token(jwtToken, createAt.toInstant().toEpochMilli() / 1000); // in seconds
  }

  @Getter
  @Setter
  @AllArgsConstructor
  public class Token {
    String bearer;
    Long createAt;
  }

  @Getter
  @AllArgsConstructor
  public class ValidToken {
    private boolean isValid;
    private TokenBody content;
  }

  @Getter
  public class TokenBody {

    String username;

    public TokenBody(Claims claims) {
      this.username = claims.get("username", String.class);
    }
  }

  public ValidToken verifyToken(String bearer) {
    boolean validToken = true;
    try {
      Claims claims =
          Jwts.parserBuilder()
              .setSigningKey(key)
              .build()
              .parseClaimsJws(bearer.replace("Bearer ", "").replace("bearer ", ""))
              .getBody();

      TokenBody tokenBody = new TokenBody(claims);

      return new ValidToken(validToken, tokenBody);
    } catch (Exception e) {
      LOGGER.error(e.getMessage());
      return new ValidToken(false, null);
    }
  }
}
