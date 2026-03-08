package in.arya.journalApp.controllers;

import in.arya.journalApp.entity.JournalEntry;
import in.arya.journalApp.entity.User;
import in.arya.journalApp.service.JournalEntryService;
import in.arya.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @GetMapping()
    public ResponseEntity<List<JournalEntry>> getAllJournalEntriesByUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUserName(username);
        List<JournalEntry> list = user.getJournalEntries();
        return !CollectionUtils.isEmpty(list) ?
                new ResponseEntity<>(list, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping()
    public ResponseEntity<User> createEntryByUser(@RequestBody JournalEntry journalEntry) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            return new ResponseEntity<>(journalEntryService.saveJournalEntryByUser(journalEntry, username), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{myId}")
    public ResponseEntity<?> getJournalEntryById(@PathVariable("myId") ObjectId id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUserName(username);
        JournalEntry journal = user.getJournalEntries().stream().filter(journalEntry -> journalEntry.getId().equals(id)).findFirst().orElse(null);
        if (journal != null) {
            Optional<JournalEntry> journalEntry = journalEntryService.findById(id);
            return journalEntry.map(j -> new ResponseEntity<>(j, HttpStatus.OK)).get();
        }
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("id/{myId}")
    public ResponseEntity<?> deleteJournalEntryByUserNameAndId(@PathVariable("myId") ObjectId id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        boolean deleted = journalEntryService.deleteByUserNameAndId(id, username);
        return deleted ? new ResponseEntity<>(HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("id/{myId}")
    public ResponseEntity<?> updateJournalEntryById(@PathVariable("myId") ObjectId id, @RequestBody JournalEntry newEntry) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User user = userService.findByUserName(username);
            JournalEntry oldEntry = user.getJournalEntries().stream().filter(entry -> entry.getId().equals(id)).findFirst().orElse(null);
            if (oldEntry != null) {
                oldEntry.setTitle(!StringUtils.isEmpty(newEntry.getTitle()) ? newEntry.getTitle() : oldEntry.getTitle());
                oldEntry.setContent(!StringUtils.isEmpty(newEntry.getContent()) ? newEntry.getContent() : oldEntry.getContent());

                JournalEntry save = journalEntryService.saveJournalEntry(oldEntry);
                return new ResponseEntity<>(save, HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            throw  new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }


}
