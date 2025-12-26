package tr.gov.yargitay.onlineauction.service.security;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDetailsCustom implements UserDetails{
	
	private String username;
	private String password;
	private List<GrantedAuthority> authority;
    private boolean isEnabled;
    private boolean accountNonExpired;
    private boolean accountNonLocked;
    private boolean credentialsNonExpired;
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		return authority;
	}


	
	

}
