package com.bellatrix.resourceserver.service;

import com.bellatrix.config.mapstruct.MapStructConfig;
import com.bellatrix.config.security.Security;
import com.bellatrix.resourceserver.entity.User;
import com.bellatrix.resourceserver.entity.dto.ResetPasswordDto;
import com.bellatrix.resourceserver.entity.dto.UserDto;
import com.bellatrix.resourceserver.entity.enuns.ResponseCode;
import com.bellatrix.resourceserver.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@ComponentScan(basePackageClasses = {Security.class, MapStructConfig.class})
public class UserService {
    public final UserRepository  userRepository;
    public final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Transactional
    public User registerUser(UserDto userDto){
        User user = MapStructConfig.INSTACE.userDtoToUser(userDto);
        boolean userDetails = userRepository.findByEmail(user.getEmail()).isPresent();

        if(!userDetails){
            user.setPassword(bCryptPasswordEncoder.encode(userDto.getPassword()));
            return userRepository.save(user);
        }
        else{
            return null;
        }
    }



    @Transactional
    public ResponseCode resetPassword(UUID uuid, ResetPasswordDto resetPasswordDto){
        if(uuid == null){
            return ResponseCode.BADREQUEST;
        }
        User userDetails = userRepository.findById(uuid).orElseThrow(NullPointerException::new);
        if (userDetails.getPassword().isEmpty()){
            return ResponseCode.BADREQUEST;
        }
        else if(!bCryptPasswordEncoder.matches(resetPasswordDto.oldPassword(), userDetails.getPassword())){
            return ResponseCode.UNAUTHORIZED;
        }
        else if(resetPasswordDto.newPassword().equals(userDetails.getPassword())){
            return ResponseCode.BADREQUEST;
        }

        userDetails.setPassword(bCryptPasswordEncoder.encode(resetPasswordDto.newPassword()));
        userRepository.save(userDetails);
        return ResponseCode.OK;
    }






}
