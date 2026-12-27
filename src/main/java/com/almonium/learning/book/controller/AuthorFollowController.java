package com.almonium.learning.book.controller;

import com.almonium.auth.common.annotation.Auth;
import com.almonium.learning.book.service.AuthorFollows;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books/author-follows")
@RequiredArgsConstructor
public class AuthorFollowController {
    private final AuthorFollows follows;

    @GetMapping
    public List<String> following(@Auth UUID user) {
        return follows.following(user);
    }

    @PutMapping("/{person:Q[0-9]+}")
    public void follow(@Auth UUID user, @PathVariable String person) {
        follows.follow(user, person);
    }

    @DeleteMapping("/{person:Q[0-9]+}")
    public void unfollow(@Auth UUID user, @PathVariable String person) {
        follows.unfollow(user, person);
    }
}
