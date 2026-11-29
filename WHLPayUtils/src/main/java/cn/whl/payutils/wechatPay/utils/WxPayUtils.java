package cn.whl.payutils.wechatPay.utils;

import cn.whl.payutils.wechatPay.utils.SignType;
import cn.whl.payutils.utils.HttpUtil;
import cn.whl.payutils.wechatPay.vo.WeChatIn;
import java.math.BigDecimal;
import java.util.Map;
import java.util.TreeMap;

/**
 * 微信支付 v2 请求/响应/回调处理
 *
 * @author wuhailong
 */
public final class WxPayUtils {

    private WxPayUtils() {
    }

    /**
     * 标准接口公共参数：appid、mch_id、nonce_str、sign_type
     */
    public static Map<String, String> commonParams(WeChatIn in) {
        Map<String, String> params = new TreeMap<>();
        params.put("appid", in.getAppId());
        params.put("mch_id", in.getMchId());
        params.put("nonce_str", WxUtil.nonceStr());
        if (in.getSignTypeEnum() == SignType.HMACSHA256) {
            params.put("sign_type", "HMAC-SHA256");
        }
        return params;
    }

    /**
     * 发起微信支付请求
     *
     * @param url     完整请求地址
     * @param params  业务参数
     * @param in      商户配置
     * @param useCert 是否使用商户 API 证书
     */
    public static Response request(String url, Map<String, String> params, WeChatIn in, boolean useCert) throws Exception {
        requireCredentials(in);
        if (!params.containsKey("nonce_str")) {
            params.put("nonce_str", WxUtil.nonceStr());
        }
        String xml = WxUtil.generateSignedXml(params, in.getKey(), in.getSignTypeEnum());

        String certPath = null;
        String certPassword = null;
        if (useCert) {
            certPath = requireCert(in);
            certPassword = in.getEffectiveCertPassword();
        }

        String responseXml = HttpUtil.doPostXml(url, xml, certPath, certPassword);
        Response response = new Response(WxUtil.xmlToMap(responseXml), responseXml);
        check(response.getData());
        if (response.getData().get("sign") != null
                && !WxUtil.verifySign(response.getData(), in.getKey(), in.getSignTypeEnum())) {
            throw new Exception("微信响应签名验证失败");
        }
        return response;
    }

    /**
     * 解析并校验微信回调
     */
    public static Response parseNotify(String xml, WeChatIn in) throws Exception {
        requireCredentials(in);
        if (xml == null || xml.trim().isEmpty()) {
            throw new IllegalArgumentException("微信回调 XML 不能为空");
        }
        Map<String, String> data = WxUtil.xmlToMap(xml);
        checkNotifyHead(data);
        if (!WxUtil.verifySign(data, in.getKey(), in.getSignTypeEnum())) {
            throw new Exception("微信回调签名验证失败");
        }
        checkMerchant(data, in);
        return new Response(data, xml);
    }

    /**
     * 解析微信退款回调。退款回调不携带 sign，安全性由 req_info 加密保证。
     */
    public static Map<String, String> parseRefundNotify(String xml, WeChatIn in) throws Exception {
        requireCredentials(in);
        if (xml == null || xml.trim().isEmpty()) {
            throw new IllegalArgumentException("微信退款回调 XML 不能为空");
        }
        Map<String, String> data = WxUtil.xmlToMap(xml);
        checkNotifyHead(data);
        checkMerchant(data, in);
        return data;
    }

    private static void checkNotifyHead(Map<String, String> data) throws Exception {
        if (data.containsKey("return_code") && !"SUCCESS".equals(data.get("return_code"))) {
            throw new Exception("微信回调失败：" + data.get("return_msg"));
        }
    }

    private static void checkMerchant(Map<String, String> data, WeChatIn in) throws Exception {
        if (!isBlank(in.getAppId()) && !isBlank(data.get("appid"))
                && !in.getAppId().equals(data.get("appid"))) {
            throw new Exception("微信回调 appid 不匹配");
        }
        if (!isBlank(in.getMchId()) && !isBlank(data.get("mch_id"))
                && !in.getMchId().equals(data.get("mch_id"))) {
            throw new Exception("微信回调 mch_id 不匹配");
        }
    }

    /**
     * 校验商户配置，避免使用空配置签名
     */
    public static void requireCredentials(WeChatIn in) {
        if (isBlank(in.getAppId())) {
            throw new IllegalArgumentException("appId 不能为空");
        }
        if (isBlank(in.getMchId())) {
            throw new IllegalArgumentException("mchId 不能为空");
        }
        if (isBlank(in.getKey())) {
            throw new IllegalArgumentException("key 不能为空");
        }
    }

    /**
     * 检查微信响应状态，失败时抛出异常
     */
    public static void check(Map<String, String> data) throws Exception {
        if (!"SUCCESS".equals(data.get("return_code"))) {
            throw new Exception("微信支付请求失败：" + nullToEmpty(data.get("return_msg")));
        }
        if (data.get("result_code") != null && !"SUCCESS".equals(data.get("result_code"))) {
            throw new Exception("微信支付业务失败：" + nullToEmpty(data.get("err_code"))
                    + " " + nullToEmpty(data.get("err_code_des")));
        }
    }

    public static String url(WeChatIn in, String path) {
        return in.getEffectiveGatewayUrl() + path;
    }

    public static String requireCert(WeChatIn in) {
        if (isBlank(in.getCertPath())) {
            throw new IllegalArgumentException("该接口需要商户 API 证书，请设置 certPath 与 certPassword");
        }
        return in.getCertPath();
    }

    public static void putIfNotEmpty(Map<String, String> params, String key, String value) {
        if (!isBlank(value)) {
            params.put(key, value);
        }
    }

    public static BigDecimal amount(Map<String, String> data, String key) {
        return WxUtil.fenToYuanAmount(data.get(key));
    }

    public static int intValue(String value, int defaultValue) {
        if (isBlank(value)) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private static String nullToEmpty(String value) {
        return value == null ? "" : value;
    }

    /**
     * 微信响应：解析后的字段 + 原始 XML
     */
    public static final class Response {

        private final Map<String, String> data;

        private final String rawXml;

        public Response(Map<String, String> data, String rawXml) {
            this.data = data;
            this.rawXml = rawXml;
        }

        public Map<String, String> getData() {
            return data;
        }

        public String getRawXml() {
            return rawXml;
        }
    }
}
