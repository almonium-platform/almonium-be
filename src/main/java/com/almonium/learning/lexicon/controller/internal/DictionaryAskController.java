package com.almonium.learning.lexicon.controller.internal;

import com.almonium.learning.book.controller.internal.BooksSignature;
import com.almonium.learning.lexicon.door.DictionaryAnswers;
import com.almonium.learning.lexicon.door.HoldsTheDictionary;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Where another backend asks this one's dictionary, signed like a publication. The body names the question and
 * carries its arguments, so the signature covers both. Only a backend that holds the dictionary answers.
 */
@RestController
@RequestMapping("/internal/lexicon/ask")
@HoldsTheDictionary
@RequiredArgsConstructor
public class DictionaryAskController {
    private final DictionaryAnswers answers;
    private final BooksSignature signature;

    @PostMapping
    public ResponseEntity<byte[]> ask(
            @RequestHeader("X-Almonium-Books-Timestamp") long timestamp,
            @RequestHeader("X-Almonium-Books-Signature") String signed,
            @RequestBody byte[] body) {
        signature.verify(timestamp, signed, body);
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(answers.to(body));
    }
}
