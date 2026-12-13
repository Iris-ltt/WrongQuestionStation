// Java 实体类，作用：和数据库 question 表一一对应

// 声明这个类所在的包：com.example.wrongbook.entity
package com.example.wrongbook.entity;

// 导入Java时间包里的 LocalDateTime，对应数据库的 TIMESTAMP 时间字段
import java.time.LocalDateTime;

public class Question {
    private Long id;
    private String subject;
    private String question;
    private String myAnswer;
    private String correctAnswer;
    private String knowledgePoint;
    private Boolean mastered;
    private LocalDateTime createdAt;
    /*Mapper 层查询数据库 → setXxx 把数据库的值塞到对象里
Controller 接收前端 JSON 请求 → 框架调用 setXxx 把 json 数据装进 Question 对象
返回 JSON 给前端的时候，框架调用 getXxx 读取对象属性，转成 JSON 字符串。*/

    /**
     * 无参构造方法
     * JdbcTemplate反射创建对象的时候，必须要有无参构造。
     * 如果自己不写，Java会默认给一个；写了其他构造器，就必须手动写这个。
     */
    public Question() {}

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getSubject() {return subject;}
    public void setSubject(String subject) {this.subject = subject;}

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }

    public String getMyAnswer() { return myAnswer; }
    public void setMyAnswer(String myAnswer) { this.myAnswer = myAnswer; }

    public String getCorrectAnswer() { return correctAnswer; }
    public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer; }

    public String getKnowledgePoint() { return knowledgePoint; }
    public void setKnowledgePoint(String knowledgePoint) { this.knowledgePoint = knowledgePoint; }

    public Boolean getMastered() { return mastered; }
    public void setMastered(Boolean mastered) { this.mastered = mastered; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}


