package cn.whl.payutils.alipay.accountQuery;

import cn.whl.payutils.alipay.accountQuery.vo.AliPayAccountQueryIn;
import cn.whl.payutils.alipay.accountQuery.vo.AliPayAccountQueryOut;
import cn.whl.payutils.alipay.utils.AliPayUtils;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.domain.AlipayFundAccountQueryModel;
import com.alipay.api.request.AlipayFundAccountQueryRequest;
import com.alipay.api.response.AlipayFundAccountQueryResponse;

/**
 * 阿里支付商家转账与账户查询方法
 *
 * @author wuhailong
 */
public class AliPayAccountQueryUtils {

    public static AliPayAccountQueryOut accountQuery(AliPayAccountQueryIn in) throws AlipayApiException, Exception {
        if (AliPayUtils.isBlank(in.getAlipayUserId()) && AliPayUtils.isBlank(in.getMerchantUserId())) {
            throw new IllegalArgumentException("支付宝账户查询参数 alipayUserId 与 merchantUserId 必须至少填写一个");
        }
        AlipayClient alipayClient = AliPayUtils.client(in);

        AlipayFundAccountQueryRequest request = new AlipayFundAccountQueryRequest();

        AlipayFundAccountQueryModel model = new AlipayFundAccountQueryModel();
        if (!AliPayUtils.isBlank(in.getAlipayUserId())) {
            model.setAlipayUserId(in.getAlipayUserId());
        }
        if (!AliPayUtils.isBlank(in.getMerchantUserId())) {
            model.setMerchantUserId(in.getMerchantUserId());
        }
        if (!AliPayUtils.isBlank(in.getAccountType())) {
            model.setAccountType(in.getAccountType());
        }
        if (!AliPayUtils.isBlank(in.getAccountProductCode())) {
            model.setAccountProductCode(in.getAccountProductCode());
        }
        if (!AliPayUtils.isBlank(in.getAccountSceneCode())) {
            model.setAccountSceneCode(in.getAccountSceneCode());
        }
        request.setBizModel(model);

        AlipayFundAccountQueryResponse response = alipayClient.execute(request);
        AliPayUtils.checkResponse(response);

        AliPayAccountQueryOut out = new AliPayAccountQueryOut();
        AliPayUtils.fillOut(out, response);
        out.setAvailableAmount(AliPayUtils.decimal(response.getAvailableAmount()));
        out.setExtCardInfo(response.getExtCardInfo());
        out.setResultJson(response.getBody());
        return out;
    }
}
