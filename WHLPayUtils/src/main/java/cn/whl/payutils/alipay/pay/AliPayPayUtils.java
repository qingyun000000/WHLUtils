package cn.whl.payutils.alipay.pay;

import cn.whl.payutils.alipay.utils.AliPayUtils;
import cn.whl.payutils.alipay.pay.vo.AliPayPayIn;
import cn.whl.payutils.alipay.pay.vo.AliPayPayOut;
import cn.whl.payutils.enums.PayType;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayTradePayModel;
import com.alipay.api.request.AlipayTradePayRequest;
import com.alipay.api.response.AlipayTradePayResponse;

/**
 * 阿里支付支付方法工具
 *
 * @author wuhailong
 */
public class AliPayPayUtils {

    public static AliPayPayOut pay(AliPayPayIn in) throws AlipayApiException, Exception {
        AliPayUtils.requireText(in.getOutTradeNo(), "outTradeNo");
        AliPayUtils.requireText(in.getSubject(), "subject");
        AliPayUtils.requireAmount(in.getTotalAmount(), "totalAmount");
        if (in.getAgreementParams() == null) {
            AliPayUtils.requireText(in.getAuthCode(), "authCode");
        }
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradePayRequest request = new AlipayTradePayRequest();
        if (!AliPayUtils.isBlank(in.getNotifyUrl())) {
            request.setNotifyUrl(in.getNotifyUrl());
        }

        AlipayTradePayModel model = new AlipayTradePayModel();
        model.setOutTradeNo(in.getOutTradeNo());
        model.setSubject(in.getSubject());
        model.setTotalAmount(in.getTotalAmount().toPlainString());
        if (!AliPayUtils.isBlank(in.getProductCode())) {
            model.setProductCode(in.getProductCode());
        }
        if (!AliPayUtils.isBlank(in.getScene())) {
            model.setScene(in.getScene());
        }
        if (!AliPayUtils.isBlank(in.getAuthCode())) {
            model.setAuthCode(in.getAuthCode());
        }
        if (in.getAgreementParams() != null) {
            model.setAgreementParams(in.getAgreementParams());
        }
        if (!AliPayUtils.isBlank(in.getBody())) {
            model.setBody(in.getBody());
        }
        if (!AliPayUtils.isBlank(in.getTimeoutExpress())) {
            model.setTimeoutExpress(in.getTimeoutExpress());
        }
        if (!AliPayUtils.isBlank(in.getMerchantOrderNo())) {
            model.setMerchantOrderNo(in.getMerchantOrderNo());
        }
        if (!AliPayUtils.isBlank(in.getDisablePayChannels())) {
            model.setDisablePayChannels(in.getDisablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getStoreId())) {
            model.setStoreId(in.getStoreId());
        }
        if (in.getBusinessParams() != null) {
            model.setBusinessParams(in.getBusinessParams());
        }
        if (in.getExtendParams() != null) {
            model.setExtendParams(in.getExtendParams());
        }
        if (in.getExtUserInfo() != null) {
            model.setExtUserInfo(in.getExtUserInfo());
        }
        request.setBizModel(model);

        AlipayTradePayResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayPayOut out = new AliPayPayOut();
        out.setPayType(PayType.PAY);
        AliPayUtils.fillOut(out, response);
        out.setOutTradeNo(response.getOutTradeNo());
        out.setTradeNo(response.getTradeNo());
        out.setTotalAmount(AliPayUtils.decimal(response.getTotalAmount()));
        out.setMerchantOrderNo(in.getMerchantOrderNo());
        out.setResultJson(response.getBody());
        return out;
    }
}
