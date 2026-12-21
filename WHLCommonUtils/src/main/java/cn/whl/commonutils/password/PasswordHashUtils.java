package cn.whl.commonutils.password;

import cn.whl.commonutils.thread.ThreadCommonArea;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码哈希工具：登录密码、支付密码统一使用 BCrypt 存储（随机盐、不可逆）
 *
 * <p>兼容存量明文密码：{@link #matches(String, String)} 遇到非 BCrypt 格式的旧数据时按明文比对，
 * 由调用方在比对成功后调用 {@link #hash(String)} 写回升级。</p>
 *
 * @author wuhailong
 * @createTime 2026-12-21
 * @updateTime 2026-12-21
 */
public class PasswordHashUtils {

    /** BCrypt 强度：10（约 60ms/次，兼顾安全与登录体验） */
    private static final int BCRYPT_STRENGTH = 10;

    private static final BCryptPasswordEncoder ENCODER = new BCryptPasswordEncoder(BCRYPT_STRENGTH);

    /**
     * 生成密码哈希（BCrypt，自带随机盐）
     * @param rawPassword 明文密码
     * @return BCrypt 哈希串
     */
    public static String hash(String rawPassword) {
        ThreadCommonArea.info("进入方法：生成密码哈希（PasswordHashUtils.hash）");
        String hashed = ENCODER.encode(rawPassword);
        ThreadCommonArea.info("完成方法：生成密码哈希（PasswordHashUtils.hash）");
        return hashed;
    }

    /**
     * 校验密码：已哈希的按 BCrypt 比对，存量明文按明文比对（调用方比对成功后负责升级为哈希）
     * @param rawPassword 明文密码
     * @param storedPassword 数据库存储的密码（BCrypt 哈希或存量明文）
     * @return true=密码正确
     */
    public static boolean matches(String rawPassword, String storedPassword) {
        ThreadCommonArea.info("进入方法：校验密码（PasswordHashUtils.matches）");
        if(rawPassword == null || storedPassword == null){
            ThreadCommonArea.info("完成方法：校验密码（PasswordHashUtils.matches）");
            return false;
        }
        ThreadCommonArea.info("分支判断条件：isHashed(storedPassword)");
        boolean matched;
        if(isHashed(storedPassword)){
            ThreadCommonArea.info("进入分支：条件成立（isHashed(storedPassword)）");
            matched = ENCODER.matches(rawPassword, storedPassword);
        }else{
            ThreadCommonArea.info("进入分支：其他情况（以上条件均不成立）");
            matched = storedPassword.equals(rawPassword);
        }
        ThreadCommonArea.info("完成方法：校验密码（PasswordHashUtils.matches）");
        return matched;
    }

    /**
     * 判断密码串是否已是 BCrypt 哈希格式
     * @param storedPassword 数据库存储的密码
     * @return true=已是 BCrypt 哈希
     */
    public static boolean isHashed(String storedPassword) {
        return storedPassword != null
                && (storedPassword.startsWith("$2a$") || storedPassword.startsWith("$2b$") || storedPassword.startsWith("$2y$"))
                && storedPassword.length() == 60;
    }
}
