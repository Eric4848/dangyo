package com.ssafy.authuser.service;

import org.springframework.stereotype.Service;

import com.ssafy.authuser.dto.InfoDto;
import com.ssafy.authuser.entity.User;
import com.ssafy.authuser.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	private final UserRepository userRepository;

	@Override
	public InfoDto.Response findByUserId(int userId) {
		User user = userRepository.findById(userId).orElse(null);
		if (user == null) {
			return null;
		}

		InfoDto.Response result = InfoDto.Response.builder()
			.name(user.getName())
			.nickname(user.getNickname())
			.gender(user.getGender())
			.birthdate(user.getBirthdate())
			.height(user.getHeight())
			.weight(user.getWeight())
			.build();

		return result;
	}
}
