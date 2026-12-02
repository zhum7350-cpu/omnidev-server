package com.omnidev.framework.tree;

/**
 * 策略路由映射接口：根据请求参数和动态上下文，返回对应的策略处理器。
 */
public interface StrategyMapper<T, D, R> {

    StrategyHandler<T, D, R> get(T requestParameter, D dynamicContext) throws Exception;

}