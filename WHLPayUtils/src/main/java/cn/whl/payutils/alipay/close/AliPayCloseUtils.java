package cn.whl.payutils.alipay.close;

import cn.whl.payutils.alipay.utils.AliPayUtils;
import cn.whl.payutils.alipay.close.vo.AliPayCloseIn;
import cn.whl.payutils.alipay.close.vo.AliPayCloseOut;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayTradeCloseModel;
import com.alipay.api.request.AlipayTradeCloseRequest;
import com.alipay.api.response.AlipayTradeCloseResponse;

/**
 * 阿里支付订单关闭方法
 *
 * @author wuhailong
 */
public class AliPayCloseUtils {

    public static AliPayCloseOut close(AliPayCloseIn in) throws AlipayApiException, Exception {
        if (AliPayUtils.isBlank(in.getTradeNo()) && AliPayUtils.isBlank(in.getOutTradeNo())) {
            throw new IllegalArgumentException("支付宝关闭参数 tradeNo 与 outTradeNo 必须至少填写一个");
        }
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayTradeCloseRequest request = new AlipayTradeCloseRequest();

        AlipayTradeCloseModel model = new AlipayTradeCloseModel();
        if (!AliPayUtils.isBlank(in.getTradeNo())) {
            model.setTradeNo(in.getTradeNo());
        }
        if (!AliPayUtils.isBlank(in.getOutTradeNo())) {
            model.setOutTradeNo(in.getOutTradeNo());
        }
        if (!AliPayUtils.isBlank(in.getOperatorId())) {
            model.setOperatorId(in.getOperatorId());
        }
        request.setBizModel(model);

        AlipayTradeCloseResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayCloseOut out = new AliPayCloseOut();
        AliPayUtils.fillOut(out, response);
        out.setOutTradeNo(response.getOutTradeNo());
        out.setTradeNo(response.getTradeNo());
        return out;
    }
}
