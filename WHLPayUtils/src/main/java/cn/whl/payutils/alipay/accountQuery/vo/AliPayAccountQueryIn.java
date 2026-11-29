package cn.whl.payutils.alipay.accountQuery.vo;

import cn.whl.payutils.alipay.vo.AliPayIn;
import cn.whl.payutils.common.accountQuery.AccountQueryIn;

/**
 * 支付宝账户余额查询传入参数封装
 *
 * @author wuhailong
 */
public class AliPayAccountQueryIn extends AliPayIn implements AccountQueryIn {

    private String alipayUserId;        //支付宝用户ID，与 merchantUserId 二选一

    private String merchantUserId;      //商户用户ID，与 alipayUserId 二选一

    private String accountType;         //账户类型

    private String accountProductCode;  //账户产品码

    private String accountSceneCode;    //账户场景码

    public String getAlipayUserId() {
        return alipayUserId;
    }

    public void setAlipayUserId(String alipayUserId) {
        this.alipayUserId = alipayUserId;
    }

    public String getMerchantUserId() {
        return merchantUserId;
    }

    public void setMerchantUserId(String merchantUserId) {
        this.merchantUserId = merchantUserId;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getAccountProductCode() {
        return accountProductCode;
    }

    public void setAccountProductCode(String accountProductCode) {
        this.accountProductCode = accountProductCode;
    }

    public String getAccountSceneCode() {
        return accountSceneCode;
    }

    public void setAccountSceneCode(String accountSceneCode) {
        this.accountSceneCode = accountSceneCode;
    }
}
