package com.omnidev.domain.agent.service.intent;

import com.omnidev.domain.agent.model.valobj.intent.ConversationContextVO;
import com.omnidev.domain.agent.model.valobj.intent.IntentResultVO;

public interface IIntentClassifier {
    IntentResultVO classify(String message, ConversationContextVO context);
}
