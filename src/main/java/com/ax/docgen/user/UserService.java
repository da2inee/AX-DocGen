package com.ax.docgen.user;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	private final Map<String, UserResponse> store = new LinkedHashMap<>();

	public UserResponse create(CreateUserRequest request) {
		String id = UUID.randomUUID().toString();
		UserResponse response = new UserResponse(id, request.name(), request.email());
		this.store.put(id, response);
		return response;
	}

	public Optional<UserResponse> getById(String id) {
		return Optional.ofNullable(this.store.get(id));
	}

	public List<UserResponse> list() {
		return new ArrayList<>(this.store.values());
	}
}

