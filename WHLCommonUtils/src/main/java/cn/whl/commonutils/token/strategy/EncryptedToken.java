package cn.whl.commonutils.token.strategy;

import cn.whl.commonutils.exception.CommonException;
import cn.whl.commonutils.security.strategy.AesGcmCypher;
import cn.whl.commonutils.security.strategy.CypherStrategory;
import cn.whl.commonutils.thread.ThreadCommonArea;

/**
 * 加密token（AES-256-GCM）
 *
 * <p>与 {@link SimpleToken} / {@link SimpleLongToken} 同属 {@link Token} 策略：
 * {@link TokenUtils#createToken(String, Token)} 把业务字符串加密为不可肉眼识别的 token，
 * {@link TokenUtils#decodeToken(String, Token)} 解密还原。加解密委托给 {@link CypherStrategory} 实现
 * （默认 {@link AesGcmCypher}）。</p>
 *
 * @author wuhailong
 * @createTime 2026-12-21
 * @updateTime 2026-12-21
 */
public class EncryptedToken implements Token {

    private final CypherStrategory cypher;

    /**
     * 构造加密token策略（使用默认 AES-GCM 策略）
     * @param keyId 密钥标识（写入 token 前缀，用于密钥轮换）
     * @param aesKeyBase64 AES-256 密钥（Base64，长度不足 32 字节时用 SHA-256 派生）
     */
    public EncryptedToken(String keyId, String aesKeyBase64) {
        this(new AesGcmCypher(keyId, aesKeyBase64));
    }

    /**
     * 构造加密token策略（使用自定义加解密策略）
     * @param cypher 加解密策略
     */
    public EncryptedToken(CypherStrategory cypher) {
        ThreadCommonArea.info("进入方法：初始化加密token（EncryptedToken.EncryptedToken）");
        this.cypher = cypher;
        ThreadCommonArea.info("完成方法：初始化加密token（EncryptedToken.EncryptedToken）");
    }

    @Override
    public String createToken(String str) throws CommonException {
        ThreadCommonArea.info("进入方法：加密token（EncryptedToken.createToken）");
        try{
            String token = cypher.encrypt(str);
            ThreadCommonArea.info("完成方法：加密token（EncryptedToken.createToken）");
            return token;
        }catch(RuntimeException ex){
            ThreadCommonArea.error("捕获异常：" + ex, ex);
            throw new CommonException("token加密失败");
        }
    }

    @Override
    public String decodeToken(String token) throws CommonException {
        ThreadCommonArea.info("进入方法：解密token（EncryptedToken.decodeToken）");
        try{
            String result = cypher.decrypt(token);
            ThreadCommonArea.info("完成方法：解密token（EncryptedToken.decodeToken）");
            return result;
        }catch(RuntimeException ex){
            ThreadCommonArea.info("token解密失败，按校验失败处理：" + ex.getMessage());
            throw new CommonException("token校验失败");
        }
    }
}
