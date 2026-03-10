package com.sudhanshu.attendance_tracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id).orElse(null);
    }

    public Subject addSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    public Subject markPresent(Long id) {
        Subject subject = subjectRepository.findById(id).orElse(null);
        if (subject != null) {
            subject.setTotalClasses(subject.getTotalClasses() + 1);
            subject.setAttendedClasses(subject.getAttendedClasses() + 1);
            return subjectRepository.save(subject);
        }
        return null;
    }

    public Subject markAbsent(Long id) {
        Subject subject = subjectRepository.findById(id).orElse(null);
        if (subject != null) {
            subject.setTotalClasses(subject.getTotalClasses() + 1);
            return subjectRepository.save(subject);
        }
        return null;
    }

    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }
}