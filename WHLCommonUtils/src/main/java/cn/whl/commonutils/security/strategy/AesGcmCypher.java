package cn.whl.commonutils.security.strategy;

import cn.whl.commonutils.thread.ThreadCommonArea;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * AES-256-GCM 加解密策略
 *
 * <p>输出格式为 "keyId.Base64URL(iv+密文+tag)"，支持按 keyId 轮换密钥；
 * 密文不可肉眼识别，解密时校验 keyId 与 GCM tag（篡改或密钥不匹配直接失败）。</p>
 *
 * @author wuhailong
 * @createTime 2026-12-21
 * @updateTime 2026-12-21
 */
public class AesGcmCypher implements CypherStrategory {

    private static final int IV_LENGTH = 12;
    private static final int GCM_TAG_BITS = 128;

    private final String keyId;
    private final SecretKeySpec aesKey;
    private final SecureRandom secureRandom = new SecureRandom();

    /**
     * 构造 AES-GCM 加密策略
     * @param keyId 密钥标识（写入密文前缀，用于密钥轮换）
     * @param aesKeyBase64 AES-256 密钥（Base64，长度不足 32 字节时用 SHA-256 派生）
     */
    public AesGcmCypher(String keyId, String aesKeyBase64) {
        ThreadCommonArea.info("进入方法：初始化AES加密策略（AesGcmCypher.AesGcmCypher）");
        this.keyId = keyId;
        this.aesKey = new SecretKeySpec(deriveKey(aesKeyBase64), "AES");
        ThreadCommonArea.info("完成方法：初始化AES加密策略（AesGcmCypher.AesGcmCypher）");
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
            throw new IllegalStateException("AES密钥初始化失败", ex);
        }
    }

    @Override
    public String encrypt(String input) {
        ThreadCommonArea.info("进入方法：AES加密（AesGcmCypher.encrypt）");
        try{
            byte[] iv = new byte[IV_LENGTH];
            secureRandom.nextBytes(iv);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, aesKey, new GCMParameterSpec(GCM_TAG_BITS, iv));
            byte[] cipherBytes = cipher.doFinal(input.getBytes(StandardCharsets.UTF_8));
            byte[] out = new byte[IV_LENGTH + cipherBytes.length];
            System.arraycopy(iv, 0, out, 0, IV_LENGTH);
            System.arraycopy(cipherBytes, 0, out, IV_LENGTH, cipherBytes.length);
            String result = keyId + "." + Base64.getUrlEncoder().withoutPadding().encodeToString(out);
            ThreadCommonArea.info("完成方法：AES加密（AesGcmCypher.encrypt）");
            return result;
        }catch(Exception ex){
            ThreadCommonArea.error("捕获异常：" + ex, ex);
            throw new IllegalStateException("AES加密失败", ex);
        }
    }

    @Override
    public String decrypt(String input) {
        ThreadCommonArea.info("进入方法：AES解密（AesGcmCypher.decrypt）");
        try{
            if(input == null || input.indexOf('.') <= 0){
                throw new IllegalArgumentException("密文格式不合法");
            }
            int dot = input.indexOf('.');
            if(!keyId.equals(input.substring(0, dot))){
                throw new IllegalArgumentException("密钥标识不匹配");
            }
            byte[] data = Base64.getUrlDecoder().decode(input.substring(dot + 1));
            if(data.length <= IV_LENGTH){
                throw new IllegalArgumentException("密文长度不合法");
            }
            byte[] iv = new byte[IV_LENGTH];
            byte[] cipherBytes = new byte[data.length - IV_LENGTH];
            System.arraycopy(data, 0, iv, 0, IV_LENGTH);
            System.arraycopy(data, IV_LENGTH, cipherBytes, 0, cipherBytes.length);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, aesKey, new GCMParameterSpec(GCM_TAG_BITS, iv));
            byte[] plain = cipher.doFinal(cipherBytes);
            String result = new String(plain, StandardCharsets.UTF_8);
            ThreadCommonArea.info("完成方法：AES解密（AesGcmCypher.decrypt）");
            return result;
        }catch(Exception ex){
            ThreadCommonArea.info("AES解密失败：" + ex.getMessage());
            throw new IllegalStateException("AES解密失败", ex);
        }
    }
}
