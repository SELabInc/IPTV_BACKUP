package com.selab.iptv.config;

import com.selab.iptv.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

	private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        String rememberMeKey = "bhjung's remember token value generate key" +
                "this key must be secure and unique";

        http.authorizeRequests()
        	.antMatchers("/", "/login", "/register", "/accessDenied", "/api/**","/forgot","/check").permitAll()
            .antMatchers(HttpMethod.POST, "/api/**","/register").permitAll()
//            .antMatchers("/userManagement/**","/audioControlUnit/**","/televisionControlUnit/**","/terminal","/userGroup").hasAnyRole("ROLE_ADMIN")
        	.antMatchers("/**").authenticated()
        .and()
        	.csrf().ignoringAntMatchers("/api/**")
        .and()
            .formLogin()
            .loginPage("/login")
            .defaultSuccessUrl("/approval")
            .failureForwardUrl("/loginFail")
            .usernameParameter("username")
        .and()
            .logout()
            .logoutUrl("/logout")
            .logoutSuccessUrl("/")
            .invalidateHttpSession(true)
        .and()
            .rememberMe().key(rememberMeKey);
    }
    
    @Override
    public void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userService).passwordEncoder(passwordEncoder);
    }

    @Override
    public void configure(WebSecurity web) {
        web.ignoring()
                .antMatchers("/vendor/**", "/css/**", "/js/**", "/img/**", "/favicon.ico", "/actuator/**");
    }

}
