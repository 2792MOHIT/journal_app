package in.arya.journalApp.service;

import in.arya.journalApp.entity.JournalEntry;
import in.arya.journalApp.entity.User;
import in.arya.journalApp.repository.JournalEntryRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    public JournalEntry saveJournalEntry(JournalEntry journalEntry) {
        journalEntry.setDate(LocalDateTime.now());
        return journalEntryRepository.save(journalEntry);
    }

    @Transactional
    public User saveJournalEntryByUser(JournalEntry journalEntry, String username) {
       try {
           journalEntry.setDate(LocalDateTime.now());

           User user = userService.findByUserName(username);
           JournalEntry saved = journalEntryRepository.save(journalEntry);
           user.getJournalEntries().add(saved);

           return userService.saveUser(user);
       }catch (Exception e){
           System.out.println(e.getMessage());
           throw new RuntimeException("Error occured while saving object",e);
       }
    }

    public List<JournalEntry> getAllJournalEntries() {
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id) {
        return journalEntryRepository.findById(id);
    }

    public void deleteById(ObjectId id) {
        journalEntryRepository.deleteById(id);
    }

    @Transactional
    public boolean deleteByUserNameAndId(ObjectId id, String userName) {
        User user = userService.findByUserName(userName);
        boolean removed = user.getJournalEntries().removeIf(journalEntry -> id.equals(journalEntry.getId()));
        User save = userService.saveUser(user);
        if(removed)
            journalEntryRepository.deleteById(id);
        return removed;
    }

}
