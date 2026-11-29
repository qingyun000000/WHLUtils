package cn.whl.payutils.alipay.refund;

import cn.whl.payutils.alipay.utils.AliPayUtils;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundIn;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundOut;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundQueryIn;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundQueryOut;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayTradeFastpayRefundQueryModel;
import com.alipay.api.domain.AlipayTradeRefundModel;
import com.alipay.api.request.AlipayTradeFastpayRefundQueryRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.response.AlipayTradeFastpayRefundQueryResponse;
import com.alipay.api.response.AlipayTradeRefundResponse;

/**
 * 阿里支付订单退款方法
 *
 * @author wuhailong
 */
public class AliPayRefundUtils {

    public static AliPayRefundOut refund(AliPayRefundIn in) throws AlipayApiException, Exception {
        if (AliPayUtils.isBlank(in.getTradeNo()) && AliPayUtils.isBlank(in.getOutTradeNo())) {
            throw new IllegalArgumentException("支付宝退款参数 tradeNo 与 outTradeNo 必须至少填写一个");
        }
        AliPayUtils.requireAmount(in.getRefundAmount(), "refundAmount");
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();

        AlipayTradeRefundModel model = new AlipayTradeRefundModel();
        if (!AliPayUtils.isBlank(in.getTradeNo())) {
            model.setTradeNo(in.getTradeNo());
        }
        if (!AliPayUtils.isBlank(in.getOutTradeNo())) {
            model.setOutTradeNo(in.getOutTradeNo());
        }
        model.setRefundAmount(in.getRefundAmount().toPlainString());
        if (!AliPayUtils.isBlank(in.getRefundCurrency())) {
            model.setRefundCurrency(in.getRefundCurrency());
        }
        if (!AliPayUtils.isBlank(in.getRefundReason())) {
            model.setRefundReason(in.getRefundReason());
        }
        if (!AliPayUtils.isBlank(in.getOutRequestNo())) {
            model.setOutRequestNo(in.getOutRequestNo());
        }
        if (!AliPayUtils.isBlank(in.getOperatorId())) {
            model.setOperatorId(in.getOperatorId());
        }
        if (!AliPayUtils.isBlank(in.getStoreId())) {
            model.setStoreId(in.getStoreId());
        }
        if (!AliPayUtils.isBlank(in.getTerminalId())) {
            model.setTerminalId(in.getTerminalId());
        }
        if (!AliPayUtils.isBlank(in.getOrgPid())) {
            model.setOrgPid(in.getOrgPid());
        }
        if (in.getGoodsDetail() != null && !in.getGoodsDetail().isEmpty()) {
            model.setGoodsDetail(in.getGoodsDetail());
        }
        if (in.getRefundRoyaltyParameters() != null && !in.getRefundRoyaltyParameters().isEmpty()) {
            model.setRefundRoyaltyParameters(in.getRefundRoyaltyParameters());
        }
        request.setBizModel(model);

        AlipayTradeRefundResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayRefundOut out = new AliPayRefundOut();
        AliPayUtils.fillOut(out, response);
        out.setOutTradeNo(response.getOutTradeNo());
        out.setTradeNo(response.getTradeNo());
        out.setBuyerLogonId(response.getBuyerLogonId());
        out.setFundChange(response.getFundChange());
        out.setRefundFee(AliPayUtils.decimal(response.getRefundFee()));
        out.setRefundCurrency(response.getRefundCurrency());
        out.setGmtRefundPay(response.getGmtRefundPay());
        out.setRefundDetailItemList(response.getRefundDetailItemList());
        out.setStoreName(response.getStoreName());
        out.setBuyerUserId(response.getBuyerUserId());
        out.setRefundPresetPayToolList(response.getRefundPresetPaytoolList());
        out.setRefundSettlementId(response.getRefundSettlementId());
        out.setPresentRefundBuyerAmount(AliPayUtils.decimal(response.getPresentRefundBuyerAmount()));
        out.setPresentRefundDiscountAmount(AliPayUtils.decimal(response.getPresentRefundDiscountAmount()));
        out.setPresentRefundMdiscountAmount(AliPayUtils.decimal(response.getPresentRefundMdiscountAmount()));
        return out;
    }

    public static AliPayRefundQueryOut query(AliPayRefundQueryIn in) throws AlipayApiException, Exception {
        if (AliPayUtils.isBlank(in.getTradeNo()) && AliPayUtils.isBlank(in.getOutTradeNo())) {
            throw new IllegalArgumentException("支付宝退款查询参数 tradeNo 与 outTradeNo 必须至少填写一个");
        }
        AliPayUtils.requireText(in.getOutRequestNo(), "outRequestNo");
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradeFastpayRefundQueryRequest request = new AlipayTradeFastpayRefundQueryRequest();

        AlipayTradeFastpayRefundQueryModel model = new AlipayTradeFastpayRefundQueryModel();
        if (!AliPayUtils.isBlank(in.getTradeNo())) {
            model.setTradeNo(in.getTradeNo());
        }
        if (!AliPayUtils.isBlank(in.getOutTradeNo())) {
            model.setOutTradeNo(in.getOutTradeNo());
        }
        model.setOutRequestNo(in.getOutRequestNo());
        if (!AliPayUtils.isBlank(in.getOrgPid())) {
            model.setOrgPid(in.getOrgPid());
        }
        request.setBizModel(model);

        AlipayTradeFastpayRefundQueryResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayRefundQueryOut out = new AliPayRefundQueryOut();
        AliPayUtils.fillOut(out, response);
        out.setOutTradeNo(response.getOutTradeNo());
        out.setTradeNo(response.getTradeNo());
        out.setOutRequestNo(response.getOutRequestNo());
        out.setRefundReason(response.getRefundReason());
        out.setTotalAmount(AliPayUtils.decimal(response.getTotalAmount()));
        out.setRefundAmount(AliPayUtils.decimal(response.getRefundAmount()));
        out.setRefundRoyaltys(response.getRefundRoyaltys());
        out.setGmtRefundPay(response.getGmtRefundPay());
        out.setRefundDetailItemList(response.getRefundDetailItemList());
        out.setSendBackFee(AliPayUtils.decimal(response.getSendBackFee()));
        out.setRefundSettlementId(response.getRefundSettlementId());
        out.setPresentRefundBuyerAmount(AliPayUtils.decimal(response.getPresentRefundBuyerAmount()));
        out.setPresentRefundDiscountAmount(AliPayUtils.decimal(response.getPresentRefundDiscountAmount()));
        out.setPresentRefundMdiscountAmount(AliPayUtils.decimal(response.getPresentRefundMdiscountAmount()));
        return out;
    }
}
