package com.example.demo.service;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.sql.Date;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTservice {
	private static final String SECRET_KEY =
	        "ThisIsAVeryLongSecretKeyForJwtAuthentication123456";
         
         
//         public JWTservice()
//         {
//        	try {
//				KeyGenerator keyGen=KeyGenerator.getInstance("HmacSHA256");
//				  SecretKey sk=keyGen.generateKey();
//				  secretKey=  Base64.getEncoder().encodeToString(sk.getEncoded());
//			} catch (NoSuchAlgorithmException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//         }
	public String generateToken(User user) {
	    Map<String,Object> claims =new HashMap<>();	
		
		try {
	     return Jwts.builder()
	    		.claims(claims)
	    		.addClaims(claims)
	            .subject(user.getUsername())
	            .issuedAt(new Date(System.currentTimeMillis()))
	            .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30))
	            .signWith(getKey())
	            .compact();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
		
	}

	private Key getKey() {
		byte[] keyBytes=Decoders.BASE64.decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(keyBytes);
	}
	public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean validateToken(String token, UserDetails userDetails) {

        String username = extractUsername(token);

        return username.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractAllClaims(token)
                .getExpiration()
                .before(new java.util.Date());
    }
    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith((javax.crypto.SecretKey) getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
	
	
	
	
	

}
