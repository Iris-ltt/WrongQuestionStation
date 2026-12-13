// 当前类所在包
package com.example.wrongbook;

/*{
        "code":200,
        "message":"success",
        "data": { ... }
         ...
}*/

// 统一接口返回对象，泛型<T>代表data字段可以装任意类型
public class Result<T> {
    private Integer code;  // 状态码
    private String message;
    private T data;

    /**
     * 静态成功方法：接口调用成功的时候用
     * public static <T> Result<T> success(T data)
     *      第一个<T>：声明这是一个泛型方法，T的类型由传入的data自动推断
     *      参数 T data：要返回给前端的业务数据
     *      返回值 Result<T>：返回组装好的Result对象
     */
    public static <T> Result<T> success(T data) {
        Result<T> r = new Result<>(); // `new 类名()` → 创建对象;`()` 代表调用这个类的构造方法
        r.setCode(200);
        r.setMessage("success");
        r.setData(data);
        return r;
    }

    /**
     * 静态失败方法：出错的时候调用
     * code 错误码，比如400
     * msg 错误提示文字，例如"错题不存在"
     * return 封装好的失败Result对象
     */
    public static <T> Result<T> fail(Integer code, String msg) {
        Result<T> r = new Result<>();
        r.setCode(code);
        r.setMessage(msg);
        // 失败的时候不设置data，data就是null，JSON里不会出现或者为null
        return r;
    }

    public Integer getCode() { return code; }
    // `this`：代表**当前这个对象本身**;`this.code` → 对象自己的成员变量
    public void setCode(Integer code) { this.code = code; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}

