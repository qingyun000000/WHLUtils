package cn.whl.payutils.common;

import cn.whl.payutils.alipay.AliPay;
import cn.whl.payutils.alipay.accountQuery.vo.AliPayAccountQueryIn;
import cn.whl.payutils.alipay.sign.vo.AliPaySignIn;
import cn.whl.payutils.alipay.sign.vo.AliPaySignNotifyIn;
import cn.whl.payutils.alipay.close.vo.AliPayCloseIn;
import cn.whl.payutils.alipay.close.vo.AliPayCloseNotifyIn;
import cn.whl.payutils.alipay.create.vo.AliPayCreateIn;
import cn.whl.payutils.alipay.pay.vo.AliPayPayIn;
import cn.whl.payutils.alipay.pay.vo.AliPayPayNotifyIn;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchIn;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchNotifyIn;
import cn.whl.payutils.alipay.payByMch.vo.AliPayPayByMchQueryIn;
import cn.whl.payutils.alipay.query.vo.AliPayQueryIn;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundIn;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundNotifyIn;
import cn.whl.payutils.alipay.refund.vo.AliPayRefundQueryIn;
import cn.whl.payutils.enums.Platform;
import cn.whl.payutils.common.accountQuery.AccountQueryIn;
import cn.whl.payutils.common.accountQuery.AccountQueryOut;
import cn.whl.payutils.common.sign.SignIn;
import cn.whl.payutils.common.sign.SignNotifyIn;
import cn.whl.payutils.common.sign.SignNotifyResult;
import cn.whl.payutils.common.sign.SignOut;
import cn.whl.payutils.common.close.CloseNotifyIn;
import cn.whl.payutils.common.close.CloseNotifyResult;
import cn.whl.payutils.common.pay.PayNotifyResult;
import cn.whl.payutils.common.refund.RefundIn;
import cn.whl.payutils.common.refund.RefundNotifyIn;
import cn.whl.payutils.common.refund.RefundQueryOut;
import cn.whl.payutils.wechatPay.accountQuery.WeChatAccountQueryIn;
import cn.whl.payutils.wechatPay.close.WeChatCloseIn;
import cn.whl.payutils.wechatPay.close.WeChatCloseNotify;
import cn.whl.payutils.wechatPay.create.WeChatCreateIn;
import cn.whl.payutils.wechatPay.payByMch.WeChatPayByMchNotify;
import cn.whl.payutils.wechatPay.payByMch.WeChatPayByMchQueryIn;
import cn.whl.payutils.wechatPay.pay.WeChatPayIn;
import cn.whl.payutils.wechatPay.pay.WeChatPayNotify;
import cn.whl.payutils.wechatPay.query.WeChatQueryIn;
import cn.whl.payutils.wechatPay.refund.WeChatRefundNotify;
import cn.whl.payutils.wechatPay.refund.WeChatRefundQueryIn;
import cn.whl.payutils.common.create.CreateIn;
import cn.whl.payutils.wechatPay.WeChat;
import cn.whl.payutils.common.create.CreateOut;
import cn.whl.payutils.common.pay.PayIn;
import cn.whl.payutils.common.pay.PayNotifyIn;
import cn.whl.payutils.wechatPay.payByMch.WeChatPayByMchIn;
import cn.whl.payutils.wechatPay.refund.WeChatRefundIn;
import cn.whl.payutils.wechatPay.sign.WeChatSignIn;
import cn.whl.payutils.wechatPay.sign.WeChatSignNotifyIn;

/**
 * 订单工具类
 * @author wuhailong
 */
public class PayUtils {
    
    private static final Pay ALIPAY = new AliPay();

    private static final Pay WECHAT = new WeChat();
    
    /**
     * 创建订单
     * @param in
     * @return
     * @throws Exception 
     */
    public static CreateOut create(CreateIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayCreateIn createIn = (AliPayCreateIn)in;
            return ALIPAY.create(createIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatCreateIn createIn = (WeChatCreateIn)in;
            return WECHAT.create(createIn);
        }
        
        return null;
    }
    
    /**
     * 支付
     * @param in
     * @return
     * @throws Exception 
     */
    public static PayOut pay(PayIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayPayIn payIn = (AliPayPayIn)in;
            return ALIPAY.pay(payIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatPayIn payIn = (WeChatPayIn)in;
            return WECHAT.pay(payIn);
        }
        
        return null;
    }
    
