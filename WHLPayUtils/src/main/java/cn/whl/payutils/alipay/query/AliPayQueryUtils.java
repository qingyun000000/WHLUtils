package cn.whl.payutils.alipay.query;

import cn.whl.payutils.alipay.utils.AliPayUtils;
import cn.whl.payutils.alipay.query.vo.AliPayQueryIn;
import cn.whl.payutils.alipay.query.vo.AliPayQueryOut;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayTradeQueryModel;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeQueryResponse;

/**
 * 阿里支付订单查询方法
 *
 * @author wuhailong
 */
public class AliPayQueryUtils {

    public static AliPayQueryOut query(AliPayQueryIn in) throws AlipayApiException, Exception {
        if (AliPayUtils.isBlank(in.getTradeNo()) && AliPayUtils.isBlank(in.getOutTradeNo())) {
            throw new IllegalArgumentException("支付宝查询参数 tradeNo 与 outTradeNo 必须至少填写一个");
        }
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();

        AlipayTradeQueryModel model = new AlipayTradeQueryModel();
        if (!AliPayUtils.isBlank(in.getTradeNo())) {
            model.setTradeNo(in.getTradeNo());
        }
        if (!AliPayUtils.isBlank(in.getOutTradeNo())) {
            model.setOutTradeNo(in.getOutTradeNo());
        }
        if (!AliPayUtils.isBlank(in.getOrgPid())) {
            model.setOrgPid(in.getOrgPid());
        }
        if (in.getQueryOptions() != null && !in.getQueryOptions().isEmpty()) {
            model.setQueryOptions(in.getQueryOptions());
        }
        request.setBizModel(model);

        AlipayTradeQueryResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayQueryOut out = new AliPayQueryOut();
        AliPayUtils.fillOut(out, response);
        out.setOutTradeNo(response.getOutTradeNo());
        out.setTradeNo(response.getTradeNo());
        out.setSubject(response.getSubject());
        out.setBuyerLogonId(response.getBuyerLogonId());
        out.setBuyerUserType(response.getBuyerUserType());
        out.setBuyerUserId(response.getBuyerUserId());
        out.setBuyerUserName(response.getBuyerUserName());
        out.setTradeStatus(response.getTradeStatus());
        out.setTotalAmount(AliPayUtils.decimal(response.getTotalAmount()));
        out.setTransCurrency(response.getTransCurrency());
        out.setSettleCurrency(response.getSettleCurrency());
        out.setSettleAmount(AliPayUtils.decimal(response.getSettleAmount()));
        out.setPayCurrency(response.getPayCurrency());
        out.setPayAmount(AliPayUtils.decimal(response.getPayAmount()));
        out.setSettleTransRate(AliPayUtils.toDouble(response.getSettleTransRate()));
        out.setTransPayRate(AliPayUtils.toDouble(response.getTransPayRate()));
        out.setBuyerPayAmount(AliPayUtils.decimal(response.getBuyerPayAmount()));
        out.setReceiptAmount(AliPayUtils.decimal(response.getReceiptAmount()));
        out.setMdiscountAmount(AliPayUtils.decimal(response.getMdiscountAmount()));
        out.setDiscountAmount(AliPayUtils.decimal(response.getDiscountAmount()));
        out.setPointAmount(AliPayUtils.decimal(response.getPointAmount()));
        out.setInvoiceAmount(AliPayUtils.decimal(response.getInvoiceAmount()));
        out.setSendPayDate(response.getSendPayDate());
        out.setStoreId(response.getStoreId());
        out.setStoreName(response.getStoreName());
        out.setTerminalId(response.getTerminalId());
        out.setFundBillList(response.getFundBillList());
        out.setChargeFlags(response.getChargeFlags());
        out.setSettlementId(response.getSettlementId());
        out.setTradeSettleInfo(response.getTradeSettleInfo());
        out.setAuthTradePayMode(response.getAuthTradePayMode());
        out.setAlipaySubMerchantId(response.getAlipaySubMerchantId());
        out.setExtInfos(response.getExtInfos());
        return out;
    }
}
