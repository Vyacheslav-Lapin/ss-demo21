package ibs.training.spring.security.ssdemo2.security;

import ibs.training.spring.security.ssdemo2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

  UserRepository userRepository;

  @NonNull
  @Override
  public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
    return userRepository.fetchByLogin(username)
                         .map(UserDetailsAdapter::new)
                         .orElseThrow(() -> new UsernameNotFoundException("Can't find user " + username));
  }
}
