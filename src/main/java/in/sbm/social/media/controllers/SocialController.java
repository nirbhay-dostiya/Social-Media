package in.sbm.social.media.controllers;

import in.sbm.social.media.models.SocialUser;
import in.sbm.social.media.services.SocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SocialController {

    @Autowired
    private SocialService socialService;

    @GetMapping("/social/users")
    public ResponseEntity<List<SocialUser>> getAllUsers(){
        return new ResponseEntity<>(socialService.getAllUsers(), HttpStatus.OK);
    }

    @PostMapping("/social/users")
    public ResponseEntity<SocialUser> saveUser(@RequestBody SocialUser socialUser){
        // Ensure a new user is created by ignoring any ID passed in the request body
        socialUser.setId(null);
        if (socialUser.getSocialProfile() != null) {
            socialUser.getSocialProfile().setId(null);
        }
        return new ResponseEntity<>(socialService.saveUser(socialUser), HttpStatus.CREATED);
    }

    @DeleteMapping("/social/users/{userId}")
    public ResponseEntity<String > deleteUser(@PathVariable Long userId){
        socialService.deleteUser(userId);
        return new ResponseEntity<>("Delete Successfully.... ", HttpStatus.OK);
    }

}
