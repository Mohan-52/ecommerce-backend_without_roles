package com.mohan.ecommerce_backend.service;

import com.mohan.ecommerce_backend.dto.auth.AuthRequest;
import com.mohan.ecommerce_backend.dto.auth.AuthResponse;
import com.mohan.ecommerce_backend.dto.UserRequestDto;
import com.mohan.ecommerce_backend.dto.UserResponseDto;
import com.mohan.ecommerce_backend.entity.Cart;
import com.mohan.ecommerce_backend.entity.User;
import com.mohan.ecommerce_backend.exception.InvalidCredentialsEx;
import com.mohan.ecommerce_backend.exception.ResourceAlreadyExistsEx;
import com.mohan.ecommerce_backend.repository.CartRepository;
import com.mohan.ecommerce_backend.repository.UserRepository;
import com.mohan.ecommerce_backend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final CartRepository cartRepo;

    public UserResponseDto register(UserRequestDto request){

        Optional<User> existingUser=userRepo.findByEmail(request.getEmail());

        if(existingUser.isPresent()){
            throw new ResourceAlreadyExistsEx("User already exists with email "+request.getEmail());
        }

        User user=new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser=userRepo.save(user);

        Cart cart=new Cart();
        cart.setUser(savedUser);

        cartRepo.save(cart);


        return mapToDto(savedUser);
    }

    public AuthResponse login(AuthRequest request){

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword())
            );

        }catch (Exception ex){
            throw new InvalidCredentialsEx("Invalid Email or password");
        }


        User user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(user.getEmail());

        return new AuthResponse(user.getId(), token);

    }

    public UserResponseDto mapToDto(User user){
        UserResponseDto response=new UserResponseDto();

        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setName(user.getName());

        return response;
    }
}
