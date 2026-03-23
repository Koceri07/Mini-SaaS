package com.weatherjobrecommender.minisaas.util;

import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import java.util.*;

@Component
public class  JwtUtil {
//
//    private static final String SECRET = "9dD8BlYZ2P2U94+ZoP7aRQgWhzL2Zx0x3Eh5gqRgSB7FCp1I6OlZz6SLaIfGCk0F";
//    private final Long EXPIRATION_TIME = 1000L * 60 * 15; // 15 minutes
//
//
//    private static Key getSigningKey() {
//        return new SecretKeySpec(SECRET.getBytes(), 0, SECRET.getBytes().length, "HmacSHA256");
//    }
//
//    public String generateAccessToken(String username, Set<String> roles) {
//        return Jwts.builder()
//                .signWith(getSigningKey(), HS256)
//                .setClaims(Map.of("roles", roles,
//                        Claims.SUBJECT, username))
//                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
//                .compact();
//    }
//
//    public String generateRefreshToken(String username) {
//        return Jwts.builder()
//                .signWith(getSigningKey(), HS256)
//                .setSubject(username)
//                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME * 2))
//                .compact();
//    }
//
//    public String extractUsername(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(getSigningKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getSubject();
//    }
//
//    public List<String> extractRoles(String token) {
//        return (ArrayList<String>) Jwts.parserBuilder()
//                .setSigningKey(getSigningKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .get("roles");
//
//    }
//
//    public Collection<GrantedAuthority> extractAuthorities(Claims claims){
//        Collection<GrantedAuthority> authorities = new ArrayList<>();
//        if (claims.containsKey("authorities")){
//            List<?> roles = (List<?>) claims.get("authorities");
//            for (Object role : roles){
//                if (role instanceof  String){
//                    authorities.add(new SimpleGrantedAuthority("ROLE_" + (String) role));
//                }
//            }
//        }
//        return authorities;
//    }
//
//    // we need to check if the token is expired or not
//    public boolean isTokenExpired(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(getSigningKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getExpiration()
//                .before(new Date());
//    }
//
//    public boolean isTokenValid(String token) {
//        try {
//            Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token);
//            return true;
//        } catch (JwtException e) {
//            return false;
//        }
//    }
//
//    public String resolveToken(HttpServletRequest request){
//
//        String TOKEN_HEADER = "Authorization";
//        String bearerToken = request.getHeader(TOKEN_HEADER);
//        String TOKEN_PREFIX = "Bearer ";
//        if (bearerToken != null && bearerToken.startsWith(TOKEN_PREFIX)){
//            return bearerToken.substring(TOKEN_PREFIX.length());
//        }
//        return null;
//    }
//
//    public Claims parseJwtClaims(String token){
//        SecretKey secret = Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET));
//        return Jwts.parserBuilder().setSigningKey(secret).build().parseClaimsJws(token).getBody();
//    }
//
//
//    public Claims resolveClaims(HttpServletRequest request){
//        try {
//            String token = resolveToken(request);
//            if (token != null){
//                return parseJwtClaims(token);
//            }
//            return null;
//        }
//        catch (ExpiredJwtException e){
//            request.setAttribute("expired", e.getMessage());
//            throw e;
//        }
//        catch (Exception e) {
//            request.setAttribute("invalid", e.getMessage());
//            throw e;
//        }
//    }
//
//    public boolean validateClaims(Claims claims){
//        return claims.getExpiration().after(new Date());
//    }
}
