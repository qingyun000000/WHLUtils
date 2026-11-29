package cn.whl.payutils.alipay;

import cn.whl.payutils.alipay.sign.AliPaySignUtils;
import cn.whl.payutils.alipay.refund.AliPayRefundUtils;
import cn.whl.payutils.alipay.query.AliPayQueryUtils;
import cn.whl.payutils.alipay.payByMch.AliPayPayByMchUtils;
import cn.whl.payutils.alipay.accountQuery.AliPayAccountQueryUtils;
import cn.whl.payutils.alipay.pay.AliPayPayUtils;
import cn.whl.payutils.alipay.create.AliPayCreateUtils;
import cn.whl.payutils.alipay.close.AliPayCloseUtils;
import cn.whl.payutils.alipay.utils.AliPayUtils;
import cn.whl.payutils.common.Pay;
import cn.whl.payutils.alipay.accountQuery.vo.AliPayAccountQueryIn;
import cn.whl.payutils.alipay.accountQuery.vo.AliPayAccountQueryOut;
import cn.whl.payutils.alipay.sign.vo.AliPaySignOut;
import cn.whl.payutils.alipay.sign.vo.AliPaySignIn;
import cn.whl.payutils.alipay.sign.vo.AliPaySignNotifyIn;
import cn.whl.payutils.alipay.sign.vo.AliPaySignNotifyResult;
import cn.whl.payutils.alipay.close.vo.AliPayCloseIn;
import cn.whl.payutils.alipay.close.vo.AliPayCloseNotifyIn;
import cn.whl.payutils.alipay.close.vo.AliPayCloseNotifyResult;
import cn.whl.payutils.alipay.close.vo.AliPayCloseOut;
import cn.whl.payutils.alipay.query.vo.AliPayQueryIn;
import cn.whl.payutils.alipay.query.vo.AliPayQueryOut;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchIn;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchNotifyIn;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchNotifyResult;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchOut;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchQueryIn;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchQueryOut;
import cn.whl.payutils.enums.PayType;
import cn.whl.payutils.alipay.create.vo.AliPayCreateIn;
import cn.whl.payutils.alipay.pay.vo.AliPayPayNotifyIn;
import cn.whl.payutils.alipay.pay.vo.AliPayPayNotifyResult;
import cn.whl.payutils.alipay.create.vo.AliPayCreateOut;
import cn.whl.payutils.alipay.pay.vo.AliPayPayIn;
import cn.whl.payutils.alipay.pay.vo.AliPayPayOut;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundIn;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundNotifyIn;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundNotifyResult;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundOut;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundQueryIn;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundQueryOut;

/**
 * 阿里支付
 * @author wuhailong
 */
