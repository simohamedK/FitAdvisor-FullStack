package com.paris8.fitadvisor.config;

import org.springframework.beans.factory.annotation.Autowired;
//1. Assurez-vous d'importer ces classes
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod; // Important
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.paris8.fitadvisor.repository.UserRepository;
import com.paris8.fitadvisor.service.JwtService;

import java.util.Arrays; // Important

@Configuration
@EnableWebSecurity
@EnableMethodSecurity 
public class SecurityConfig {



 @Bean
 public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthFilter jwtAuthFilter) throws Exception {
     http
         // 2. Désactiver CSRF
         .csrf(csrf -> csrf.disable())
         
         // 3. Activer la configuration CORS en utilisant notre Bean (voir ci-dessous)
         .cors(cors -> cors.configurationSource(corsConfigurationSource()))
         
         // 4. Configurer les règles d'autorisation
         .authorizeHttpRequests(authz -> authz
    		//  Autoriser TOUTES les requêtes OPTIONS
             .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()	 
        		 
             // Permettre l'accès public aux endpoints d'authentification
             .requestMatchers("/api/auth/register").permitAll()
             .requestMatchers("/api/auth/login").permitAll()
             
             // Permettre la consultation publique du catalogue
             .requestMatchers(HttpMethod.POST, "/api/exercises").hasAuthority("ADMIN")
             .requestMatchers(HttpMethod.PUT, "/api/exercises/**").hasAuthority("ADMIN")
             .requestMatchers(HttpMethod.DELETE, "/api/exercises/**").hasAuthority("ADMIN")
             .requestMatchers(HttpMethod.GET, "/api/exercises/**").permitAll()
             
             
             // Sécuriser les endpoints admin
             .requestMatchers("/api/admin/**").hasAuthority("ADMIN")
             
             .requestMatchers(HttpMethod.GET,
                     "/static/**",
                     "/images/**",
                     "/*.png",
                     "/*.jpg",
                     "/*.jpeg",
                     "/*.ico"
                 ).permitAll()
             
             // Toutes les autres requêtes doivent être authentifiées
             .anyRequest().authenticated()
         )
         
         // 5. Définir la gestion de session comme STATELESS (pour JWT)
         .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
         
         // 6. Ajouter notre filtre JWT
         .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

     return http.build();
 }

 @Bean
 CorsConfigurationSource corsConfigurationSource() {
     CorsConfiguration configuration = new CorsConfiguration();
     
     // Autoriser votre frontend Angular
     configuration.setAllowedOrigins(Arrays.asList("http://localhost:4200"));
     
     // Autoriser toutes les méthodes (GET, POST, PUT, DELETE, OPTIONS)
     configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
     
     // Autoriser tous les headers (y compris 'Authorization' pour JWT)
     configuration.setAllowedHeaders(Arrays.asList("*"));
     
     // Autoriser les credentials (si vous en avez besoin plus tard)
     configuration.setAllowCredentials(true);
     
     UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
     source.registerCorsConfiguration("/**", configuration); // Appliquer cette config à toutes les routes
     return source;
 }


 @Bean
 public PasswordEncoder passwordEncoder() {
     return new BCryptPasswordEncoder();
 }
 
 @Bean
 public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
     return config.getAuthenticationManager();
 }
 
 // (N'oubliez pas vos beans pour JwtAuthFilter et UserDetailsService ici si vous les avez)
 @Bean
 public JwtAuthFilter jwtAuthFilter(JwtService jwtService, UserDetailsService userDetailsService) {
     // Spring will automatically find your JwtService and UserDetailsService beans
     // and pass them in as parameters.
     return new JwtAuthFilter(jwtService, userDetailsService);
 }
 
 @Autowired
 private UserRepository userRepository;
 
 @Bean
 public UserDetailsService userDetailsService() {
     // Cette lambda-expression est la définition de votre bean.
     // Elle prend un "email" (que Spring Security appelle 'username')
     // et retourne un objet UserDetails.
     return username -> userRepository.findByEmail(username)
             .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé avec l'email : " + username));
 }
 
 @Bean
 public GrantedAuthorityDefaults grantedAuthorityDefaults() {
     return new GrantedAuthorityDefaults(""); // Utiliser une chaîne vide comme préfixe
 }
}