package cn.whl.payutils.alipay.close.vo;

import cn.whl.payutils.alipay.vo.AliPayNotifyIn;
import cn.whl.payutils.common.close.CloseNotifyIn;

/**
 * 支付宝没有订单关闭异步通知，仅保留类型占位。
 *
 * @author wuhailong
 */
public class AliPayCloseNotifyIn extends AliPayNotifyIn implements CloseNotifyIn {
}
