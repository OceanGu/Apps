package org.rrhdyh;

import com.alibaba.druid.pool.DruidDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
@PropertySource(value = "classpath:jdbc.properties")
@ComponentScan("org.rrhdyh")
public class Config {
    @Bean
    public DruidDataSource dataSource(
            @Value("${jdbc.username}")
            String usernmae,
            @Value( "${jdbc.url}")
             String url,
            @Value("${jdbc.password}")
             String password,
            @Value("${jdbc.initialSize}")
            int initialSize,
            @Value("${jdbc.maxActive}")
            int maxActive,
            @Value("${jdbc.maxWait}")
            int maxWait
   ){
        DruidDataSource dataSource=new DruidDataSource();
        dataSource.setUrl(url);
        dataSource.setUsername(usernmae);
        dataSource.setPassword(password);
        dataSource.setInitialSize(initialSize);
        dataSource.setMaxActive(maxActive);
        dataSource.setMaxWait(maxWait);
        return dataSource;
    }
    @Bean
    public JdbcTemplate jdbcTemplate(DruidDataSource dataSource){
        return new JdbcTemplate(dataSource);
    }
//    @Bean
//    public StudentDao studentDao(JdbcTemplate jdbcTemplate){
//        StudentDao studentDao = new StudentDao();
//        studentDao.setJdbcTemplate(jdbcTemplate);
//        return studentDao;
//    }
//    @Bean
//    public StudentService studentService(StudentDao studentDao){
//        StudentService studentService = new StudentService();
//        studentService.setStudentDao(studentDao);
//        return  studentService;
//    }
//    @Bean
//    public StudentController studentController(StudentService studentService){
//        StudentController studentController = new StudentController();
//        studentController.setStudentService(studentService);
//        return studentController;
//    }


}
