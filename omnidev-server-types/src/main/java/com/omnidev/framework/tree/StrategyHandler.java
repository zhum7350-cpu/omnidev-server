package com.omnidev.framework.tree;

/**
 * 策略处理器接口：执行具体策略。
 */
public interface StrategyHandler<T, D, R> {

    StrategyHandler DEFAULT = (requestParameter, dynamicContext) -> null;

    R apply(T requestParameter, D dynamicContext) throws Exception;

}