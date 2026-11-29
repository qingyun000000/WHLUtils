package cn.whl.payutils.wechatPay.payByMch;

import cn.whl.payutils.common.PayByMchIn;
import cn.whl.payutils.wechatPay.vo.WeChatIn;
import java.math.BigDecimal;

/**
 * 微信企业付款（付款到零钱）传入参数
 *
 * @author wuhailong
 */
public class WeChatPayByMchIn extends WeChatIn implements PayByMchIn {

    /**
     * 商户转账单号
     */
    private String outTradeNo;

    /**
     * 收款用户 openid
     */
    private String openId;

    /**
     * 付款金额，单位：元
     */
    private BigDecimal amount;

    private String desc;

    private String spbillCreateIp;

    /**
     * NO_CHECK、FORCE_CHECK、OPTION_CHECK
     */
    private String checkName = "NO_CHECK";

    /**
     * 收款用户真实姓名，check_name 非 NO_CHECK 时必填
     */
    private String reUserName;

    private String deviceInfo;

    public String getOutTradeNo() {
        return outTradeNo;
    }

    public void setOutTradeNo(String outTradeNo) {
        this.outTradeNo = outTradeNo;
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getSpbillCreateIp() {
        return spbillCreateIp;
    }

    public void setSpbillCreateIp(String spbillCreateIp) {
        this.spbillCreateIp = spbillCreateIp;
    }

    public String getCheckName() {
        return checkName;
    }

    public void setCheckName(String checkName) {
        this.checkName = checkName;
    }

    public String getReUserName() {
        return reUserName;
    }

    public void setReUserName(String reUserName) {
        this.reUserName = reUserName;
    }

    public String getDeviceInfo() {
        return deviceInfo;
    }

    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }
}
