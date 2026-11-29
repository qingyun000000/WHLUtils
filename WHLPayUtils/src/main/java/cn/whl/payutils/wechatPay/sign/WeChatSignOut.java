package cn.whl.payutils.wechatPay.sign;

import cn.whl.payutils.common.sign.SignOut;
import cn.whl.payutils.wechatPay.vo.WeChatOut;

/**
 * 微信委托代扣预签约返回参数
 *
 * @author wuhailong
 */
public class WeChatSignOut extends WeChatOut implements SignOut {

    private String preEntrustWebId;

    /**
     * 用户跳转签约地址
     */
    private String entrustUrl;

    private String contractCode;

    public String getPreEntrustWebId() {
        return preEntrustWebId;
    }

    public void setPreEntrustWebId(String preEntrustWebId) {
        this.preEntrustWebId = preEntrustWebId;
    }

    public String getEntrustUrl() {
        return entrustUrl;
    }

    public void setEntrustUrl(String entrustUrl) {
        this.entrustUrl = entrustUrl;
    }

    public String getContractCode() {
        return contractCode;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }
}