    /**
     * 支付回调
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static PayNotifyResult payNotify(PayNotifyIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayPayNotifyIn payNotifyIn = (AliPayPayNotifyIn)in;
            return ALIPAY.payNotify(payNotifyIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatPayNotify payIn = (WeChatPayNotify)in;
            return WECHAT.payNotify(payIn);
        }
        
        return null;
    }
    
    /**
     * 订单支付状态查询
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static QueryOut query(QueryIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayQueryIn payIn = (AliPayQueryIn)in;
            return ALIPAY.query(payIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatQueryIn payIn = (WeChatQueryIn)in;
            return WECHAT.query(payIn);
        }
        
        return null;
    }
    
    /**
     * 关闭
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static CloseOut close(CloseIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayCloseIn payIn = (AliPayCloseIn)in;
            return ALIPAY.close(payIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatCloseIn payIn = (WeChatCloseIn)in;
            return WECHAT.close(payIn);
        }
        
        return null;
    }
    
    /**
     * 关闭回调
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static CloseNotifyResult closeNotify(CloseNotifyIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayCloseNotifyIn notifyIn = (AliPayCloseNotifyIn)in;
            return ALIPAY.closeNotify(notifyIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatCloseNotify notifyIn = (WeChatCloseNotify)in;
            return WECHAT.closeNotify(notifyIn);
        }
        
        return null;
    }
    
    /**
     * 商户退款
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static RefundOut refund(RefundIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayRefundIn refundIn = (AliPayRefundIn)in;
            return ALIPAY.refund(refundIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatRefundIn refundIn = (WeChatRefundIn)in;
            return WECHAT.refund(refundIn);
        }
        
        return null;
    }
    
    /**
     * 商户退款回调
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static RefundNotifyResult refundNotify(RefundNotifyIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayRefundNotifyIn notifyIn = (AliPayRefundNotifyIn)in;
            return ALIPAY.refundNotify(notifyIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatRefundNotify notifyIn = (WeChatRefundNotify)in;
            return WECHAT.refundNotify(notifyIn);
        }
        
        return null;
    }
    
    /**
     * 商户退款查询
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static RefundQueryOut refundQuery(RefundQueryIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayRefundQueryIn queryIn = (AliPayRefundQueryIn)in;
            return ALIPAY.refundQuery(queryIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatRefundQueryIn queryIn = (WeChatRefundQueryIn)in;
            return WECHAT.refundQuery(queryIn);
        }
        
        return null;
    }
    
    /**
     * 商家支付
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static PayByMchOut payByMch(PayByMchIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayPayByMchIn payByMchIn = (AliPayPayByMchIn)in;
            return ALIPAY.payByMch(payByMchIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatPayByMchIn payByMchIn = (WeChatPayByMchIn)in;
            return WECHAT.payByMch(payByMchIn);
        }
        
        return null;
    }
    
    /**
     * 商家支付结果查询
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static PayByMchQueryOut payByMchQuery(PayByMchQueryIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayPayByMchQueryIn queryIn = (AliPayPayByMchQueryIn)in;
            return ALIPAY.payByMchQuery(queryIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatPayByMchQueryIn queryIn = (WeChatPayByMchQueryIn)in;
            return WECHAT.payByMchQuery(queryIn);
        }
        
        return null;
    }
    
    /**
     * 账户余额查询
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static AccountQueryOut accountQuery(AccountQueryIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayAccountQueryIn queryIn = (AliPayAccountQueryIn)in;
            return ALIPAY.accountQuery(queryIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatAccountQueryIn queryIn = (WeChatAccountQueryIn)in;
            return WECHAT.accountQuery(queryIn);
        }
        
        return null;
    }
    
    /**
     * 商家支付回调
     * @param in
     * @return
     * @throws java.lang.Exception
     */
    public static PayByMchNotifyResult payByMchNotify(PayByMchNotifyIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPayPayByMchNotifyIn notifyIn = (AliPayPayByMchNotifyIn)in;
            return ALIPAY.payByMchNotify(notifyIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatPayByMchNotify notifyIn = (WeChatPayByMchNotify)in;
            return WECHAT.payByMchNotify(notifyIn);
        }
        
        return null;
    }
    
    /**
     * 代扣签约
     * @param in
     * @return
     * @throws Exception
     */
    public static SignOut sign(SignIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPaySignIn payIn = (AliPaySignIn)in;
            return ALIPAY.sign(payIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatSignIn payIn = (WeChatSignIn)in;
            return WECHAT.sign(payIn);
        }
        return null;
    }
    
    /**
     * 代扣签约回调
     * @param in
     * @return
     * @throws Exception
     */
    public static SignNotifyResult signNotify(SignNotifyIn in) throws Exception{
        if(in.getPlatform() == Platform.ALIPAY){
            AliPaySignNotifyIn payIn = (AliPaySignNotifyIn)in;
            return ALIPAY.signNotify(payIn);
        }else if(in.getPlatform() == Platform.WECHAT){
            WeChatSignNotifyIn payIn = (WeChatSignNotifyIn)in;
            return WECHAT.signNotify(payIn);
        }
        
        return null;
    }
}
