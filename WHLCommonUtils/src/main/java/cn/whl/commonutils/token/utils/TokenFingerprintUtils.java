package cn.whl.commonutils.token.utils;

import cn.whl.commonutils.exception.CommonException;
import cn.whl.commonutils.thread.ThreadCommonArea;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * 令牌指纹绑定工具：用 HMAC-SHA256 把设备指纹与用户/登录时间绑定，避免 token 脱离指纹使用
 *
 * @author wuhailong
 * @createTime 2026-12-21
 * @updateTime 2026-12-21
 */
public class TokenFingerprintUtils {

    private final SecretKeySpec hmacKey;

    /**
     * 构造令牌指纹绑定工具
     * @param hmacKeyBase64 HMAC 密钥（Base64，长度不足 32 字节时用 SHA-256 派生）
     */
    public TokenFingerprintUtils(String hmacKeyBase64) {
        ThreadCommonArea.info("进入方法：初始化令牌指纹密钥（TokenFingerprintUtils.TokenFingerprintUtils）");
        this.hmacKey = new SecretKeySpec(deriveKey(hmacKeyBase64), "HmacSHA256");
        ThreadCommonArea.info("完成方法：初始化令牌指纹密钥（TokenFingerprintUtils.TokenFingerprintUtils）");
    }

    /**
     * 把 Base64 配置转成 32 字节密钥
     * @param base64 配置值
     * @return 32 字节密钥
     */
    private byte[] deriveKey(String base64) {
        byte[] raw = Base64.getDecoder().decode(base64);
        if(raw.length == 32){
            return raw;
        }
        try{
            return MessageDigest.getInstance("SHA-256").digest(raw);
        }catch(Exception ex){
            throw new IllegalStateException("令牌指纹密钥初始化失败", ex);
        }
    }

    /**
     * 计算指纹校验值：HMAC-SHA256(指纹, uid + "|" + 首次登录时间)
     * @param fingerprint 客户端指纹
     * @param uid 用户Id
     * @param loginTime 首次登录时间
     * @return Base64URL（无填充）校验值
     * @throws CommonException 缺少指纹
     */
    public String fingerprintHash(String fingerprint, Long uid, long loginTime) throws CommonException {
        ThreadCommonArea.info("进入方法：计算指纹校验值（TokenFingerprintUtils.fingerprintHash）");
        if(fingerprint == null || fingerprint.trim().isEmpty()){
            throw new CommonException("缺少设备指纹");
        }
        try{
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(hmacKey);
            String content = uid + "|" + loginTime + "|" + fingerprint;
            byte[] digest = mac.doFinal(content.getBytes(StandardCharsets.UTF_8));
            String result = Base64.getUrlEncoder().withoutPadding().encodeToString(digest);
            ThreadCommonArea.info("完成方法：计算指纹校验值（TokenFingerprintUtils.fingerprintHash）");
            return result;
        }catch(Exception ex){
            ThreadCommonArea.error("捕获异常：" + ex, ex);
            throw new CommonException("token校验失败");
        }
    }

    /**
     * 常量时间比较两个指纹校验值
     * @param expected 期望值
     * @param actual 实际值
     * @return true=一致
     */
    public boolean fingerprintEquals(String expected, String actual) {
        if(expected == null || actual == null){
            return false;
        }
        return MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8), actual.getBytes(StandardCharsets.UTF_8));
    }
}
