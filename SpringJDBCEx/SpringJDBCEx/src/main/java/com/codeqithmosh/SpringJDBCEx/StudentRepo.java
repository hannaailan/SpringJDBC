package com.codeqithmosh.SpringJDBCEx;

import com.codeqithmosh.SpringJDBCEx.Student;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {

    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(Student st){
        //System.out.println("save student in repository");
        String sql = "insert into student (rollno, firstname) values (?,?)";

        int rows = jdbc.update(sql,st.getRollNo(),st.getFirstName());

        System.out.println("added: "+ rows);
    }



//    public List<Student> findAll() {
//        List<Student> students = new ArrayList<>();
//        return students;
//    }
    public List<Student> findAll(){
        String sql = "select * from student";
        RowMapper<Student> mapper =(rs, rowNum)->
        {
            Student st = new Student();
            st.setRollNo(rs.getInt("rollno"));
            st.setFirstName(rs.getString("firstname"));
            return st;
        };
        return  this.jdbc.query(sql,mapper);
    }
}
