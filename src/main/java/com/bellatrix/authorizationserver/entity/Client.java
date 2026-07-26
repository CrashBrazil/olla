package com.bellatrix.authorizationserver.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.oauth2.core.AuthenticationMethod;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

@Entity
@Data
@Table(name = "clients")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(name = "clientId")
    private String clientId; //

    private String secret; //

    @OneToMany(mappedBy = "client", fetch = FetchType.EAGER) //
    private List<RedirectUri> redirectUrisList;

    @OneToMany(mappedBy = "client", fetch = FetchType.EAGER) //
    private List<Scope>scopeList;

    @OneToMany(mappedBy = "client", fetch = FetchType.EAGER) //
    private List<GrantType>grantTypesList;

    @OneToMany(mappedBy = "client", fetch = FetchType.EAGER) //
    private List<AuthMethod>authMethodsList;

    public static RegisteredClient fromClient(Client client) {
        return RegisteredClient.withId(String.valueOf(client.getUuid()))
                .clientId(client.getClientId())
                .clientSecret(client.secret)
                .authorizationGrantTypes(authorizationGrantConsumer(client.grantTypesList))
                .clientAuthenticationMethods(authenticationMethodConsumer(client.authMethodsList))
                .scopes(scopeConsumer(client.scopeList))
                .redirectUris(redirectUrisConsumer(client.redirectUrisList))
                .build();
    }

    public static Consumer<Set<AuthorizationGrantType>> authorizationGrantConsumer(List<GrantType> grantTypes){
        return s -> {
            for (GrantType gt : grantTypes){
                s.add(new AuthorizationGrantType(gt.getGrantType()));
            }
        };
    }

    public static Consumer<Set<ClientAuthenticationMethod>> authenticationMethodConsumer(List<AuthMethod>authMethods){
        return s -> {
            for (AuthMethod am : authMethods){
                s.add(new ClientAuthenticationMethod(am.getAuthMethod()));
            }
        };
    }
    public static Consumer<Set<String>> scopeConsumer(List<Scope> scopes){
        return s -> {
            for (Scope sc : scopes){
                s.add(sc.getScope());
            }
        };
    }

    public static Consumer<Set<String>> redirectUrisConsumer(List<RedirectUri>redirectUris){
        return s ->{
            for (RedirectUri ru : redirectUris){
                s.add(ru.getRedirectUri());
            }
        };
    }
}
