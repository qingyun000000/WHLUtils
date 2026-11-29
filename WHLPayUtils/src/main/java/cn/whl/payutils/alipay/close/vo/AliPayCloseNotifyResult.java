package cn.whl.payutils.alipay.close.vo;

import cn.whl.payutils.alipay.vo.AliPayNotifyResult;
import cn.whl.payutils.common.close.CloseNotifyResult;

/**
 * 支付宝没有订单关闭异步通知，仅保留类型占位。
 *
 * @author wuhailong
 */
public class AliPayCloseNotifyResult extends AliPayNotifyResult implements CloseNotifyResult {
}
