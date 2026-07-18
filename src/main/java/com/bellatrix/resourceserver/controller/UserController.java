package com.bellatrix.resourceserver.controller;

import com.bellatrix.resourceserver.entity.User;
import com.bellatrix.resourceserver.entity.dto.ResetPasswordDto;
import com.bellatrix.resourceserver.entity.dto.UserDto;
import com.bellatrix.resourceserver.entity.enuns.ResponseCode;
import com.bellatrix.resourceserver.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/olla")
public class UserController {
    public final UserService userService;

    @PostMapping(path = "/users/register", consumes = "application/json")
    public ResponseEntity<User>register(@RequestBody @Valid UserDto userDto){
        User user = userService.registerUser(userDto);
        if (user != null){
            return new ResponseEntity<>(user,HttpStatus.CREATED);
        }
        else {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    @PutMapping(path = "/users/resetpassword/{id}", consumes = "application/json" )
    public ResponseEntity<Void>resetpassword(@PathVariable("id") @Valid UUID uuid, @RequestBody @Valid ResetPasswordDto resetPasswordDto){
        ResponseCode responseCode = userService.resetPassword(uuid,resetPasswordDto);
        if (responseCode == ResponseCode.BADREQUEST){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        else if(responseCode == ResponseCode.UNAUTHORIZED){
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
        else if (responseCode == ResponseCode.OK) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.FORBIDDEN);
    }
}
