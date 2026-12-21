package cn.whl.commonutils.token.vo;

/**
 * 令牌载荷（加密前明文结构，不会直接暴露给客户端）
 *
 * @author wuhailong
 * @createTime 2026-12-21
 * @updateTime 2026-12-21
 */
public class TokenPayload {

    /** 用户Id */
    private Long uid;

    /** 登录端标识（由业务定义） */
    private String end;

    /** 首次登录时间（毫秒时间戳，绝对过期基准） */
    private long loginTime;

    /** 本 token 创建时间（毫秒时间戳，空闲过期与续期基准） */
    private long createTime;

    /** 该端的登录版本号 */
    private int loginVersion;

    /** 指纹校验值：HMAC-SHA256(fingerprint, uid + loginTime) */
    private String fingerprintHash;

    public Long getUid() {
        return uid;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public long getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(long loginTime) {
        this.loginTime = loginTime;
    }

    public long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public int getLoginVersion() {
        return loginVersion;
    }

    public void setLoginVersion(int loginVersion) {
        this.loginVersion = loginVersion;
    }

    public String getFingerprintHash() {
        return fingerprintHash;
    }

    public void setFingerprintHash(String fingerprintHash) {
        this.fingerprintHash = fingerprintHash;
    }
}
