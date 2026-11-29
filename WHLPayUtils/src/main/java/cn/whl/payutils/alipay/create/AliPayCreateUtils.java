package cn.whl.payutils.alipay.create;

import cn.whl.payutils.alipay.utils.AliPayUtils;
import cn.whl.payutils.alipay.create.vo.AliPayCreateIn;
import cn.whl.payutils.alipay.create.vo.AliPayCreateOut;
import cn.whl.payutils.enums.PayType;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayResponse;
import com.alipay.api.domain.AlipayTradeAppPayModel;
import com.alipay.api.domain.AlipayTradeCreateModel;
import com.alipay.api.domain.AlipayTradePagePayModel;
import com.alipay.api.domain.AlipayTradePrecreateModel;
import com.alipay.api.domain.AlipayTradeWapPayModel;
import com.alipay.api.request.AlipayTradeAppPayRequest;
import com.alipay.api.request.AlipayTradeCreateRequest;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.request.AlipayTradePrecreateRequest;
import com.alipay.api.request.AlipayTradeWapPayRequest;
import com.alipay.api.response.AlipayTradeAppPayResponse;
import com.alipay.api.response.AlipayTradeCreateResponse;
import com.alipay.api.response.AlipayTradePrecreateResponse;

/**
 * 阿里支付创建订单方法工具
 *
 * @author wuhailong
 */
public class AliPayCreateUtils {

    /**
     * 扫码支付预下单，返回二维码内容
     * @param in
     * @return 
     * @throws com.alipay.api.AlipayApiException
     */
    public static AliPayCreateOut preCreate(AliPayCreateIn in) throws AlipayApiException, Exception {
        checkBase(in);
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradePrecreateRequest request = new AlipayTradePrecreateRequest();
        setNotifyAndReturnUrl(request, in);

        AlipayTradePrecreateModel model = new AlipayTradePrecreateModel();
        model.setOutTradeNo(in.getOutTradeNo());
        model.setSubject(in.getSubject());
        model.setTotalAmount(in.getTotalAmount().toPlainString());
        if (!AliPayUtils.isBlank(in.getBody())) {
            model.setBody(in.getBody());
        }
        if (!AliPayUtils.isBlank(in.getTimeoutExpress())) {
            model.setTimeoutExpress(in.getTimeoutExpress());
        }
        if (!AliPayUtils.isBlank(in.getMerchantOrderNo())) {
            model.setMerchantOrderNo(in.getMerchantOrderNo());
        }
        if (!AliPayUtils.isBlank(in.getEnablePayChannels())) {
            model.setEnablePayChannels(in.getEnablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getDisablePayChannels())) {
            model.setDisablePayChannels(in.getDisablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getStoreId())) {
            model.setStoreId(in.getStoreId());
        }
        if (!AliPayUtils.isBlank(in.getSellerId())) {
            model.setSellerId(in.getSellerId());
        }
        if (in.getExtendParams() != null) {
            model.setExtendParams(in.getExtendParams());
        }
        if (in.getExtUserInfo() != null) {
            model.setExtUserInfo(in.getExtUserInfo());
        }
        request.setBizModel(model);

        AlipayTradePrecreateResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayCreateOut out = new AliPayCreateOut();
        out.setPayType(PayType.PRE);
        AliPayUtils.fillOut(out, response);
        out.setOutTradeNo(response.getOutTradeNo());
        out.setQrCode(response.getQrCode());
        out.setResultJson(response.getBody());
        return out;
    }

