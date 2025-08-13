package com.ex.sms.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.ex.sms.entity.Notes;
import com.ex.sms.repository.NotesRepository;
import com.ex.sms.service.NotesService;

@Service
@RequiredArgsConstructor
public class NotesServiceImpl implements NotesService {

	@Autowired
    private NotesRepository notesRepository;

    @Override
    public Notes saveNotes(Notes note) {
        return notesRepository.save(note);
    }

    @Override
    public List<Notes> getAllNotes() {
        return notesRepository.findAll();
    }
}
