package com.omnidev.domain.agent.service;

import com.omnidev.domain.agent.model.valobj.intent.IntentResultVO;

public interface IIntentService {
    IntentResultVO classify(String sessionId, String userId, String message);
}
