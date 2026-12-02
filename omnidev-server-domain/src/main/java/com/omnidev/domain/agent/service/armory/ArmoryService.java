package com.omnidev.domain.agent.service.armory;

import com.omnidev.domain.agent.model.entity.ArmoryCommandEntity;
import com.omnidev.domain.agent.model.valobj.AiAgentConfigTableVO;
import com.omnidev.domain.agent.model.valobj.AiAgentRegisterVO;
import com.omnidev.domain.agent.service.IArmoryService;
import com.omnidev.domain.agent.service.armory.factory.DefaultArmoryFactory;
import com.omnidev.framework.tree.StrategyHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@Service
public class ArmoryService implements IArmoryService {

    @Resource
    private DefaultArmoryFactory defaultArmoryFactory;

    @Override
    public void acceptArmoryAgents(List<AiAgentConfigTableVO> tables) throws Exception {
        for (AiAgentConfigTableVO table : tables) {
            StrategyHandler<ArmoryCommandEntity, DefaultArmoryFactory.DynamicContext, AiAgentRegisterVO> handler = defaultArmoryFactory.armoryStrategyHandler();
            handler.apply(
                    ArmoryCommandEntity.builder()
                            .aiAgentConfigTableVO(table)
                            .build(),
                    new DefaultArmoryFactory.DynamicContext());
        }
    }

}
