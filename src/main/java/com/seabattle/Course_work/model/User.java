package com.seabattle.Course_work.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Set;
/**
*Модель для обработки пользователей
 */
@Entity
@Data
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy =GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Имя пользователя не может быть пустым")
    @Size(min=2, message = "Не меньше 5 знаков")
    private String login;

    @NotBlank(message = "Пароль не может быть пустым")
    @Size(min=2, message = "Не меньше 5 знаков")
    private String password;

    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Role> roles;

    private int wins,defeats;

    @Override
    public String getUsername() {
        return login;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return getRoles();
    }

    @Override
    public String getPassword() {
        return password;
    }
}
