package ibs.training.spring.security.ssdemo2.security;

import ibs.training.spring.security.ssdemo2.model.User;
import jakarta.annotation.Nullable;
import lombok.NonNull;
import lombok.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Locale;

@Value
public class UserDetailsAdapter implements UserDetails {

  @SuppressWarnings("java:S1948")
  User user;

  @NonNull
  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return user.getRoles().stream()
               .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase(Locale.ENGLISH)))
               .toList();
  }

  @Override
  public @Nullable String getPassword() {
    return user.getPassword();
  }

  @NonNull
  @Override
  public String getUsername() {
    return user.getLogin();
  }

}
