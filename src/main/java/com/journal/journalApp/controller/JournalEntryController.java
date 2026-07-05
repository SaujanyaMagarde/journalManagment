package com.journal.journalApp.controller;

import com.journal.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//special type of component or class which handel http request
@RestController
@RequestMapping("/_journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntries = new HashMap<>();

    //method should public so that cab be accessed by spring framework
    @GetMapping
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalEntries.values());
    }

//    @PostMapping
//    public boolean createEntry(@RequestBody JournalEntry myEntry){
//        journalEntries.put(myEntry.getId(), myEntry);
//        return true;
//    }

    //request parameter /id?123 here 123
    //path variabel /id/123 here 123
    @GetMapping("id/{myId}")
    public JournalEntry getJournelEntry(@PathVariable Long myId){
        return journalEntries.get(myId);
    }

    @DeleteMapping("id/{myId}")
    public JournalEntry deleteJournelEntry(@PathVariable Long myId){
        return journalEntries.remove(myId);
    }

    @PutMapping ("id/{myId}")
    public JournalEntry updateJournelbyId(@PathVariable Long Id, @RequestBody JournalEntry myEntry){
        return journalEntries.put(Id, myEntry);
    }
}
