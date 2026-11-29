package cn.whl.payutils.wechatPay.vo;

/**
 * 微信支付回调参数公共部分
 *
 * @author wuhailong
 */
public class WeChatNotify extends WeChatIn {

    /**
     * 微信推送的原始 XML，由接入方从请求体读取后设置
     */
    private String xml;

    public String getXml() {
        return xml;
    }

    public void setXml(String xml) {
        this.xml = xml;
    }
}
