package com.xy.apiinterfacedemo.controller;

import com.xy.apiinterfacedemo.model.Result;
import com.xy.apiinterfacedemo.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@Tag(name = "用户管理", description = "用户的增删改查接口")
public class UserController {
    
    private static final List<User> userList = new ArrayList<>();
    
    static {
        User user1 = new User();
        user1.setId(1L);
        user1.setUsername("张三");
        user1.setEmail("zhangsan@example.com");
        user1.setAge(25);
        userList.add(user1);
        
        User user2 = new User();
        user2.setId(2L);
        user2.setUsername("李四");
        user2.setEmail("lisi@example.com");
        user2.setAge(30);
        userList.add(user2);
    }
    
    @GetMapping
    @Operation(summary = "获取所有用户列表", description = "返回系统中所有用户的信息")
    public Result<List<User>> getAllUsers() {
        return Result.success(userList);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取用户", description = "通过用户ID查询单个用户的详细信息")
    public Result<User> getUserById(
            @Parameter(description = "用户ID", example = "1") 
            @PathVariable Long id) {
        User user = userList.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (user != null) {
            return Result.success(user);
        } else {
            return Result.error(404, "用户不存在");
        }
    }
    
    @PostMapping
    @Operation(summary = "创建新用户", description = "添加一个新的用户到系统中")
    public Result<User> createUser(
            @Parameter(description = "用户信息", required = true)
            @RequestBody User user) {
        user.setId((long) (userList.size() + 1));
        userList.add(user);
        return Result.success(user);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "更新用户信息", description = "根据ID更新用户的详细信息")
    public Result<User> updateUser(
            @Parameter(description = "用户ID", example = "1")
            @PathVariable Long id,
            @Parameter(description = "更新后的用户信息", required = true)
            @RequestBody User user) {
        User existingUser = userList.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (existingUser != null) {
            user.setId(id);
            userList.removeIf(u -> u.getId().equals(id));
            userList.add(user);
            return Result.success(user);
        } else {
            return Result.error(404, "用户不存在");
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户", description = "根据ID删除指定用户")
    public Result<Void> deleteUser(
            @Parameter(description = "用户ID", example = "1")
            @PathVariable Long id) {
        boolean removed = userList.removeIf(u -> u.getId().equals(id));
        if (removed) {
            return Result.success();
        } else {
            return Result.error(404, "用户不存在");
        }
    }
    
    @GetMapping("/search")
    @Operation(summary = "搜索用户", description = "根据用户名关键字搜索用户")
    public Result<List<User>> searchUsers(
            @Parameter(description = "用户名关键字", example = "张")
            @RequestParam String keyword) {
        List<User> result = userList.stream()
                .filter(u -> u.getUsername().contains(keyword))
                .collect(Collectors.toList());
        return Result.success(result);
    }
}
