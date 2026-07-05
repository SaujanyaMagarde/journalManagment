package com.journal.journalApp.controller;

import com.journal.journalApp.entity.JournalEntry;
import com.journal.journalApp.entity.User;
import com.journal.journalApp.repository.JournalEntryRepository;
import com.journal.journalApp.service.JournalEntryService;
import com.journal.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

//special type of component or class which handel http request
@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    //method should public so that cab be accessed by spring framework
    @GetMapping("{username}")
    public ResponseEntity<?> getuserJournalEntry(@PathVariable String username ){
        User  user = userService.findByUsername(username);
        List<JournalEntry> all = user.getJournalEntries();
        if(all != null && all.size()>0){
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("{username}")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry, @PathVariable String username ){
        try {
            journalEntryService.saveEntry( myEntry,username);
            return new ResponseEntity<>(myEntry, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    //request parameter /id?123 here 123
    //path variabel /id/123 here 123
    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntry> getJournelEntry(@PathVariable ObjectId myId){
        Optional<JournalEntry> journalEntry = journalEntryService.getJournelEntryById(myId);

        if(journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntry.get(),  HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("id/{myId}/{username}")
    public ResponseEntity<?> deleteJournelEntry(@PathVariable ObjectId myId,@PathVariable String username){
        journalEntryService.deleteJournelEntryById(myId,username);
        return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping ("id/{myId}/{username}")
    public ResponseEntity<?> updateJournelbyId(
            @PathVariable ObjectId myId,
            @RequestBody JournalEntry myEntry,
            @PathVariable String username
            ){

        try {
            JournalEntry old = journalEntryService.getJournelEntryById(myId).orElse(null);
            if(old != null){
                old.setTitle(myEntry.getTitle() != null && !myEntry.getTitle().isEmpty() ? myEntry.getTitle() : old.getTitle());
                old.setContent(myEntry.getContent() != null && !myEntry.getContent().isEmpty() ? myEntry.getContent() : old.getContent());

            }
            journalEntryService.saveEntry(old);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
