package cn.whl.commonutils.security.strategy;

import cn.whl.commonutils.thread.ThreadCommonArea;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Base64;
import javax.crypto.Cipher;

/**
 * RSA-2048 加解密策略（PKCS#1 v1.5）
 *
 * <p>私钥为 PKCS#8 DER Base64；公钥由私钥的模数与公钥指数派生。
 * 密文为 Base64 字符串，用于登录密码等短文本的应用层传输加密。</p>
 *
 * @author wuhailong
 * @createTime 2026-12-21
 * @updateTime 2026-12-21
 */
public class RsaCypher implements CypherStrategory {

    private final PrivateKey privateKey;
    private final PublicKey publicKey;
    private final BigInteger modulus;
    private final BigInteger publicExponent;

    /**
     * 构造 RSA 加解密策略
     * @param privateKeyBase64 RSA 私钥（PKCS#8 DER Base64）
     */
    public RsaCypher(String privateKeyBase64) {
        ThreadCommonArea.info("进入方法：初始化RSA加密策略（RsaCypher.RsaCypher）");
        try{
            byte[] der = Base64.getDecoder().decode(privateKeyBase64);
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(der);
            this.privateKey = KeyFactory.getInstance("RSA").generatePrivate(keySpec);
            RSAPrivateCrtKey crtKey = (RSAPrivateCrtKey) privateKey;
            this.modulus = crtKey.getModulus();
            this.publicExponent = crtKey.getPublicExponent();
            this.publicKey = KeyFactory.getInstance("RSA")
                    .generatePublic(new RSAPublicKeySpec(modulus, publicExponent));
        }catch(Exception ex){
            throw new IllegalStateException("RSA私钥初始化失败", ex);
        }
        ThreadCommonArea.info("完成方法：初始化RSA加密策略（RsaCypher.RsaCypher）");
    }

    @Override
    public String encrypt(String input) {
        ThreadCommonArea.info("进入方法：RSA加密（RsaCypher.encrypt）");
        try{
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            String result = Base64.getEncoder().encodeToString(cipher.doFinal(input.getBytes(StandardCharsets.UTF_8)));
            ThreadCommonArea.info("完成方法：RSA加密（RsaCypher.encrypt）");
            return result;
        }catch(Exception ex){
            ThreadCommonArea.error("捕获异常：" + ex, ex);
            throw new IllegalStateException("RSA加密失败", ex);
        }
    }

    @Override
    public String decrypt(String input) {
        ThreadCommonArea.info("进入方法：RSA解密（RsaCypher.decrypt）");
        try{
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(Cipher.DECRYPT_MODE, privateKey);
            byte[] plain = cipher.doFinal(Base64.getDecoder().decode(input));
            String result = new String(plain, StandardCharsets.UTF_8);
            ThreadCommonArea.info("完成方法：RSA解密（RsaCypher.decrypt）");
            return result;
        }catch(Exception ex){
            ThreadCommonArea.info("RSA解密失败：" + ex.getMessage());
            throw new IllegalStateException("RSA解密失败", ex);
        }
    }

    /**
     * 模数 n（无符号大端字节的 Base64），供前端加密使用
     * @return 模数
     */
    public String getModulusBase64() {
        return Base64.getEncoder().encodeToString(unsignedBytes(modulus));
    }

    /**
     * 公钥指数 e（无符号大端字节的 Base64），供前端加密使用
     * @return 公钥指数
     */
    public String getExponentBase64() {
        return Base64.getEncoder().encodeToString(unsignedBytes(publicExponent));
    }

    /**
     * BigInteger 转无符号大端字节（去掉符号位前导 0）
     * @param value 数值
     * @return 字节数组
     */
    private byte[] unsignedBytes(BigInteger value) {
        byte[] bytes = value.toByteArray();
        if(bytes.length > 1 && bytes[0] == 0){
            byte[] result = new byte[bytes.length - 1];
            System.arraycopy(bytes, 1, result, 0, result.length);
            return result;
        }
        return bytes;
    }
}
