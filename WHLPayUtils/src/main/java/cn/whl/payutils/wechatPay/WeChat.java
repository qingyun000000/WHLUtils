package cn.whl.payutils.wechatPay;

import cn.whl.payutils.wechatPay.utils.WxUtil;
import cn.whl.payutils.wechatPay.utils.WxPayUtils;
import cn.whl.payutils.wechatPay.utils.SignType;
import cn.whl.payutils.common.Pay;
import cn.whl.payutils.enums.PayType;
import cn.whl.payutils.wechatPay.accountQuery.WeChatAccountQueryIn;
import cn.whl.payutils.wechatPay.accountQuery.WeChatAccountQueryOut;
import cn.whl.payutils.wechatPay.close.WeChatCloseIn;
import cn.whl.payutils.wechatPay.close.WeChatCloseNotify;
import cn.whl.payutils.wechatPay.close.WeChatCloseNotifyResult;
import cn.whl.payutils.wechatPay.close.WeChatCloseOut;
import cn.whl.payutils.wechatPay.create.WeChatCrateOut;
import cn.whl.payutils.wechatPay.create.WeChatCreateIn;
import cn.whl.payutils.wechatPay.vo.WeChatOut;
import cn.whl.payutils.wechatPay.payByMch.WeChatPayByMchIn;
import cn.whl.payutils.wechatPay.payByMch.WeChatPayByMchNotify;
import cn.whl.payutils.wechatPay.payByMch.WeChatPayByMchNotifyResult;
import cn.whl.payutils.wechatPay.payByMch.WeChatPayByMchOut;
import cn.whl.payutils.wechatPay.payByMch.WeChatPayByMchQueryIn;
import cn.whl.payutils.wechatPay.payByMch.WeChatPayByMchQueryOut;
import cn.whl.payutils.wechatPay.pay.WeChatPayIn;
import cn.whl.payutils.wechatPay.pay.WeChatPayNotify;
import cn.whl.payutils.wechatPay.pay.WeChatPayNotifyResult;
import cn.whl.payutils.wechatPay.pay.WeChatPayOut;
import cn.whl.payutils.wechatPay.query.WeChatQueryIn;
import cn.whl.payutils.wechatPay.query.WeChatQueryOut;
import cn.whl.payutils.wechatPay.refund.WeChatRefundDetail;
import cn.whl.payutils.wechatPay.refund.WeChatRefundIn;
import cn.whl.payutils.wechatPay.refund.WeChatRefundNotify;
import cn.whl.payutils.wechatPay.refund.WeChatRefundNotifyResult;
import cn.whl.payutils.wechatPay.refund.WeChatRefundOut;
import cn.whl.payutils.wechatPay.refund.WeChatRefundQueryIn;
import cn.whl.payutils.wechatPay.refund.WeChatRefundQueryOut;
import cn.whl.payutils.wechatPay.sign.WeChatSignIn;
import cn.whl.payutils.wechatPay.sign.WeChatSignNotifyIn;
import cn.whl.payutils.wechatPay.sign.WeChatSignNotifyResult;
import cn.whl.payutils.wechatPay.sign.WeChatSignOut;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * 微信支付实现（微信支付 v2，XML + MD5/HMAC-SHA256）
 *
 * @author wuhailong
 */
