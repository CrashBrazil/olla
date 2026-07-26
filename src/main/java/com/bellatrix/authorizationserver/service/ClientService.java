package com.bellatrix.authorizationserver.service;

import com.bellatrix.authorizationserver.entity.*;
import com.bellatrix.authorizationserver.repository.ClientRepository;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class ClientService implements RegisteredClientRepository {
    public final ClientRepository clientRepository;

    @Override
    @Transactional
    public void save(RegisteredClient registeredClient){
        Client client = new Client();

        client.setClientId(registeredClient.getClientId());
        client.setSecret(registeredClient.getClientSecret());
        client.setRedirectUrisList(
                registeredClient.getRedirectUris()
                        .stream()
                        .map(m -> RedirectUri.from(m,client))
                        .collect(Collectors.toList())
        );
        client.setScopeList(
                registeredClient.getScopes()
                        .stream().map(m -> Scope.from(m,client))
                        .collect(Collectors.toList())
        );

        client.setGrantTypesList(
                registeredClient.getAuthorizationGrantTypes()
                        .stream()
                        .map(m -> GrantType.from(m,client))
                        .collect(Collectors.toList())
        );

        client.setAuthMethodsList(
                registeredClient.getClientAuthenticationMethods()
                        .stream()
                        .map(m -> AuthMethod.from(m,client))
                        .collect(Collectors.toList())
        );

        clientRepository.save(client);


    }

    @Override
    public @Nullable RegisteredClient findById(String id) {
        Optional<Client> clientOptinal = clientRepository.findById(UUID.fromString(id));

        return clientOptinal.map(Client::fromClient).orElseThrow(RuntimeException::new);
    }

    @Override
    public @Nullable RegisteredClient findByClientId(String clientId) {
        Optional<Client> clientOptional = clientRepository.findByClientId(clientId);
        return clientOptional.map(Client::fromClient).orElseThrow(RuntimeException::new);
    }

}
