package com.example.atten.repo;

import com.example.atten.domain.Attendance;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class AttendanceRepository {
    private final JdbcTemplate jdbcTemplate;

    public AttendanceRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public void save(Attendance attendance){
        jdbcTemplate.update("INSERT  into attend (name,attend_date) values (?,?)",
                attendance.getName(),attendance.getAttendDate());
    }
    //jdbcTemplate.queryForObject(SQL문, 결과타입, 파라미터1, 파라미터2);
    public boolean existsToday(String name, LocalDate date){
        Integer count=jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM attend WHERE name = ? AND attend_date = ? ",
                Integer.class,name,date
        );
        return count !=null && count>0;
    }

    public List<Attendance> findToday(){
        return jdbcTemplate.query("select * from attend where attend_date=CURDATE() order by created_at",
                (rs,i)->new Attendance(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getDate("attend_date").toLocalDate(),
                        rs.getTimestamp("created_at").toLocalDateTime()
                ));
    }


}
