package com.example.partner_matcher.service;

import com.example.partner_matcher.common.BaseResponse;
import com.example.partner_matcher.model.domain.User;
import org.junit.Assert;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

import static com.example.partner_matcher.constant.UserConstant.SUPER_INVITED_CODE;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 用户服务测试
 *
 * @author YJL
 */
@SpringBootTest
class UserServiceTest {

    @Resource
    private UserService userService;

    @Test
    public void testAddUser() {
        User user = new User();
        user.setUsername("不是达芬奇");
        user.setUserAccount("123456");
        user.setUserPassword("123456");
        user.setGender(0);
        user.setTelephone("15323456789");
        user.setInvitedCode(SUPER_INVITED_CODE);
        user.setEmail("yangjilin@gmail.com");
        user.setAvatarUrl("https://avatar.moonshot.cn/avatar/co4ltpilnl96ejqm4v7g");
        BaseResponse<Long> result = userService.userRegister(user.getUserAccount(), user.getUserPassword(), user.getUserPassword(), user.getInvitedCode());
        assertEquals(0, result.getCode());
    }

    @Test
    void userRegister() {
        String userAccount = "yang";
        String userPassword = "";
        String checkPassword = "123456";
        String invitedCode = SUPER_INVITED_CODE;
        BaseResponse<Long> result = userService.userRegister(userAccount, userPassword, checkPassword, invitedCode);
        assertEquals(-1, result);

        userAccount = "ya";
        userPassword = "123456";
        result = userService.userRegister(userAccount, userPassword, checkPassword, invitedCode);
        assertEquals(-1, result);

        userAccount = "yang";
        userPassword = "1234";
        result = userService.userRegister(userAccount, userPassword, checkPassword, invitedCode);
        assertEquals(-1, result);

        userAccount = "123456";
        userPassword = "123456";
        result = userService.userRegister(userAccount, userPassword, checkPassword, invitedCode);
        assertEquals(-1, result);

        userAccount = "y ang";
        userPassword = "123456";
        result = userService.userRegister(userAccount, userPassword, checkPassword, invitedCode);
        assertEquals(-1, result);

        userAccount = "yang";
        userPassword = "123456789";
        result = userService.userRegister(userAccount, userPassword, checkPassword, invitedCode);
        assertEquals(-1, result);
    }

    @Test
    public void testSearchUsersByTags() {
        List<String> tagNameList = Arrays.asList("java", "python");
        List<User> userList = userService.searchUsersByTags(tagNameList);
        Assert.assertNotNull(userList);
    }
}