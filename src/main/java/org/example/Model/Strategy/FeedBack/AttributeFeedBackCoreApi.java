package org.example.Model.Strategy.FeedBack;

import org.example.Model.Attribute.AttributeTopicUsage;

public interface AttributeFeedBackCoreApi extends FeedBackCoreApi<AttributeFeedBackCore> {
	default AttributeTopicUsage getAttributeTopic() { return getCore().getAttributeTopic(); }
}
