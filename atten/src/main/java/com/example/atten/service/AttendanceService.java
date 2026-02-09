package com.example.atten.service;

import com.example.atten.domain.Attendance;
import com.example.atten.repo.AttendanceRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {
    private final AttendanceRepository repo;
    private final String adminSercret;

    public AttendanceService(AttendanceRepository repo,
                             @Value("${attendance.admin.secret}") String adminSercret) {
        this.repo = repo;
        this.adminSercret = adminSercret;
    }

    @Transactional
    public boolean attend(String name){
        if(repo.existsToday(name, LocalDate.now())){
            return false;
        }
        repo.save(new Attendance(name));
        return true;
    }
    @Transactional(readOnly = true)
    public List<Attendance> todayList(){
        return repo.findToday();
    }
}