public class AliPay implements Pay<
        AliPayCreateIn, AliPayCreateOut,
        AliPayPayIn, AliPayPayOut,
        AliPayPayNotifyIn, AliPayPayNotifyResult,
        AliPayQueryIn, AliPayQueryOut,
        AliPayCloseIn, AliPayCloseOut,
        AliPayCloseNotifyIn, AliPayCloseNotifyResult,
        AliPayRefundIn, AliPayRefundOut,
        AliPayRefundNotifyIn, AliPayRefundNotifyResult,
        AliPayRefundQueryIn, AliPayRefundQueryOut,
        AliPayPayByMchIn, AliPayPayByMchOut,
        AliPayPayByMchQueryIn, AliPayPayByMchQueryOut,
        AliPayAccountQueryIn, AliPayAccountQueryOut,
        AliPayPayByMchNotifyIn, AliPayPayByMchNotifyResult,
        AliPaySignIn, AliPaySignOut,
        AliPaySignNotifyIn, AliPaySignNotifyResult>{

    @Override
    public AliPayCreateOut create(AliPayCreateIn createIn) throws Exception{
        AliPayCreateOut out = null;
        
        if(createIn.getPayType() == PayType.CREATE){
            out = AliPayCreateUtils.create(createIn);
        }else if(createIn.getPayType() == PayType.PRE){
            out = AliPayCreateUtils.preCreate(createIn);
        }else if(createIn.getPayType() == PayType.WAP){
            out = AliPayCreateUtils.wapPay(createIn);
        }else if(createIn.getPayType() == PayType.APP){
            out = AliPayCreateUtils.appPay(createIn);
        }else if(createIn.getPayType() == PayType.PAGE){
            out = AliPayCreateUtils.pagePay(createIn);
        }else{
            throw new UnsupportedOperationException("支付宝不支持的支付类型：" + createIn.getPayType());
        }
        
        return out;
    }
    
    @Override
    public AliPayPayOut pay(AliPayPayIn payIn) throws Exception{
        AliPayPayOut out = AliPayPayUtils.pay(payIn);
        
        return out;
    }

    @Override
    public AliPayPayNotifyResult payNotify(AliPayPayNotifyIn aliPayPayNotifyIn) throws Exception {
        AliPayUtils.verifyNotify(aliPayPayNotifyIn);

        AliPayPayNotifyResult result = new AliPayPayNotifyResult();
        result.setTradeNo(aliPayPayNotifyIn.getTrade_no());
        result.setOutTradeNo(aliPayPayNotifyIn.getOut_trade_no());
        result.setPayer(aliPayPayNotifyIn.getBuyer_id());
        result.setTradeStatus(aliPayPayNotifyIn.getTrade_status());
        if ("TRADE_SUCCESS".equals(aliPayPayNotifyIn.getTrade_status())
                || "TRADE_FINISHED".equals(aliPayPayNotifyIn.getTrade_status())) {
            result.setPayAmt(AliPayUtils.decimal(aliPayPayNotifyIn.getTotal_amount()));
        }
        return result;
    }

    @Override
    public AliPayQueryOut query(AliPayQueryIn oderIn) throws Exception {
        AliPayQueryOut out = AliPayQueryUtils.query(oderIn);
        
        return out;
    }

    @Override
    public AliPayCloseOut close(AliPayCloseIn closeIn) throws Exception {
        AliPayCloseOut out = AliPayCloseUtils.close(closeIn);
        
        return out;
    }

    @Override
    public AliPayCloseNotifyResult closeNotify(AliPayCloseNotifyIn closeNotifyIn) throws Exception {
        throw new UnsupportedOperationException("支付宝不提供订单关闭异步通知");
    }

    @Override
    public AliPayRefundOut refund(AliPayRefundIn refundIn) throws Exception {
        AliPayRefundOut out = AliPayRefundUtils.refund(refundIn);
        
        return out;
    }

    @Override
    public AliPayRefundNotifyResult refundNotify(AliPayRefundNotifyIn refundNotifyIn) throws Exception {
        throw new UnsupportedOperationException("支付宝不提供退款异步通知，请使用退款查询接口");
    }

    @Override
    public AliPayRefundQueryOut refundQuery(AliPayRefundQueryIn refundQueryIn) throws Exception {
        AliPayRefundQueryOut out = AliPayRefundUtils.query(refundQueryIn);
        
        return out;
    }

    @Override
    public AliPayPayByMchOut payByMch(AliPayPayByMchIn payByMchIn) throws Exception {
        AliPayPayByMchOut out = AliPayPayByMchUtils.payByMch(payByMchIn);
        
        return out;
    }

    @Override
    public AliPayPayByMchQueryOut payByMchQuery(AliPayPayByMchQueryIn payByMchQueryIn) throws Exception {
        AliPayPayByMchQueryOut out = AliPayPayByMchUtils.query(payByMchQueryIn);
        
        return out;
    }

    @Override
    public AliPayAccountQueryOut accountQuery(AliPayAccountQueryIn accountQueryIn) throws Exception {
        AliPayAccountQueryOut out = AliPayAccountQueryUtils.accountQuery(accountQueryIn);
        
        return out;
    }

    @Override
    public AliPayPayByMchNotifyResult payByMchNotify(AliPayPayByMchNotifyIn payByMchNotifyIn) throws Exception {
        throw new UnsupportedOperationException("支付宝不提供转账异步通知，请使用转账查询接口");
    }

    @Override
    public AliPaySignOut sign(AliPaySignIn signIn) throws Exception {
        
        AliPaySignOut out = AliPaySignUtils.sign(signIn);
        
        return out;
    }

    @Override
    public AliPaySignNotifyResult signNotify(AliPaySignNotifyIn aliPaySignNotifyIn) throws Exception {
        AliPayUtils.verifyNotify(aliPaySignNotifyIn);

        AliPaySignNotifyResult result = new AliPaySignNotifyResult();
        result.setExternalAgreementNo(aliPaySignNotifyIn.getExternal_agreement_no());
        result.setExternalLogonId(aliPaySignNotifyIn.getExternal_logon_id());
        result.setAlipayUserId(aliPaySignNotifyIn.getAlipay_user_id());
        return result;
    }

    

 


    
    
}
