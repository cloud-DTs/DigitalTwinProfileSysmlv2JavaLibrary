package org.example.Model.Strategy.FeedBack;

import org.example.Model.Attribute.TwinAttributeStringUsage;

public interface ExternalFeedBackCoreApi extends FeedBackCoreApi<ExternalFeedBackCore> {
	default TwinAttributeStringUsage getExternalTopic() { return getCore().getExternalTopic(); }
}
