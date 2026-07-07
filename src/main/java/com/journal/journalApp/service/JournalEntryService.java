package com.journal.journalApp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.journal.journalApp.entity.JournalEntry;
import com.journal.journalApp.entity.User;
import com.journal.journalApp.repository.JournalEntryRepository;


@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    @Transactional
    public void saveEntry(JournalEntry journalEntry,String username) {
        User user = userService.findByUsername(username);
        journalEntry.setDate(LocalDateTime.now());
        journalEntryRepository.save(journalEntry);
        user.getJournalEntries().add(journalEntry);
        userService.saveUserDirectly(user); // save user without re-encoding password
    }

    public void saveEntry(JournalEntry journalEntry) {
        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getJournelEntryById(ObjectId journalEntryId){
        return journalEntryRepository.findById(journalEntryId);
    }

    @Transactional
    public void deleteJournelEntryById(ObjectId journalEntryId,String username){
        try {
            User user = userService.findByUsername(username);
            boolean remove = user.getJournalEntries().remove(journalEntryRepository.findById(journalEntryId).get());
            if(remove) {
                userService.saveUserDirectly(user); // save user without re-encoding password
                journalEntryRepository.deleteById(journalEntryId);
            }
        }
        catch (Exception e) {
            throw e;
        }
    }

    public List<JournalEntry> findByUserName(String username){
        User user = userService.findByUsername(username);
        return user.getJournalEntries();
    }
}


