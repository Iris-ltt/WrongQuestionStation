-- 只在表为空时插入测试数据，避免每次启动重复插入
INSERT INTO question(subject,question,my_answer,correct_answer,knowledge_point,mastered)
SELECT * FROM (VALUES
    ('物理','速度公式','v=s*t','v=s/t','运动学',false),
    ('数学','1+1等于几','3','2','基础算术',false),
    ('数学','三角形内角和','185','180','几何',true),
    ('英语','翻译apple','香蕉','苹果','单词',false),
    ('物理','牛顿第一定律内容','算错','惯性定律','力学',false),
    ('数学','二元一次方程组求解','算错','代入消元','代数',true)
) AS seed(subject,question,my_answer,correct_answer,knowledge_point,mastered)
WHERE NOT EXISTS (SELECT 1 FROM question);
