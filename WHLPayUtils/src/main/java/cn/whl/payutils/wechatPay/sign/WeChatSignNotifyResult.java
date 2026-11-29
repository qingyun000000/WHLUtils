package cn.whl.payutils.wechatPay.sign;

import cn.whl.payutils.common.sign.SignNotifyResult;
import cn.whl.payutils.wechatPay.vo.WeChatNotifyResult;

/**
 * 微信委托代扣签约回调处理结果
 *
 * @author wuhailong
 */
public class WeChatSignNotifyResult extends WeChatNotifyResult implements SignNotifyResult {

    private String contractId;

    private String planId;

    private String contractCode;

    private String requestSerial;

    private String contractDisplayAccount;

    /**
     * 0-已签约，1-已解约，2-已过期
     */
    private String contractState;

    private String contractSignedTime;

    private String contractExpiredTime;

    private String contractTerminatedTime;

    private String contractModification;

    private String contractTerminationMode;

    private String contractTerminationRemark;

    private String openId;

    public String getContractId() {
        return contractId;
    }

    public void setContractId(String contractId) {
        this.contractId = contractId;
    }

    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getContractCode() {
        return contractCode;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }

    public String getRequestSerial() {
        return requestSerial;
    }

    public void setRequestSerial(String requestSerial) {
        this.requestSerial = requestSerial;
    }

    public String getContractDisplayAccount() {
        return contractDisplayAccount;
    }

    public void setContractDisplayAccount(String contractDisplayAccount) {
        this.contractDisplayAccount = contractDisplayAccount;
    }

    public String getContractState() {
        return contractState;
    }

    public void setContractState(String contractState) {
        this.contractState = contractState;
    }

    public String getContractSignedTime() {
        return contractSignedTime;
    }

    public void setContractSignedTime(String contractSignedTime) {
        this.contractSignedTime = contractSignedTime;
    }

    public String getContractExpiredTime() {
        return contractExpiredTime;
    }

    public void setContractExpiredTime(String contractExpiredTime) {
        this.contractExpiredTime = contractExpiredTime;
    }

    public String getContractTerminatedTime() {
        return contractTerminatedTime;
    }

    public void setContractTerminatedTime(String contractTerminatedTime) {
        this.contractTerminatedTime = contractTerminatedTime;
    }

    public String getContractModification() {
        return contractModification;
    }

    public void setContractModification(String contractModification) {
        this.contractModification = contractModification;
    }

    public String getContractTerminationMode() {
        return contractTerminationMode;
    }

    public void setContractTerminationMode(String contractTerminationMode) {
        this.contractTerminationMode = contractTerminationMode;
    }

    public String getContractTerminationRemark() {
        return contractTerminationRemark;
    }

    public void setContractTerminationRemark(String contractTerminationRemark) {
        this.contractTerminationRemark = contractTerminationRemark;
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }
}
