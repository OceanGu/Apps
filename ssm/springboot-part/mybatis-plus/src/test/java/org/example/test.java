import org.example.mapper.userMapper;
import org.example.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest(classes = test.class)
public class test {
    @Autowired
    private userMapper userMapper;
    @Test
    public void test1(){
        List<User> users = userMapper.selectList(null);
        System.out.println(users);
    }
}
