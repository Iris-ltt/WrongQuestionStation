package com.example.wrongbook.mapper;

import com.example.wrongbook.entity.Question;
// 行映射器：自动把数据库字段 → Java 实体属性（下划线转驼峰）
//Maven 依赖来源：只要引入 `spring-boot-starter-jdbc` 或者 `spring-boot-starter-data-jdbc` 就自带这个类
import org.springframework.jdbc.core.BeanPropertyRowMapper;
// JdbcTemplate：Spring 封装好用来执行 SQL 的工具
import org.springframework.jdbc.core.JdbcTemplate;
// 标记这是数据访问层（Dao），交给 Spring 管理
import org.springframework.stereotype.Repository;
// 集合，用来装多条错题
import java.util.List;

@Repository
public class QuestionMapper {
    // 成员变量：JdbcTemplate，用来跑 SQL
    // final: 用在成员变量上时：一旦赋值，就不能再重新赋值,必须在声明时或构造函数中完成初始化
    private final JdbcTemplate jdbcTemplate;
    public QuestionMapper(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 1 查询全部，可以按学科筛选
     * subject 学科；传 null / 空字符串 → 查询所有
     * return 错题列表
     */
    public List<Question> list(String subject) {
        String sql;
        // 声明了一个 可变参数数组，用来给 JdbcTemplate 执行 SQL 时绑定 ? 占位符的值
        // sql 里用 ? 占位置，params 就按顺序把值填进这些 ?
        Object[] params;
        if(subject == null || subject.isEmpty()) {
            sql = "select * from question";
            params = new Object[] {};
        } else {
            //`question：数据库表的名字，就是我们 schema.sql 里 CREATE TABLE question 创建的那张表
            // 这句话是发给数据库执行的 SQL
            // java 这边只是把这条字符串交给 `JdbcTemplate`，数据库先执行 SQL，拿到一行行表数据；
            // 再由 `BeanPropertyRowMapper<>(Question.class)` 把数据库返回的字段，自动装进 Java 的 `Question` 对象
            sql = "select * from question where subject = ?";
            params = new Object[] {subject};
        }
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Question.class), params);
    }

    public Question findById(Long id) {
        String sql = "select * from question where id = ?";
        /*1. **`sql`（String）**
        要执行的 SQL 语句字符串，里面可以带 `?` 占位符。
        2. **`new Object[]{id}`（Object 数组）**
        用来填充 SQL 里 `?` 的参数，顺序一一对应占位符。
        - 如果有多个问号：`new Object[]{val1, val2}`
        - 只有一个参数就放一个元素 `id`
        3. **`new BeanPropertyRowMapper<>(Question.class)`（RowMapper）**
        告诉 JdbcTemplate：数据库每一行查询结果，自动映射成 `Question` 这个 Java 对象。
        它会自动匹配列名和实体属性（下划线转驼峰），一行生成一个 `Question`，最后全部放进 `List` 返回*/
        List<Question> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Question.class), new Object[] {id});
        return !list.isEmpty() ? list.get(0) : null;
    }

    public int insert(Question q) {
        String sql = "insert into question(subject,question,my_answer,correct_answer,knowledge_point,mastered) values (?,?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                q.getSubject(),
                q.getQuestion(),
                q.getMyAnswer(),
                q.getCorrectAnswer(),
                q.getKnowledgePoint(),
                q.getMastered()
        );
    }

    /**
     * 4 修改掌握状态
     * @param id 错题id
     * @param mastered 是否掌握
     * @return 受影响行数
     */
    public int updateMastered(Long id, Boolean mastered) {
        String sql = "update question set mastered = ? where id = ?";
        return jdbcTemplate.update(sql, mastered, id);
    }

    public int delete(Long id) {
        String sql = "delete from question where id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