    /**
     * 统一收单交易创建，返回支付宝交易号
     * @param in
     * @return 
     * @throws com.alipay.api.AlipayApiException
     */
    public static AliPayCreateOut create(AliPayCreateIn in) throws AlipayApiException, Exception {
        checkBase(in);
        AliPayUtils.requireText(in.getProductCode(), "productCode");
        AliPayUtils.requireText(in.getBuyerId(), "buyerId");
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradeCreateRequest request = new AlipayTradeCreateRequest();
        setNotifyAndReturnUrl(request, in);

        AlipayTradeCreateModel model = new AlipayTradeCreateModel();
        model.setOutTradeNo(in.getOutTradeNo());
        model.setSubject(in.getSubject());
        model.setTotalAmount(in.getTotalAmount().toPlainString());
        model.setProductCode(in.getProductCode());
        model.setBuyerId(in.getBuyerId());
        if (!AliPayUtils.isBlank(in.getBuyerLogonId())) {
            model.setBuyerLogonId(in.getBuyerLogonId());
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
        if (!AliPayUtils.isBlank(in.getEnablePayChannels())) {
            model.setEnablePayChannels(in.getEnablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getDisablePayChannels())) {
            model.setDisablePayChannels(in.getDisablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getStoreId())) {
            model.setStoreId(in.getStoreId());
        }
        if (!AliPayUtils.isBlank(in.getSellerId())) {
            model.setSellerId(in.getSellerId());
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
        if (in.getGoodsDetails() != null && !in.getGoodsDetails().isEmpty()) {
            model.setGoodsDetail(in.getGoodsDetails());
        }
        if (in.getRoyaltyInfo() != null) {
            model.setRoyaltyInfo(in.getRoyaltyInfo());
        }
        if (in.getSettleInfo() != null) {
            model.setSettleInfo(in.getSettleInfo());
        }
        if (in.getSubMerchant() != null) {
            model.setSubMerchant(in.getSubMerchant());
        }
        request.setBizModel(model);

        AlipayTradeCreateResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayCreateOut out = new AliPayCreateOut();
        out.setPayType(PayType.CREATE);
        AliPayUtils.fillOut(out, response);
        out.setOutTradeNo(response.getOutTradeNo());
        out.setTradeNo(response.getTradeNo());
        out.setTotalAmount(in.getTotalAmount());
        out.setSellerId(in.getSellerId());
        out.setMerchantOrderNo(in.getMerchantOrderNo());
        out.setResultJson(response.getBody());
        return out;
    }

    /**
     * 手机网站支付，返回用于跳转的表单
     * @param in
     * @return 
     * @throws com.alipay.api.AlipayApiException
     */
    public static AliPayCreateOut wapPay(AliPayCreateIn in) throws AlipayApiException, Exception {
        checkBase(in);
        AliPayUtils.requireText(in.getProductCode(), "productCode");
        AliPayUtils.requireText(in.getQuitUrl(), "quitUrl");
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradeWapPayRequest request = new AlipayTradeWapPayRequest();
        setNotifyAndReturnUrl(request, in);

        AlipayTradeWapPayModel model = new AlipayTradeWapPayModel();
        model.setOutTradeNo(in.getOutTradeNo());
        model.setSubject(in.getSubject());
        model.setTotalAmount(in.getTotalAmount().toPlainString());
        model.setProductCode(in.getProductCode());
        model.setQuitUrl(in.getQuitUrl());
        if (!AliPayUtils.isBlank(in.getBody())) {
            model.setBody(in.getBody());
        }
        if (!AliPayUtils.isBlank(in.getTimeoutExpress())) {
            model.setTimeoutExpress(in.getTimeoutExpress());
        }
        if (!AliPayUtils.isBlank(in.getTimeExpire())) {
            model.setTimeExpire(in.getTimeExpire());
        }
        if (!AliPayUtils.isBlank(in.getGoodsType())) {
            model.setGoodsType(in.getGoodsType());
        }
        if (!AliPayUtils.isBlank(in.getPassbackParams())) {
            model.setPassbackParams(in.getPassbackParams());
        }
        if (!AliPayUtils.isBlank(in.getPromoParams())) {
            model.setPromoParams(in.getPromoParams());
        }
        if (!AliPayUtils.isBlank(in.getMerchantOrderNo())) {
            model.setMerchantOrderNo(in.getMerchantOrderNo());
        }
        if (!AliPayUtils.isBlank(in.getEnablePayChannels())) {
            model.setEnablePayChannels(in.getEnablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getDisablePayChannels())) {
            model.setDisablePayChannels(in.getDisablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getStoreId())) {
            model.setStoreId(in.getStoreId());
        }
        if (!AliPayUtils.isBlank(in.getSpecifiedChannel())) {
            model.setSpecifiedChannel(in.getSpecifiedChannel());
        }
        if (!AliPayUtils.isBlank(in.getAuthToken())) {
            model.setAuthToken(in.getAuthToken());
        }
        if (in.getExtendParams() != null) {
            model.setExtendParams(in.getExtendParams());
        }
        if (in.getExtUserInfo() != null) {
            model.setExtUserInfo(in.getExtUserInfo());
        }
        if (in.getRoyaltyInfo() != null) {
            model.setRoyaltyInfo(in.getRoyaltyInfo());
        }
        if (in.getSettleInfo() != null) {
            model.setSettleInfo(in.getSettleInfo());
        }
        if (in.getSubMerchant() != null) {
            model.setSubMerchant(in.getSubMerchant());
        }
        request.setBizModel(model);

        String form = formOf(alipayClient.pageExecute(request));

        AliPayCreateOut out = new AliPayCreateOut();
        out.setPayType(PayType.WAP);
        out.setForm(form);
        return out;
    }

    /**
     * 电脑网站支付，返回用于跳转的表单
     * @param in
     * @return 
     * @throws com.alipay.api.AlipayApiException
     */
    public static AliPayCreateOut pagePay(AliPayCreateIn in) throws AlipayApiException, Exception {
        checkBase(in);
        AliPayUtils.requireText(in.getProductCode(), "productCode");
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
        setNotifyAndReturnUrl(request, in);

        AlipayTradePagePayModel model = new AlipayTradePagePayModel();
        model.setOutTradeNo(in.getOutTradeNo());
        model.setSubject(in.getSubject());
        model.setTotalAmount(in.getTotalAmount().toPlainString());
        model.setProductCode(in.getProductCode());
        if (!AliPayUtils.isBlank(in.getBody())) {
            model.setBody(in.getBody());
        }
        if (!AliPayUtils.isBlank(in.getTimeoutExpress())) {
            model.setTimeoutExpress(in.getTimeoutExpress());
        }
        if (!AliPayUtils.isBlank(in.getTimeExpire())) {
            model.setTimeExpire(in.getTimeExpire());
        }
        if (!AliPayUtils.isBlank(in.getGoodsType())) {
            model.setGoodsType(in.getGoodsType());
        }
        if (!AliPayUtils.isBlank(in.getPassbackParams())) {
            model.setPassbackParams(in.getPassbackParams());
        }
        if (!AliPayUtils.isBlank(in.getPromoParams())) {
            model.setPromoParams(in.getPromoParams());
        }
        if (!AliPayUtils.isBlank(in.getMerchantOrderNo())) {
            model.setMerchantOrderNo(in.getMerchantOrderNo());
        }
        if (!AliPayUtils.isBlank(in.getEnablePayChannels())) {
            model.setEnablePayChannels(in.getEnablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getDisablePayChannels())) {
            model.setDisablePayChannels(in.getDisablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getStoreId())) {
            model.setStoreId(in.getStoreId());
        }
        if (!AliPayUtils.isBlank(in.getQrPayMode())) {
            model.setQrPayMode(in.getQrPayMode());
        }
        if (in.getQrcodeWidth() != null) {
            model.setQrcodeWidth(in.getQrcodeWidth());
        }
        if (!AliPayUtils.isBlank(in.getIntegrationType())) {
            model.setIntegrationType(in.getIntegrationType());
        }
        if (!AliPayUtils.isBlank(in.getRequestFromUrl())) {
            model.setRequestFromUrl(in.getRequestFromUrl());
        }
        if (in.getExtendParams() != null) {
            model.setExtendParams(in.getExtendParams());
        }
        if (in.getExtUserInfo() != null) {
            model.setExtUserInfo(in.getExtUserInfo());
        }
        if (in.getGoodsDetails() != null && !in.getGoodsDetails().isEmpty()) {
            model.setGoodsDetail(in.getGoodsDetails());
        }
        if (in.getAgreementSignParams() != null) {
            model.setAgreementSignParams(in.getAgreementSignParams());
        }
        if (in.getRoyaltyInfo() != null) {
            model.setRoyaltyInfo(in.getRoyaltyInfo());
        }
        if (in.getSubMerchant() != null) {
            model.setSubMerchant(in.getSubMerchant());
        }
        if (in.getSettleInfo() != null) {
            model.setSettleInfo(in.getSettleInfo());
        }
        if (in.getInvoiceInfo() != null) {
            model.setInvoiceInfo(in.getInvoiceInfo());
        }
        request.setBizModel(model);

        String form = formOf(alipayClient.pageExecute(request));

        AliPayCreateOut out = new AliPayCreateOut();
        out.setPayType(PayType.PAGE);
        out.setForm(form);
        return out;
    }

    /**
     * APP 支付，返回客户端调起支付使用的订单串
     * @param in
     * @return 
     * @throws com.alipay.api.AlipayApiException
     */
    public static AliPayCreateOut appPay(AliPayCreateIn in) throws AlipayApiException, Exception {
        checkBase(in);
        AliPayUtils.requireText(in.getProductCode(), "productCode");
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
        if (!AliPayUtils.isBlank(in.getNotifyUrl())) {
            request.setNotifyUrl(in.getNotifyUrl());
        }

        AlipayTradeAppPayModel model = new AlipayTradeAppPayModel();
        model.setOutTradeNo(in.getOutTradeNo());
        model.setSubject(in.getSubject());
        model.setTotalAmount(in.getTotalAmount().toPlainString());
        model.setProductCode(in.getProductCode());
        if (!AliPayUtils.isBlank(in.getBody())) {
            model.setBody(in.getBody());
        }
        if (!AliPayUtils.isBlank(in.getTimeoutExpress())) {
            model.setTimeoutExpress(in.getTimeoutExpress());
        }
        if (!AliPayUtils.isBlank(in.getTimeExpire())) {
            model.setTimeExpire(in.getTimeExpire());
        }
        if (!AliPayUtils.isBlank(in.getGoodsType())) {
            model.setGoodsType(in.getGoodsType());
        }
        if (!AliPayUtils.isBlank(in.getPassbackParams())) {
            model.setPassbackParams(in.getPassbackParams());
        }
        if (!AliPayUtils.isBlank(in.getPromoParams())) {
            model.setPromoParams(in.getPromoParams());
        }
        if (!AliPayUtils.isBlank(in.getMerchantOrderNo())) {
            model.setMerchantOrderNo(in.getMerchantOrderNo());
        }
        if (!AliPayUtils.isBlank(in.getEnablePayChannels())) {
            model.setEnablePayChannels(in.getEnablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getDisablePayChannels())) {
            model.setDisablePayChannels(in.getDisablePayChannels());
        }
        if (!AliPayUtils.isBlank(in.getStoreId())) {
            model.setStoreId(in.getStoreId());
        }
        if (!AliPayUtils.isBlank(in.getSpecifiedChannel())) {
            model.setSpecifiedChannel(in.getSpecifiedChannel());
        }
        if (in.getExtendParams() != null) {
            model.setExtendParams(in.getExtendParams());
        }
        if (in.getExtUserInfo() != null) {
            model.setExtUserInfo(in.getExtUserInfo());
        }
        if (in.getGoodsDetails() != null && !in.getGoodsDetails().isEmpty()) {
            model.setGoodsDetail(in.getGoodsDetails());
        }
        if (in.getRoyaltyInfo() != null) {
            model.setRoyaltyInfo(in.getRoyaltyInfo());
        }
        if (in.getSubMerchant() != null) {
            model.setSubMerchant(in.getSubMerchant());
        }
        if (in.getSettleInfo() != null) {
            model.setSettleInfo(in.getSettleInfo());
        }
        if (in.getInvoiceInfo() != null) {
            model.setInvoiceInfo(in.getInvoiceInfo());
        }
        request.setBizModel(model);

        AlipayTradeAppPayResponse response = alipayClient.sdkExecute(request);
        if (AliPayUtils.isBlank(response.getBody())) {
            throw new Exception("支付宝生成 APP 支付订单串失败：" + AliPayUtils.errorMessage(response));
        }

        AliPayCreateOut out = new AliPayCreateOut();
        out.setPayType(PayType.APP);
        out.setForm(response.getBody());
        out.setOutTradeNo(response.getOutTradeNo());
        out.setTradeNo(response.getTradeNo());
        out.setTotalAmount(AliPayUtils.decimal(response.getTotalAmount()));
        out.setSellerId(response.getSellerId());
        out.setMerchantOrderNo(response.getMerchantOrderNo());
        return out;
    }

    private static void checkBase(AliPayCreateIn in) {
        AliPayUtils.requireText(in.getOutTradeNo(), "outTradeNo");
        AliPayUtils.requireText(in.getSubject(), "subject");
        AliPayUtils.requireAmount(in.getTotalAmount(), "totalAmount");
    }

    private static void setNotifyAndReturnUrl(com.alipay.api.AlipayRequest<?> request, AliPayCreateIn in) {
        if (!AliPayUtils.isBlank(in.getNotifyUrl())) {
            request.setNotifyUrl(in.getNotifyUrl());
        }
        if (!AliPayUtils.isBlank(in.getReturnUrl())) {
            request.setReturnUrl(in.getReturnUrl());
        }
    }

    private static String formOf(AlipayResponse response) throws Exception {
        if (AliPayUtils.isBlank(response.getBody())) {
            throw new Exception("支付宝生成支付表单失败：" + AliPayUtils.errorMessage(response));
        }
        return response.getBody();
    }
}
