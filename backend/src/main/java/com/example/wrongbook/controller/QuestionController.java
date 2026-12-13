package com.example.wrongbook.controller;

import com.example.wrongbook.Result;
import com.example.wrongbook.entity.Question;
import com.example.wrongbook.service.QuestionService;
// web 请求相关注解：RestController、请求方式、参数注解
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * RestController
 * = Controller + ResponseBody
 * 作用：这个类里面所有方法返回的数据，直接转为 JSON 发给前端，不用再单独写 ResponseBody
 */
@RestController
// 统一前缀：所有接口地址前面都带上 /api/questions
@RequestMapping("/api/questions")
// 跨域：允许别的域名（比如 Vue 前端）访问这个后端接口，开发时用，上线不要写 *
@CrossOrigin(origins = "*")
public class QuestionController {
    private final QuestionService service;
    public QuestionController(QuestionService service) {
        this.service = service;
    }

    /**
     * 1 GET 请求：查询错题列表
     * RequestParam(required = false)
     * 接收 url 问号后面的参数，subject 可以不传（不是必传）
     */
    @GetMapping
    public Result<List<Question>> list(@RequestParam(required = false) String subject) {
        List<Question> data = service.getList(subject);
        // 包装成统一成功结果返回给前端
        return Result.success(data);
    }

    /**
     * 2 GET 根据 id 查询单条错题
     * PathVariable：从路径里拿变量，比如 /api/questions/3，id 就是 3
     */
    @GetMapping("/{id}")
    public Result<Question> detail(@PathVariable Long id) {
        Question q = service.getById(id);
        if(q == null) {
            return Result.fail(400, "错题不存在");
        }
        return Result.success(q);
    }

    /**
     * 3 POST 新增错题
     * RequestBody：前端传 JSON，自动把 JSON 映射成 Question 对象
     */
    @PostMapping
    public Result<String> add(@RequestBody Question q) {
        service.add(q);
        return Result.success("新增成功");
    }

    /**
     * 4 PUT 修改掌握状态
     * 路径：/api/questions/{id}/mastered
     * 从请求体 body 拿到 mastered 的布尔值
     */
    @PutMapping("/{id}/mastered")
    public Result<String> updateMaster(@PathVariable Long id, @RequestBody Question body) {
        service.setMaster(id, body.getMastered());
        return Result.success("状态更新完成");
    }

    /*
     * 5 DELETE 删除错题
     */
    @DeleteMapping("/{id}")
    public Result<String> del(@PathVariable Long id) {
        service.remove(id);
        return Result.success("删除成功");
    }
}

/*
些是 HTTP 请求方式标记，用来告诉 Spring：这个方法处理哪一类请求
- `@GetMapping`：查询数据（只读，不会改数据库），浏览器地址栏直接访问、get 请求
- `@PostMapping`：新增数据
- `@PutMapping`：修改、更新已有数据
- `@DeleteMapping`：删除数据
*/
