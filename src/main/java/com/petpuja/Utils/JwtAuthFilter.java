package com.petpuja.Utils;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@Component
public class JwtAuthFilter extends OncePerRequestFilter {
	@Autowired
	private JwtUtil jwtUtil;
	@Autowired
	private CustomUserDetails userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String authHeader = request.getHeader("Authorization");
		String token = null;
		String username = null;

		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			token = authHeader.substring(7);
			username = jwtUtil.extractUsername(token);

			if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
				UserDetails userDetails = userDetailsService.loadUserByUsername(username);
				System.out.println("Token: " + token);
				System.out.println("Username from token: " + username);
				System.out.println("Authorities: " + userDetails.getAuthorities());

		// we below created Authentication Object representing the user.  null because don't need password already validated via jwt
				
				if (jwtUtil.validateToken(token, userDetails.getUsername())) {
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,
							null, userDetails.getAuthorities());
   // in below line we are attaching request details  like ip address session id etc to authentication object
					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
    // in below line setting Authentication object in context
					SecurityContextHolder.getContext().setAuthentication(authToken);  // this tell spring that this request is now authenticated  
					// latter in controller we can use SecurityContextHolder.getContext().getAuthentication()
					// Authentication auth=SecurityContextHolder.getContext().getAuthentication()
					// String email=auth.getName()  or getPrincipal()
				}
			}
		}
            filterChain.doFilter(request, response);
	}

}
