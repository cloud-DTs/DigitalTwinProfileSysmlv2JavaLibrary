package org.example.Model.Strategy.FeedBack;

import Model.Core.CoreApi;
import org.example.Model.Attribute.TwinAttributeStringUsage;

import java.util.Optional;

public interface FeedBackCoreApi<C extends FeedBackCore> extends CoreApi<C> {
	default Optional<TwinAttributeStringUsage> getCustomPayload() { return getCore().getCustomPayload(); }
}
