package cn.whl.payutils.alipay.accountQuery.vo;

import cn.whl.payutils.alipay.vo.AliPayOut;
import cn.whl.payutils.common.accountQuery.AccountQueryOut;
import com.alipay.api.domain.ExtCardInfo;
import java.math.BigDecimal;

/**
 * 支付宝账户余额查询返回参数封装
 *
 * @author wuhailong
 */
public class AliPayAccountQueryOut extends AliPayOut implements AccountQueryOut {

    private BigDecimal availableAmount;     //可用余额

    private ExtCardInfo extCardInfo;        //银行卡信息

    private String resultJson;              //response.body的Json串

    public BigDecimal getAvailableAmount() {
        return availableAmount;
    }

    public void setAvailableAmount(BigDecimal availableAmount) {
        this.availableAmount = availableAmount;
    }

    public ExtCardInfo getExtCardInfo() {
        return extCardInfo;
    }

    public void setExtCardInfo(ExtCardInfo extCardInfo) {
        this.extCardInfo = extCardInfo;
    }

    public String getResultJson() {
        return resultJson;
    }

    public void setResultJson(String resultJson) {
        this.resultJson = resultJson;
    }
}
