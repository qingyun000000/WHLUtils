package cn.whl.payutils.alipay.payByMch;

import cn.whl.payutils.alipay.utils.AliPayUtils;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchIn;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchOut;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchQueryIn;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchQueryOut;
import cn.whl.payutils.enums.PayType;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayFundTransCommonQueryModel;
import com.alipay.api.domain.AlipayFundTransUniTransferModel;
import com.alipay.api.request.AlipayFundTransCommonQueryRequest;
import com.alipay.api.request.AlipayFundTransUniTransferRequest;
import com.alipay.api.response.AlipayFundTransCommonQueryResponse;
import com.alipay.api.response.AlipayFundTransUniTransferResponse;

/**
 * 阿里支付商家转账与账户查询方法
 *
 * @author wuhailong
 */
public class AliPayPayByMchUtils {

    public static AliPayPayByMchOut payByMch(AliPayPayByMchIn in) throws AlipayApiException, Exception {
        AliPayUtils.requireText(in.getOutTradeNo(), "outBizNo");
        AliPayUtils.requireText(in.getProductCode(), "productCode");
        AliPayUtils.requireAmount(in.getAmt(), "transAmount");
        if (in.getPayeeInfo() == null) {
            throw new IllegalArgumentException("支付宝参数 payeeInfo 不能为空");
        }
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayFundTransUniTransferRequest request = new AlipayFundTransUniTransferRequest();

        AlipayFundTransUniTransferModel model = new AlipayFundTransUniTransferModel();
        model.setOutBizNo(in.getOutTradeNo());
        model.setTransAmount(in.getAmt().toPlainString());
        model.setProductCode(in.getProductCode());
        model.setPayeeInfo(in.getPayeeInfo());
        if (!AliPayUtils.isBlank(in.getBizScene())) {
            model.setBizScene(in.getBizScene());
        }
        if (!AliPayUtils.isBlank(in.getOrderTitle())) {
            model.setOrderTitle(in.getOrderTitle());
        }
        if (!AliPayUtils.isBlank(in.getOriginalOrderId())) {
            model.setOriginalOrderId(in.getOriginalOrderId());
        }
        if (!AliPayUtils.isBlank(in.getRemark())) {
            model.setRemark(in.getRemark());
        }
        if (!AliPayUtils.isBlank(in.getBusinessParams())) {
            model.setBusinessParams(in.getBusinessParams());
        }
        request.setBizModel(model);

        AlipayFundTransUniTransferResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayPayByMchOut out = new AliPayPayByMchOut();
        out.setPayType(PayType.PAY);
        AliPayUtils.fillOut(out, response);
        out.setOutBizNo(response.getOutBizNo());
        out.setOrderId(response.getOrderId());
        out.setPayFundOrderId(response.getPayFundOrderId());
        out.setStatus(response.getStatus());
        out.setTransDate(response.getTransDate());
        out.setResultJson(response.getBody());
        return out;
    }

    public static AliPayPayByMchQueryOut query(AliPayPayByMchQueryIn in) throws AlipayApiException, Exception {
        if (AliPayUtils.isBlank(in.getOutBizNo()) && AliPayUtils.isBlank(in.getOrderId())
                && AliPayUtils.isBlank(in.getPayFundOrderId())) {
            throw new IllegalArgumentException("支付宝转账查询参数 outBizNo、orderId、payFundOrderId 必须至少填写一个");
        }
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayFundTransCommonQueryRequest request = new AlipayFundTransCommonQueryRequest();

        AlipayFundTransCommonQueryModel model = new AlipayFundTransCommonQueryModel();
        if (!AliPayUtils.isBlank(in.getProductCode())) {
            model.setProductCode(in.getProductCode());
        }
        if (!AliPayUtils.isBlank(in.getBizScene())) {
            model.setBizScene(in.getBizScene());
        }
        if (!AliPayUtils.isBlank(in.getOutBizNo())) {
            model.setOutBizNo(in.getOutBizNo());
        }
        if (!AliPayUtils.isBlank(in.getOrderId())) {
            model.setOrderId(in.getOrderId());
        }
        if (!AliPayUtils.isBlank(in.getPayFundOrderId())) {
            model.setPayFundOrderId(in.getPayFundOrderId());
        }
        request.setBizModel(model);

        AlipayFundTransCommonQueryResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayPayByMchQueryOut out = new AliPayPayByMchQueryOut();
        AliPayUtils.fillOut(out, response);
        out.setOutBizNo(response.getOutBizNo());
        out.setOrderId(response.getOrderId());
        out.setPayFundOrderId(response.getPayFundOrderId());
        out.setStatus(response.getStatus());
        out.setTransAmount(AliPayUtils.decimal(response.getTransAmount()));
        out.setOrderFee(AliPayUtils.decimal(response.getOrderFee()));
        out.setFailReason(response.getFailReason());
        out.setErrorCode(response.getErrorCode());
        out.setPayDate(response.getPayDate());
        out.setArrivalTimeEnd(response.getArrivalTimeEnd());
        out.setResultJson(response.getBody());
        return out;
    }
}
