package cn.whl.payutils.alipay.sign;

import cn.whl.payutils.alipay.utils.AliPayUtils;
import cn.whl.payutils.alipay.sign.vo.AliPaySignIn;
import cn.whl.payutils.alipay.sign.vo.AliPaySignOut;
import cn.whl.payutils.enums.PayType;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayUserAgreementPageSignModel;
import com.alipay.api.request.AlipayUserAgreementPageSignRequest;
import com.alipay.api.response.AlipayUserAgreementPageSignResponse;

/**
 * 阿里支付代扣签约方法
 *
 * @author wuhailong
 */
public class AliPaySignUtils {

    public static AliPaySignOut sign(AliPaySignIn in) throws AlipayApiException, Exception {
        AliPayUtils.requireText(in.getPersonalProductCode(), "personalProductCode");
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayUserAgreementPageSignRequest request = new AlipayUserAgreementPageSignRequest();
        if (!AliPayUtils.isBlank(in.getNotifyUrl())) {
            request.setNotifyUrl(in.getNotifyUrl());
        }
        if (!AliPayUtils.isBlank(in.getReturnUrl())) {
            request.setReturnUrl(in.getReturnUrl());
        }

        AlipayUserAgreementPageSignModel model = new AlipayUserAgreementPageSignModel();
        model.setPersonalProductCode(in.getPersonalProductCode());
        if (!AliPayUtils.isBlank(in.getProductCode())) {
            model.setProductCode(in.getProductCode());
        }
        if (!AliPayUtils.isBlank(in.getExternalLogonId())) {
            model.setExternalLogonId(in.getExternalLogonId());
        }
        if (!AliPayUtils.isBlank(in.getSignScene())) {
            model.setSignScene(in.getSignScene());
        }
        if (!AliPayUtils.isBlank(in.getExternalAgreementNo())) {
            model.setExternalAgreementNo(in.getExternalAgreementNo());
        }
        if (!AliPayUtils.isBlank(in.getThirdPartyType())) {
            model.setThirdPartyType(in.getThirdPartyType());
        }
        if (!AliPayUtils.isBlank(in.getSignValidityPeriod())) {
            model.setSignValidityPeriod(in.getSignValidityPeriod());
        }
        if (!AliPayUtils.isBlank(in.getPromoParams())) {
            model.setPromoParams(in.getPromoParams());
        }
        if (!AliPayUtils.isBlank(in.getAgreementEffectType())) {
            model.setAgreementEffectType(in.getAgreementEffectType());
        }
        if (!AliPayUtils.isBlank(in.getUserAgeRange())) {
            model.setUserAgeRange(in.getUserAgeRange());
        }
        if (in.getZmAuthParams() != null) {
            model.setZmAuthParams(in.getZmAuthParams());
        }
        if (in.getProdParams() != null) {
            model.setProdParams(in.getProdParams());
        }
        if (in.getAccessParams() != null) {
            model.setAccessParams(in.getAccessParams());
        }
        if (in.getSubMerchantParams() != null) {
            model.setSubMerchant(in.getSubMerchantParams());
        }
        if (in.getDeviceParams() != null) {
            model.setDeviceParams(in.getDeviceParams());
        }
        if (in.getIdentityParams() != null) {
            model.setIdentityParams(in.getIdentityParams());
        }
        if (in.getPeriodRuleParams() != null) {
            model.setPeriodRuleParams(in.getPeriodRuleParams());
        }
        request.setBizModel(model);

        AlipayUserAgreementPageSignResponse response = alipayClient.pageExecute(request);
        if (AliPayUtils.isBlank(response.getBody())) {
            throw new Exception("支付宝生成签约表单失败：" + AliPayUtils.errorMessage(response));
        }

        AliPaySignOut out = new AliPaySignOut();
        out.setPayType(PayType.SIGN);
        out.setForm(response.getBody());
        out.setExternalAgreementNo(in.getExternalAgreementNo());
        return out;
    }
}
