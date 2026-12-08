package org.example.Model.Strategy.FeedBack;

import org.example.Model.Component.ComponentTopicUsage;

public interface ComponentFeedBackCoreApi extends FeedBackCoreApi<ComponentFeedBackCore> {
	default ComponentTopicUsage getComponentTopic() { return getCore().getComponentTopic(); }
}
