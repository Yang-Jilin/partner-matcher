package com.example.partner_matcher.service;

import com.example.partner_matcher.model.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.DigestUtils;

import static com.example.partner_matcher.constant.UserConstant.SUPER_INVITED_CODE;
import static com.example.partner_matcher.service.impl.UserServiceImpl.SALT;

@SpringBootTest
public class UserAddTest {

    @Autowired
    private UserService userService;

    @Test
    public void testAddUser() {
        for  (int i = 0; i < 10; i++) {
            User user = new User();
            user.setUsername("testUser" + i);
            user.setUserAccount("12345" + i);
            String userPassword = "123456";
            String encryptPassword = DigestUtils.md5DigestAsHex((SALT + userPassword).getBytes());
            user.setUserPassword(encryptPassword);
            user.setGender(0);
            user.setTelephone("15323456789");
            user.setInvitedCode(SUPER_INVITED_CODE);
            user.setUserRole(0);
            user.setEmail("testUser" + i + "@gmail.com");
            user.setTags("[\"java\",\"python\"]");
            user.setAvatarUrl("https://thirdwx.qlogo.cn/mmopen/vi_32/Q0j4TwGTfTIB2IBicgK28cfshpaxkWQAcjWAdH6ic5OFQJw3YzjkjE4eibwmE3kkDvf3HIg6EUFRgnjrWBqAHtNUg/132");
            boolean saved = userService.save(user);
            if (saved) {
                System.out.println("User added successfully: " + user.getId());
            } else {
                System.out.println("Failed to save user: " + user.getId());
            }
        }
    }
}
