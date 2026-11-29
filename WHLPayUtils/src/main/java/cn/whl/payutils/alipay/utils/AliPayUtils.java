package cn.whl.payutils.alipay.utils;

import cn.whl.payutils.alipay.vo.AliPayIn;
import cn.whl.payutils.alipay.vo.AliPayNotifyIn;
import cn.whl.payutils.alipay.vo.AliPayOut;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayResponse;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import java.math.BigDecimal;
import java.util.Map;

/**
 * 支付宝公共工具
 *
 * @author wuhailong
 */
public final class AliPayUtils {

    private AliPayUtils() {
    }

    public static AlipayClient client(AliPayIn in) {
        requireCredentials(in);
        return new DefaultAlipayClient(in.getServerUrl(), in.getAppId(), in.getPrivateKey(),
                in.getFormat(), in.getCharSet(), in.getAlipayPublicKey(), in.getSignType());
    }

    public static void requireCredentials(AliPayIn in) {
        if (in == null) {
            throw new IllegalArgumentException("支付宝参数不能为空");
        }
        requireText(in.getServerUrl(), "serverUrl");
        requireText(in.getAppId(), "appId");
        requireText(in.getPrivateKey(), "privateKey");
        requireText(in.getAlipayPublicKey(), "alipayPublicKey");
    }

    public static void requireText(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("支付宝参数 " + name + " 不能为空");
        }
    }

    public static void requireAmount(BigDecimal value, String name) {
        if (value == null || value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("支付宝参数 " + name + " 必须大于 0");
        }
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static void checkResponse(AlipayResponse response) throws Exception {
        if (response == null) {
            throw new Exception("支付宝未返回结果");
        }
        if (!response.isSuccess()) {
            throw new Exception("支付宝接口调用失败[" + response.getCode() + "/" + response.getSubCode() + "]："
                    + errorMessage(response));
        }
    }

    public static String errorMessage(AlipayResponse response) {
        if (response == null) {
            return "未知错误";
        }
        if (!isBlank(response.getSubMsg())) {
            return response.getSubMsg();
        }
        if (!isBlank(response.getMsg())) {
            return response.getMsg();
        }
        return "未知错误";
    }

    public static void fillOut(AliPayOut out, AlipayResponse response) {
        out.setCode(response.getCode());
        out.setMsg(response.getMsg());
        out.setSubCode(response.getSubCode());
        out.setSubMsg(response.getSubMsg());
    }

    public static BigDecimal decimal(String value) {
        if (isBlank(value)) {
            return null;
        }
        return new BigDecimal(value);
    }

    public static double toDouble(String value) {
        BigDecimal amount = decimal(value);
        return amount == null ? 0D : amount.doubleValue();
    }

    /**
     * 校验支付宝异步通知的签名与 app_id。调用前必须把原始请求参数放入
     * {@link AliPayNotifyIn#setParams(Map)}。
     */
    public static void verifyNotify(AliPayNotifyIn in) throws AlipayApiException {
        if (in == null) {
            throw new IllegalArgumentException("支付宝回调参数不能为空");
        }
        Map<String, String> params = in.getParams();
        if (params == null || params.isEmpty()) {
            throw new IllegalArgumentException("支付宝回调参数 params 不能为空，请放入原始请求参数");
        }
        requireText(in.getAlipayPublicKey(), "alipayPublicKey");
        String charset = isBlank(in.getCharset()) ? "UTF-8" : in.getCharset();
        String signType = isBlank(in.getSign_type()) ? in.getSignType() : in.getSign_type();
        if (!AlipaySignature.rsaCheckV1(params, in.getAlipayPublicKey(), charset, signType)) {
            throw new IllegalArgumentException("支付宝回调验签失败");
        }
        String notifyAppId = params.get("app_id");
        if (!isBlank(in.getAppId()) && !isBlank(notifyAppId) && !in.getAppId().equals(notifyAppId)) {
            throw new IllegalArgumentException("支付宝回调 app_id 不匹配");
        }
    }

    public static String notifySuccess() {
        return "success";
    }

    public static String notifyFailure() {
        return "failure";
    }
}