public class WeChat implements Pay<
        WeChatCreateIn, WeChatCrateOut,
        WeChatPayIn, WeChatPayOut,
        WeChatPayNotify, WeChatPayNotifyResult,
        WeChatQueryIn, WeChatQueryOut,
        WeChatCloseIn, WeChatCloseOut,
        WeChatCloseNotify, WeChatCloseNotifyResult,
        WeChatRefundIn, WeChatRefundOut,
        WeChatRefundNotify, WeChatRefundNotifyResult,
        WeChatRefundQueryIn, WeChatRefundQueryOut,
        WeChatPayByMchIn, WeChatPayByMchOut,
        WeChatPayByMchQueryIn, WeChatPayByMchQueryOut,
        WeChatAccountQueryIn, WeChatAccountQueryOut,
        WeChatPayByMchNotify, WeChatPayByMchNotifyResult,
        WeChatSignIn, WeChatSignOut,
        WeChatSignNotifyIn, WeChatSignNotifyResult> {

    private static final String PATH_UNIFIED_ORDER = "/pay/unifiedorder";
    private static final String PATH_MICRO_PAY = "/pay/micropay";
    private static final String PATH_ORDER_QUERY = "/pay/orderquery";
    private static final String PATH_CLOSE_ORDER = "/pay/closeorder";
    private static final String PATH_REFUND = "/secapi/pay/refund";
    private static final String PATH_REFUND_QUERY = "/pay/refundquery";
    private static final String PATH_TRANSFER = "/mmpaymkttransfers/promotion/transfers";
    private static final String PATH_TRANSFER_QUERY = "/mmpaymkttransfers/gettransferinfo";
    private static final String PATH_PRE_ENTRUST_WEB = "/papay/preentrustweb";
    private static final String ENTRUST_WEB_URL = "https://pay.weixin.qq.com/papay/entrustweb?id=";

    @Override
    public WeChatCrateOut create(WeChatCreateIn in) throws Exception {
        requireText(in.getOutTradeNo(), "outTradeNo");
        requireText(in.getBody(), "body");
        requireText(in.getTradeType(), "tradeType");
        requireText(in.getNotifyUrl(), "notifyUrl");
        requireText(in.getSpbillCreateIp(), "spbillCreateIp");
        if (in.getTotalFee() == null) {
            throw new IllegalArgumentException("totalFee 不能为空");
        }

        String tradeType = in.getTradeType().toUpperCase();
        if ("JSAPI".equals(tradeType)) {
            requireText(in.getOpenId(), "openId");
        } else if ("NATIVE".equals(tradeType)) {
            requireText(in.getProductId(), "productId");
        } else if ("MWEB".equals(tradeType)) {
            requireText(in.getSceneInfo(), "sceneInfo");
        }

        Map<String, String> params = WxPayUtils.commonParams(in);
        params.put("body", in.getBody());
        params.put("out_trade_no", in.getOutTradeNo());
        params.put("total_fee", String.valueOf(WxUtil.yuanToFen(in.getTotalFee())));
        params.put("trade_type", tradeType);
        WxPayUtils.putIfNotEmpty(params, "spbill_create_ip", in.getSpbillCreateIp());
        WxPayUtils.putIfNotEmpty(params, "notify_url", in.getNotifyUrl());
        WxPayUtils.putIfNotEmpty(params, "device_info", in.getDeviceInfo());
        WxPayUtils.putIfNotEmpty(params, "detail", in.getDetail());
        WxPayUtils.putIfNotEmpty(params, "attach", in.getAttach());
        WxPayUtils.putIfNotEmpty(params, "fee_type", in.getFeeType());
        WxPayUtils.putIfNotEmpty(params, "time_start", in.getTimeStart());
        WxPayUtils.putIfNotEmpty(params, "time_expire", in.getTimeExpire());
        WxPayUtils.putIfNotEmpty(params, "goods_tag", in.getGoodsTag());
        WxPayUtils.putIfNotEmpty(params, "product_id", in.getProductId());
        WxPayUtils.putIfNotEmpty(params, "limit_pay", in.getLimitPay());
        WxPayUtils.putIfNotEmpty(params, "openid", in.getOpenId());
        WxPayUtils.putIfNotEmpty(params, "scene_info", in.getSceneInfo());
        WxPayUtils.putIfNotEmpty(params, "receipt", in.getReceipt());
        WxPayUtils.putIfNotEmpty(params, "profit_sharing", in.getProfitSharing());

        String url = WxPayUtils.isBlank(in.getUnifiedOrderUrl())
                ? WxPayUtils.url(in, PATH_UNIFIED_ORDER)
                : in.getUnifiedOrderUrl();
        WxPayUtils.Response response = WxPayUtils.request(url, params, in, false);

        WeChatCrateOut out = new WeChatCrateOut();
        fillCommon(out, response);
        out.setPayType(toCreatePayType(tradeType));
        out.setOutTradeNo(in.getOutTradeNo());
        out.setTradeType(response.getData().get("trade_type"));
        out.setPrepayId(response.getData().get("prepay_id"));
        out.setCodeUrl(response.getData().get("code_url"));
        out.setMwebUrl(response.getData().get("mweb_url"));
        out.setDeviceInfo(response.getData().get("device_info"));

        if ("JSAPI".equals(tradeType) || "APP".equals(tradeType)) {
            out.setPayParams(buildPayParams(in, tradeType, out.getPrepayId()));
        }
        return out;
    }

    @Override
    public WeChatPayOut pay(WeChatPayIn in) throws Exception {
        requireText(in.getOutTradeNo(), "outTradeNo");
        requireText(in.getBody(), "body");
        requireText(in.getAuthCode(), "authCode");
        requireText(in.getSpbillCreateIp(), "spbillCreateIp");
        if (in.getTotalFee() == null) {
            throw new IllegalArgumentException("totalFee 不能为空");
        }

        Map<String, String> params = WxPayUtils.commonParams(in);
        params.put("body", in.getBody());
        params.put("out_trade_no", in.getOutTradeNo());
        params.put("total_fee", String.valueOf(WxUtil.yuanToFen(in.getTotalFee())));
        params.put("auth_code", in.getAuthCode());
        WxPayUtils.putIfNotEmpty(params, "spbill_create_ip", in.getSpbillCreateIp());
        WxPayUtils.putIfNotEmpty(params, "device_info", in.getDeviceInfo());
        WxPayUtils.putIfNotEmpty(params, "detail", in.getDetail());
        WxPayUtils.putIfNotEmpty(params, "attach", in.getAttach());
        WxPayUtils.putIfNotEmpty(params, "fee_type", in.getFeeType());
        WxPayUtils.putIfNotEmpty(params, "goods_tag", in.getGoodsTag());
        WxPayUtils.putIfNotEmpty(params, "product_id", in.getProductId());
        WxPayUtils.putIfNotEmpty(params, "openid", in.getOpenId());
        WxPayUtils.putIfNotEmpty(params, "scene_info", in.getSceneInfo());
        WxPayUtils.putIfNotEmpty(params, "profit_sharing", in.getProfitSharing());

        WxPayUtils.Response response = WxPayUtils.request(
                WxPayUtils.url(in, PATH_MICRO_PAY), params, in, false);

        WeChatPayOut out = new WeChatPayOut();
        fillCommon(out, response);
        fillPayOut(out, response.getData());
        out.setPayType(PayType.PAY);
        return out;
    }

    @Override
    public WeChatPayNotifyResult payNotify(WeChatPayNotify in) throws Exception {
        WxPayUtils.Response response = WxPayUtils.parseNotify(in.getXml(), in);
        Map<String, String> data = response.getData();

        WeChatPayNotifyResult out = new WeChatPayNotifyResult();
        fillCommon(out, response);
        out.setPayType(PayType.PAY);
        out.setTradeNo(data.get("transaction_id"));
        out.setOutTradeNo(data.get("out_trade_no"));
        out.setPayAmt(WxPayUtils.amount(data, "total_fee"));
        out.setPayer(data.get("openid"));
        out.setAttach(data.get("attach"));
        out.setBankType(data.get("bank_type"));
        out.setCashFee(WxPayUtils.amount(data, "cash_fee"));
        out.setFeeType(data.get("fee_type"));
        out.setOpenId(data.get("openid"));
        out.setTimeEnd(data.get("time_end"));
        out.setTradeType(data.get("trade_type"));
        out.setIsSubscribe(data.get("is_subscribe"));
        out.setTotalFee(WxPayUtils.amount(data, "total_fee"));
        return out;
    }

    @Override
    public WeChatQueryOut query(WeChatQueryIn in) throws Exception {
        if (WxPayUtils.isBlank(in.getOutTradeNo()) && WxPayUtils.isBlank(in.getTransactionId())) {
            throw new IllegalArgumentException("outTradeNo 与 transactionId 必须设置一个");
        }

        Map<String, String> params = WxPayUtils.commonParams(in);
        WxPayUtils.putIfNotEmpty(params, "out_trade_no", in.getOutTradeNo());
        WxPayUtils.putIfNotEmpty(params, "transaction_id", in.getTransactionId());

        WxPayUtils.Response response = WxPayUtils.request(
                WxPayUtils.url(in, PATH_ORDER_QUERY), params, in, false);
        Map<String, String> data = response.getData();

        WeChatQueryOut out = new WeChatQueryOut();
        fillCommon(out, response);
        out.setPayType(PayType.CREATE);
        out.setOutTradeNo(data.get("out_trade_no"));
        out.setTransactionId(data.get("transaction_id"));
        out.setTradeState(data.get("trade_state"));
        out.setTradeStateDesc(data.get("trade_state_desc"));
        out.setTradeType(data.get("trade_type"));
        out.setBankType(data.get("bank_type"));
        out.setOpenId(data.get("openid"));
        out.setTotalFee(WxPayUtils.amount(data, "total_fee"));
        out.setSettlementTotalFee(WxPayUtils.amount(data, "settlement_total_fee"));
        out.setCashFee(WxPayUtils.amount(data, "cash_fee"));
        out.setCouponFee(WxPayUtils.amount(data, "coupon_fee"));
        out.setFeeType(data.get("fee_type"));
        out.setTimeEnd(data.get("time_end"));
        out.setAttach(data.get("attach"));
        out.setDeviceInfo(data.get("device_info"));
        return out;
    }

    @Override
    public WeChatCloseOut close(WeChatCloseIn in) throws Exception {
        requireText(in.getOutTradeNo(), "outTradeNo");

        Map<String, String> params = WxPayUtils.commonParams(in);
        params.put("out_trade_no", in.getOutTradeNo());
        WxPayUtils.putIfNotEmpty(params, "transaction_id", in.getTransactionId());

        WxPayUtils.Response response = WxPayUtils.request(
                WxPayUtils.url(in, PATH_CLOSE_ORDER), params, in, false);

        WeChatCloseOut out = new WeChatCloseOut();
        fillCommon(out, response);
        out.setPayType(PayType.CREATE);
        return out;
    }

    @Override
    public WeChatCloseNotifyResult closeNotify(WeChatCloseNotify in) throws Exception {
        throw new UnsupportedOperationException("微信支付 v2 不提供关闭订单回调");
    }

    @Override
    public WeChatRefundOut refund(WeChatRefundIn in) throws Exception {
        if (WxPayUtils.isBlank(in.getOutTradeNo()) && WxPayUtils.isBlank(in.getTransactionId())) {
            throw new IllegalArgumentException("outTradeNo 与 transactionId 必须设置一个");
        }
        requireText(in.getOutRefundNo(), "outRefundNo");
        if (in.getTotalFee() == null || in.getRefundFee() == null) {
            throw new IllegalArgumentException("totalFee 与 refundFee 不能为空");
        }

        Map<String, String> params = WxPayUtils.commonParams(in);
        WxPayUtils.putIfNotEmpty(params, "out_trade_no", in.getOutTradeNo());
        WxPayUtils.putIfNotEmpty(params, "transaction_id", in.getTransactionId());
        params.put("out_refund_no", in.getOutRefundNo());
        params.put("total_fee", String.valueOf(WxUtil.yuanToFen(in.getTotalFee())));
        params.put("refund_fee", String.valueOf(WxUtil.yuanToFen(in.getRefundFee())));
        WxPayUtils.putIfNotEmpty(params, "refund_fee_type", in.getRefundFeeType());
        WxPayUtils.putIfNotEmpty(params, "refund_desc", in.getRefundDesc());
        WxPayUtils.putIfNotEmpty(params, "refund_account", in.getRefundAccount());
        WxPayUtils.putIfNotEmpty(params, "notify_url", in.getNotifyUrl());

        WxPayUtils.Response response = WxPayUtils.request(
                WxPayUtils.url(in, PATH_REFUND), params, in, true);
        Map<String, String> data = response.getData();

        WeChatRefundOut out = new WeChatRefundOut();
        fillCommon(out, response);
        out.setPayType(PayType.REFUND);
        out.setTransactionId(data.get("transaction_id"));
        out.setOutTradeNo(data.get("out_trade_no"));
        out.setOutRefundNo(data.get("out_refund_no"));
        out.setRefundId(data.get("refund_id"));
        out.setTotalFee(WxPayUtils.amount(data, "total_fee"));
        out.setRefundFee(WxPayUtils.amount(data, "refund_fee"));
        out.setCashFee(WxPayUtils.amount(data, "cash_fee"));
        out.setCashRefundFee(WxPayUtils.amount(data, "cash_refund_fee"));
        out.setSettlementRefundFee(WxPayUtils.amount(data, "settlement_refund_fee"));
        out.setSettlementTotalFee(WxPayUtils.amount(data, "settlement_total_fee"));
        out.setFeeType(data.get("fee_type"));
        return out;
    }

    @Override
    public WeChatRefundNotifyResult refundNotify(WeChatRefundNotify in) throws Exception {
        Map<String, String> outer = WxPayUtils.parseRefundNotify(in.getXml(), in);
        String reqInfo = outer.get("req_info");
        if (WxPayUtils.isBlank(reqInfo)) {
            throw new Exception("微信退款回调缺少 req_info");
        }
        String plainXml = WxUtil.decryptRefundReqInfo(reqInfo, in.getKey());
        Map<String, String> data = WxUtil.xmlToMap(plainXml);

        WeChatRefundNotifyResult out = new WeChatRefundNotifyResult();
        out.setPayType(PayType.REFUND);
        out.setReturnCode(outer.get("return_code"));
        out.setReturnMsg(outer.get("return_msg"));
        out.setAppId(outer.get("appid"));
        out.setMchId(outer.get("mch_id"));
        out.setSign(outer.get("sign"));
        out.setRawXml(in.getXml());
        out.setTransactionId(data.get("transaction_id"));
        out.setOutTradeNo(data.get("out_trade_no"));
        out.setOutRefundNo(data.get("out_refund_no"));
        out.setRefundId(data.get("refund_id"));
        out.setTotalFee(WxPayUtils.amount(data, "total_fee"));
        out.setRefundFee(WxPayUtils.amount(data, "refund_fee"));
        out.setSettlementRefundFee(WxPayUtils.amount(data, "settlement_refund_fee"));
        out.setRefundStatus(data.get("refund_status"));
        out.setSuccessTime(data.get("success_time"));
        out.setRefundRecvAccount(firstNonBlank(
                data.get("refund_recv_accout"), data.get("refund_recv_account")));
        out.setRefundAccount(data.get("refund_account"));
        out.setRefundRequestSource(data.get("refund_request_source"));
        return out;
    }

    @Override
    public WeChatRefundQueryOut refundQuery(WeChatRefundQueryIn in) throws Exception {
        if (WxPayUtils.isBlank(in.getOutTradeNo()) && WxPayUtils.isBlank(in.getTransactionId())
                && WxPayUtils.isBlank(in.getOutRefundNo()) && WxPayUtils.isBlank(in.getRefundId())) {
            throw new IllegalArgumentException("outTradeNo、transactionId、outRefundNo、refundId 必须设置一个");
        }

        Map<String, String> params = WxPayUtils.commonParams(in);
        WxPayUtils.putIfNotEmpty(params, "out_trade_no", in.getOutTradeNo());
        WxPayUtils.putIfNotEmpty(params, "transaction_id", in.getTransactionId());
        WxPayUtils.putIfNotEmpty(params, "out_refund_no", in.getOutRefundNo());
        WxPayUtils.putIfNotEmpty(params, "refund_id", in.getRefundId());
        if (in.getOffset() != null) {
            params.put("offset", String.valueOf(in.getOffset()));
        }

        WxPayUtils.Response response = WxPayUtils.request(
                WxPayUtils.url(in, PATH_REFUND_QUERY), params, in, false);
        Map<String, String> data = response.getData();

        WeChatRefundQueryOut out = new WeChatRefundQueryOut();
        fillCommon(out, response);
        out.setPayType(PayType.REFUND);
        out.setTransactionId(data.get("transaction_id"));
        out.setOutTradeNo(data.get("out_trade_no"));
        out.setTotalFee(WxPayUtils.amount(data, "total_fee"));

        int count = WxPayUtils.intValue(data.get("refund_count"), 0);
        out.setRefundCount(count);
        List<WeChatRefundDetail> refunds = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String suffix = "_" + i;
            WeChatRefundDetail detail = new WeChatRefundDetail();
            detail.setRefundId(data.get("refund_id" + suffix));
            detail.setOutRefundNo(data.get("out_refund_no" + suffix));
            detail.setRefundChannel(data.get("refund_channel" + suffix));
            detail.setRefundFee(WxPayUtils.amount(data, "refund_fee" + suffix));
            detail.setSettlementRefundFee(WxPayUtils.amount(data, "settlement_refund_fee" + suffix));
            detail.setCouponRefundFee(WxPayUtils.amount(data, "coupon_refund_fee" + suffix));
            detail.setRefundStatus(data.get("refund_status" + suffix));
            detail.setRefundAccount(data.get("refund_account" + suffix));
            detail.setRefundRecvAccount(firstNonBlank(
                    data.get("refund_recv_accout" + suffix), data.get("refund_recv_account" + suffix)));
            detail.setRefundSuccessTime(data.get("refund_success_time" + suffix));
            refunds.add(detail);
        }
        out.setRefunds(refunds);
        return out;
    }

    @Override
    public WeChatPayByMchOut payByMch(WeChatPayByMchIn in) throws Exception {
        requireText(in.getOutTradeNo(), "outTradeNo");
        requireText(in.getOpenId(), "openId");
        requireText(in.getDesc(), "desc");
        requireText(in.getSpbillCreateIp(), "spbillCreateIp");
        if (in.getAmount() == null) {
            throw new IllegalArgumentException("amount 不能为空");
        }

        Map<String, String> params = new TreeMap<>();
        params.put("mch_appid", in.getAppId());
        params.put("mchid", in.getMchId());
        params.put("nonce_str", WxUtil.nonceStr());
        if (in.getSignTypeEnum() == SignType.HMACSHA256) {
            params.put("sign_type", "HMAC-SHA256");
        }
        params.put("partner_trade_no", in.getOutTradeNo());
        params.put("openid", in.getOpenId());
        params.put("check_name", WxPayUtils.isBlank(in.getCheckName()) ? "NO_CHECK" : in.getCheckName());
        WxPayUtils.putIfNotEmpty(params, "re_user_name", in.getReUserName());
        params.put("amount", String.valueOf(WxUtil.yuanToFen(in.getAmount())));
        params.put("desc", in.getDesc());
        WxPayUtils.putIfNotEmpty(params, "spbill_create_ip", in.getSpbillCreateIp());
        WxPayUtils.putIfNotEmpty(params, "device_info", in.getDeviceInfo());

        WxPayUtils.Response response = WxPayUtils.request(
                WxPayUtils.url(in, PATH_TRANSFER), params, in, true);
        Map<String, String> data = response.getData();

        WeChatPayByMchOut out = new WeChatPayByMchOut();
        fillCommon(out, response);
        out.setPayType(PayType.PAY);
        out.setPartnerTradeNo(data.get("partner_trade_no"));
        out.setPaymentNo(data.get("payment_no"));
        out.setPaymentTime(data.get("payment_time"));
        return out;
    }

    @Override
    public WeChatPayByMchQueryOut payByMchQuery(WeChatPayByMchQueryIn in) throws Exception {
        requireText(in.getOutTradeNo(), "outTradeNo");

        Map<String, String> params = new TreeMap<>();
        params.put("appid", in.getAppId());
        params.put("mch_id", in.getMchId());
        params.put("nonce_str", WxUtil.nonceStr());
        if (in.getSignTypeEnum() == SignType.HMACSHA256) {
            params.put("sign_type", "HMAC-SHA256");
        }
        params.put("partner_trade_no", in.getOutTradeNo());

        WxPayUtils.Response response = WxPayUtils.request(
                WxPayUtils.url(in, PATH_TRANSFER_QUERY), params, in, true);
        Map<String, String> data = response.getData();

        WeChatPayByMchQueryOut out = new WeChatPayByMchQueryOut();
        fillCommon(out, response);
        out.setPayType(PayType.PAY);
        out.setPartnerTradeNo(data.get("partner_trade_no"));
        out.setDetailId(data.get("detail_id"));
        out.setStatus(data.get("status"));
        out.setReason(data.get("reason"));
        out.setOpenId(data.get("openid"));
        out.setTransferName(data.get("transfer_name"));
        out.setPaymentAmount(WxPayUtils.amount(data, "payment_amount"));
        out.setTransferTime(data.get("transfer_time"));
        out.setDesc(data.get("desc"));
        return out;
    }

    @Override
    public WeChatAccountQueryOut accountQuery(WeChatAccountQueryIn in) throws Exception {
        throw new UnsupportedOperationException("微信支付 v2 未提供商户账户余额查询接口");
    }

    @Override
    public WeChatPayByMchNotifyResult payByMchNotify(WeChatPayByMchNotify in) throws Exception {
        throw new UnsupportedOperationException("微信企业付款为同步接口，没有异步回调");
    }

    @Override
    public WeChatSignOut sign(WeChatSignIn in) throws Exception {
        requireText(in.getContractCode(), "contractCode");
        requireText(in.getPlanId(), "planId");
        requireText(in.getContractDisplayAccount(), "contractDisplayAccount");

        Map<String, String> params = WxPayUtils.commonParams(in);
        params.put("contract_code", in.getContractCode());
        params.put("plan_id", in.getPlanId());
        params.put("request_serial", WxPayUtils.isBlank(in.getRequestSerial())
                ? WxUtil.nonceStr() : in.getRequestSerial());
        params.put("contract_display_account", in.getContractDisplayAccount());
        WxPayUtils.putIfNotEmpty(params, "notify_url", in.getNotifyUrl());
        params.put("version", WxPayUtils.isBlank(in.getVersion()) ? "1.0" : in.getVersion());
        params.put("timestamp", WxPayUtils.isBlank(in.getTimestamp())
                ? String.valueOf(System.currentTimeMillis() / 1000) : in.getTimestamp());
        WxPayUtils.putIfNotEmpty(params, "clientip", in.getClientIp());
        WxPayUtils.putIfNotEmpty(params, "return_url", in.getReturnUrl());
        WxPayUtils.putIfNotEmpty(params, "contract_ext", in.getContractExt());

        WxPayUtils.Response response = WxPayUtils.request(
                WxPayUtils.url(in, PATH_PRE_ENTRUST_WEB), params, in, false);
        String preEntrustWebId = response.getData().get("pre_entrustweb_id");

        WeChatSignOut out = new WeChatSignOut();
        fillCommon(out, response);
        out.setPayType(PayType.SIGN);
        out.setContractCode(in.getContractCode());
        out.setPreEntrustWebId(preEntrustWebId);
        if (!WxPayUtils.isBlank(preEntrustWebId)) {
            out.setEntrustUrl(ENTRUST_WEB_URL + preEntrustWebId);
        }
        return out;
    }

    @Override
    public WeChatSignNotifyResult signNotify(WeChatSignNotifyIn in) throws Exception {
        WxPayUtils.Response response = WxPayUtils.parseNotify(in.getXml(), in);
        Map<String, String> data = response.getData();

        WeChatSignNotifyResult out = new WeChatSignNotifyResult();
        fillCommon(out, response);
        out.setPayType(PayType.SIGN);
        out.setContractId(data.get("contract_id"));
        out.setPlanId(data.get("plan_id"));
        out.setContractCode(data.get("contract_code"));
        out.setRequestSerial(data.get("request_serial"));
        out.setContractDisplayAccount(data.get("contract_display_account"));
        out.setContractState(data.get("contract_state"));
        out.setContractSignedTime(data.get("contract_signed_time"));
        out.setContractExpiredTime(data.get("contract_expired_time"));
        out.setContractTerminatedTime(data.get("contract_terminated_time"));
        out.setContractModification(data.get("contract_modification"));
        out.setContractTerminationMode(data.get("contract_termination_mode"));
        out.setContractTerminationRemark(data.get("contract_termination_remark"));
        out.setOpenId(data.get("openid"));
        return out;
    }

    /**
     * 生成 JSAPI / APP 调起支付所需参数
     */
    private static Map<String, String> buildPayParams(WeChatCreateIn in, String tradeType, String prepayId)
            throws Exception {
        if (WxPayUtils.isBlank(prepayId)) {
            throw new Exception("微信统一下单未返回 prepay_id");
        }
        String timestamp = String.valueOf(System.currentTimeMillis() / 1000);
        String nonce = WxUtil.nonceStr();
        String signType = in.getSignTypeEnum() == SignType.HMACSHA256 ? "HMAC-SHA256" : "MD5";

        Map<String, String> params = new TreeMap<>();
        if ("JSAPI".equals(tradeType)) {
            params.put("appId", in.getAppId());
            params.put("timeStamp", timestamp);
            params.put("nonceStr", nonce);
            params.put("package", "prepay_id=" + prepayId);
            params.put("signType", signType);
            params.put("paySign", WxUtil.generateSignature(params, in.getKey(), in.getSignTypeEnum()));
        } else {
            params.put("appid", in.getAppId());
            params.put("partnerid", in.getMchId());
            params.put("prepayid", prepayId);
            params.put("package", "Sign=WXPay");
            params.put("noncestr", nonce);
            params.put("timestamp", timestamp);
            params.put("sign", WxUtil.generateSignature(params, in.getKey(), in.getSignTypeEnum()));
        }
        return params;
    }

    private static void fillCommon(WeChatOut out, WxPayUtils.Response response) {
        Map<String, String> data = response.getData();
        out.setReturnCode(data.get("return_code"));
        out.setReturnMsg(data.get("return_msg"));
        out.setResultCode(data.get("result_code"));
        out.setErrCode(data.get("err_code"));
        out.setErrCodeDes(data.get("err_code_des"));
        out.setSign(data.get("sign"));
        out.setAppId(firstNonBlank(data.get("appid"), data.get("mch_appid")));
        out.setMchId(firstNonBlank(data.get("mch_id"), data.get("mchid")));
        out.setRawXml(response.getRawXml());
    }

    private static void fillPayOut(WeChatPayOut out, Map<String, String> data) {
        out.setOutTradeNo(data.get("out_trade_no"));
        out.setTransactionId(data.get("transaction_id"));
        out.setTotalFee(WxPayUtils.amount(data, "total_fee"));
        out.setCashFee(WxPayUtils.amount(data, "cash_fee"));
        out.setCouponFee(WxPayUtils.amount(data, "coupon_fee"));
        out.setFeeType(data.get("fee_type"));
        out.setOpenId(data.get("openid"));
        out.setTradeType(data.get("trade_type"));
        out.setBankType(data.get("bank_type"));
        out.setTimeEnd(data.get("time_end"));
        out.setIsSubscribe(data.get("is_subscribe"));
    }

    private static PayType toCreatePayType(String tradeType) {
        if ("NATIVE".equals(tradeType)) {
            return PayType.PRE;
        }
        if ("APP".equals(tradeType)) {
            return PayType.APP;
        }
        if ("MWEB".equals(tradeType)) {
            return PayType.WAP;
        }
        return PayType.CREATE;
    }

    private static String firstNonBlank(String first, String second) {
        return WxPayUtils.isBlank(first) ? second : first;
    }

    private static void requireText(String value, String name) {
        if (WxPayUtils.isBlank(value)) {
            throw new IllegalArgumentException(name + " 不能为空");
        }
    }
}
