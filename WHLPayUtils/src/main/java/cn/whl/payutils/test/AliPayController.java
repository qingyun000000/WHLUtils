package cn.whl.payutils.test;

import cn.whl.payutils.alipay.vo.AliPayIn;
import cn.whl.payutils.alipay.sign.vo.AliPaySignIn;
import cn.whl.payutils.alipay.sign.vo.AliPaySignOut;
import cn.whl.payutils.alipay.create.vo.AliPayCreateIn;
import cn.whl.payutils.alipay.create.vo.AliPayCreateOut;
import cn.whl.payutils.common.PayUtils;
import cn.whl.payutils.common.sign.SignOut;
import cn.whl.payutils.common.create.CreateOut;
import cn.whl.payutils.enums.PayType;
import java.math.BigDecimal;
import java.util.Random;

/**
 * 支付宝示例。凭据不写死在代码里，通过系统属性或环境变量注入：
 * -Dalipay.appId=xxx -Dalipay.privateKey=xxx -Dalipay.alipayPublicKey=xxx
 * 或环境变量 ALIPAY_APPID、ALIPAY_PRIVATEKEY、ALIPAY_ALIPAYPUBLICKEY。
 *
 * @author Administrator
 */
public class AliPayController {

    private static final String DEFAULT_SERVER_URL = "https://openapi.alipaydev.com/gateway.do";

    public static void main(String[] args) throws Exception {
        //create();
        //precreate();
        //wapPay();
        //pagePay();
        sign();
    }

    public static void sign() throws Exception {
        AliPaySignIn in = new AliPaySignIn();
        configure(in);

        in.setProductCode("GENERAL_WITHHOLDING");
        in.setPersonalProductCode("TEST");

        in.setPayType(PayType.SIGN);
        SignOut create = PayUtils.sign(in);

        System.out.println(create.getPlatform());
        System.out.println(create.getPayType());
        AliPaySignOut out = (AliPaySignOut) create;
        System.out.println(out.getForm());
    }

    public static void pagePay() throws Exception {
        AliPayCreateIn in = new AliPayCreateIn();
        configure(in);

        in.setOutTradeNo("CS_PAGE" + new Random().nextInt(1000000));
        in.setSubject("测试001");
        in.setTotalAmount(new BigDecimal("63.25"));
        in.setBody("ceshi0001");
        in.setTimeoutExpress("1h");
        in.setProductCode("FAST_INSTANT_TRADE_PAY");

        in.setPayType(PayType.PAGE);
        CreateOut create = PayUtils.create(in);

        System.out.println(create.getPlatform());
        System.out.println(create.getPayType());
        AliPayCreateOut out = (AliPayCreateOut) create;
        System.out.println(out.getForm());
    }

    public static void wapPay() throws Exception {
        AliPayCreateIn in = new AliPayCreateIn();
        configure(in);

        in.setOutTradeNo("CS_WAP" + new Random().nextInt(1000000));
        in.setSubject("测试002");
        in.setTotalAmount(BigDecimal.TEN);
        in.setBody("ceshi0002");
        in.setTimeoutExpress("1h");
        in.setProductCode("QUICK_WAP_PAY");
        in.setQuitUrl(setting("alipay.quitUrl", "https://localhost:8080/canteen/customer/invest.html"));

        in.setPayType(PayType.WAP);
        CreateOut create = PayUtils.create(in);

        System.out.println(create.getPlatform());
        System.out.println(create.getPayType());
        AliPayCreateOut out = (AliPayCreateOut) create;
        System.out.println(out.getForm());
    }

    public static void precreate() throws Exception {
        AliPayCreateIn in = new AliPayCreateIn();
        configure(in);

        in.setOutTradeNo("CS_PRE" + new Random().nextInt(1000000));
        in.setSubject("测试003");
        in.setTotalAmount(BigDecimal.TEN);
        in.setBody("ceshi0003");
        in.setTimeoutExpress("1h");
        in.setProductCode("FACE_TO_FACE_PAYMENT");
        in.setSellerId(setting("alipay.sellerId", null));

        in.setPayType(PayType.PRE);
        CreateOut create = PayUtils.create(in);

        System.out.println(create.getPlatform());
        System.out.println(create.getPayType());
        AliPayCreateOut out = (AliPayCreateOut) create;
        System.out.println(out.getCode());
        System.out.println(out.getMsg());
        System.out.println(out.getSubMsg());
        System.out.println(out.getOutTradeNo());
        System.out.println(out.getQrCode());
        System.out.println(out.getResultJson());
    }

    public static void create() throws Exception {
        AliPayCreateIn in = new AliPayCreateIn();
        configure(in);

        in.setOutTradeNo("CS" + new Random().nextInt(1000000));
        in.setSubject("测试004");
        in.setTotalAmount(new BigDecimal("0.11"));
        in.setBody("ceshi0004");
        in.setTimeoutExpress("1h");
        in.setProductCode("FACE_TO_FACE_PAYMENT");
        in.setSellerId(setting("alipay.sellerId", null));
        in.setBuyerId(required("alipay.buyerId"));

        in.setPayType(PayType.CREATE);
        CreateOut create = PayUtils.create(in);

        System.out.println(create.getPlatform());
        System.out.println(create.getPayType());
        AliPayCreateOut out = (AliPayCreateOut) create;
        System.out.println(out.getCode());
        System.out.println(out.getMsg());
        System.out.println(out.getSubMsg());
        System.out.println(out.getTradeNo());
        System.out.println(out.getOutTradeNo());
        System.out.println(out.getResultJson());
    }

    private static void configure(AliPayIn in) {
        in.setServerUrl(setting("alipay.serverUrl", DEFAULT_SERVER_URL));
        in.setAppId(required("alipay.appId"));
        in.setPrivateKey(required("alipay.privateKey"));
        in.setAlipayPublicKey(required("alipay.alipayPublicKey"));
        in.setNotifyUrl(setting("alipay.notifyUrl", ""));
        in.setReturnUrl(setting("alipay.returnUrl", "https://localhost:8080/canteen/customer/invest.html"));
    }

    private static String required(String key) {
        String value = setting(key, null);
        if (value == null) {
            throw new IllegalStateException("请通过 -D" + key + "=... 或环境变量 " + envName(key) + " 配置 " + key);
        }
        return value;
    }

    private static String setting(String key, String defaultValue) {
        String value = System.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            value = System.getenv(envName(key));
        }
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        return value;
    }

    private static String envName(String key) {
        return key.toUpperCase().replace('.', '_');
    }
}
