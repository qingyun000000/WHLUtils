package cn.whl.commonutils.token;

import cn.whl.commonutils.token.utils.TokenFingerprintUtils;
import cn.whl.commonutils.token.strategy.SimpleToken;
import cn.whl.commonutils.token.strategy.Token;
import cn.whl.commonutils.token.strategy.EncryptedToken;
import cn.whl.commonutils.exception.CommonException;
import cn.whl.commonutils.token.vo.TokenPayload;
import cn.whl.commonutils.thread.ThreadCommonArea;
import com.alibaba.fastjson.JSONObject;

/**
 * Token工具：静态方法提供简单 token 的生成与解析；按密钥构造的实例提供加密令牌载荷与设备指纹绑定
 *
 * <p>实例能力：加密/解密走 {@link EncryptedToken}（经本类静态方法调用），
 * 指纹校验值走 {@link TokenFingerprintUtils}；登录版本、过期/续期策略由业务层判断。</p>
 *
 * @author wuhailong
 * @createTime 2026-12-21
 * @updateTime 2026-12-21
 */
public class TokenUtils {

    private final EncryptedToken encryptedToken;

    private final TokenFingerprintUtils fingerprintUtils;

    /**
     * 构造令牌工具实例
     * @param keyId 令牌密钥标识
     * @param aesKeyBase64 令牌 AES 密钥（Base64）
     * @param hmacKeyBase64 指纹 HMAC 密钥（Base64）
     */
    public TokenUtils(String keyId, String aesKeyBase64, String hmacKeyBase64) {
        ThreadCommonArea.info("进入方法：初始化令牌工具（TokenUtils.TokenUtils）");
        this.encryptedToken = new EncryptedToken(keyId, aesKeyBase64);
        this.fingerprintUtils = new TokenFingerprintUtils(hmacKeyBase64);
        ThreadCommonArea.info("完成方法：初始化令牌工具（TokenUtils.TokenUtils）");
    }

    /**
     * 加密令牌载荷
     * @param payload 载荷
     * @return 加密后的 token
     * @throws CommonException 加密失败
     */
    public String createToken(TokenPayload payload) throws CommonException {
        ThreadCommonArea.info("进入方法：生成令牌（TokenUtils.createToken）");
        JSONObject obj = new JSONObject();
        obj.put("u", payload.getUid());
        obj.put("e", payload.getEnd());
        obj.put("lt", payload.getLoginTime());
        obj.put("ct", payload.getCreateTime());
        obj.put("lv", payload.getLoginVersion());
        obj.put("f", payload.getFingerprintHash());
        String token = createToken(obj.toJSONString(), encryptedToken);
        ThreadCommonArea.info("完成方法：生成令牌（TokenUtils.createToken）");
        return token;
    }

    /**
     * 解密并解析令牌载荷，任何格式/密钥/篡改问题统一按 token 校验失败处理
     * @param token 客户端提交的 token
     * @return 载荷
     * @throws CommonException token 无效
     */
    public TokenPayload decodeToken(String token) throws CommonException {
        ThreadCommonArea.info("进入方法：解析令牌（TokenUtils.decodeToken）");
        try{
            String json = decodeToken(token, encryptedToken);
            JSONObject obj = JSONObject.parseObject(json);
            TokenPayload payload = new TokenPayload();
            payload.setUid(obj.getLong("u"));
            payload.setEnd(obj.getString("e"));
            payload.setLoginTime(obj.getLongValue("lt"));
            payload.setCreateTime(obj.getLongValue("ct"));
            payload.setLoginVersion(obj.getIntValue("lv"));
            payload.setFingerprintHash(obj.getString("f"));
            if(payload.getUid() == null || payload.getUid() <= 0
                    || payload.getEnd() == null || payload.getFingerprintHash() == null
                    || payload.getLoginTime() <= 0 || payload.getCreateTime() <= 0){
                throw new CommonException("token校验失败");
            }
            ThreadCommonArea.info("完成方法：解析令牌（TokenUtils.decodeToken）");
            return payload;
        }catch(CommonException ex){
            throw ex;
        }catch(Exception ex){
            ThreadCommonArea.info("令牌解析失败，按校验失败处理：" + ex.getMessage());
            throw new CommonException("token校验失败");
        }
    }

    /**
     * 计算指纹校验值
     * @param fingerprint 客户端指纹
     * @param uid 用户Id
     * @param loginTime 首次登录时间
     * @return 校验值
     * @throws CommonException 缺少指纹
     */
    public String fingerprintHash(String fingerprint, Long uid, long loginTime) throws CommonException {
        return fingerprintUtils.fingerprintHash(fingerprint, uid, loginTime);
    }

    /**
     * 常量时间比较两个指纹校验值
     * @param expected 期望值
     * @param actual 实际值
     * @return true=一致
     */
    public boolean fingerprintEquals(String expected, String actual) {
        return fingerprintUtils.fingerprintEquals(expected, actual);
    }

    /**
     * 使用默认简单 token 生成 token
     * @param id 业务标识
     * @return token
     * @throws Exception 生成失败
     */
    public static String createToken(String id) throws Exception{
        return createToken(id, new SimpleToken());
    }

    /**
     * 使用指定 token 实现生成 token
     * @param id 业务标识
     * @param token token 实现
     * @return token
     * @throws CommonException 生成失败
     */
    public static String createToken(String id, Token token) throws CommonException{
        return token.createToken(id);
    }

    /**
     * 使用指定 token 实现解析 token
     * @param code token
     * @param token token 实现
     * @return 业务标识
     * @throws CommonException 解析失败
     */
    public static String decodeToken(String code, Token token) throws CommonException{
        return token.decodeToken(code);
    }

}
