package cn.whl.payutils.test;

import cn.whl.payutils.common.PayUtils;
import cn.whl.payutils.common.pay.PayNotifyResult;
import cn.whl.payutils.wechatPay.utils.WxUtil;
import cn.whl.payutils.wechatPay.create.WeChatCrateOut;
import cn.whl.payutils.wechatPay.create.WeChatCreateIn;
import cn.whl.payutils.wechatPay.pay.WeChatPayNotify;
import java.math.BigDecimal;

/**
 * 微信支付调用示例
 *
 * @author wuhailong
 */
public class WxPayController {

    private static final String APP_ID = "wx1234567890abcdef";
    private static final String MCH_ID = "1230000109";
    private static final String API_KEY = "192006250b4c09247ec02edce69f6a2d";

    public static void main(String[] args) throws Exception {
        createJsapiOrder();
    }

    /**
     * JSAPI 统一下单，返回 prepay_id 与可直接用于 wx.chooseWXPay 的 payParams
     */
    private static void createJsapiOrder() throws Exception {
        WeChatCreateIn in = new WeChatCreateIn();
        in.setAppId(APP_ID);
        in.setMchId(MCH_ID);
        in.setKey(API_KEY);
        in.setTradeType("JSAPI");
        in.setOutTradeNo("TEST" + System.currentTimeMillis());
        in.setBody("测试商品");
        in.setTotalFee(new BigDecimal("0.01"));
        in.setSpbillCreateIp("127.0.0.1");
        in.setOpenId("oUpF8uMuAJO_M2pxb1Q9zNjWeS6o");
        in.setNotifyUrl("https://example.com/wx/payNotify");

        WeChatCrateOut out = (WeChatCrateOut) PayUtils.create(in);
        System.out.println("prepay_id: " + out.getPrepayId());
        System.out.println("payParams: " + out.getPayParams());
    }

    /**
     * 支付结果回调，由接收微信 POST XML 的接口调用
     *
     * @return 应答给微信的 XML
     */
    public static String payNotify(String requestBody) throws Exception {
        WeChatPayNotify in = new WeChatPayNotify();
        in.setAppId(APP_ID);
        in.setMchId(MCH_ID);
        in.setKey(API_KEY);
        in.setXml(requestBody);

        PayNotifyResult result = PayUtils.payNotify(in);
        System.out.println("outTradeNo: " + result.getOutTradeNo()
                + ", tradeNo: " + result.getTradeNo()
                + ", payAmt: " + result.getPayAmt());
        return WxUtil.notifySuccessResponse();
    }
}
