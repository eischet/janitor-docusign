package com.eischet.janitor.docusign;

import com.docusign.esign.api.EnvelopesApi;
import com.docusign.esign.client.ApiClient;
import com.docusign.esign.client.ApiException;
import com.docusign.esign.model.EnvelopeDefinition;
import com.docusign.esign.model.EnvelopeSummary;
import com.eischet.janitor.api.errors.runtime.JanitorNativeException;
import com.eischet.janitor.api.types.composed.JanitorComposed;
import com.eischet.janitor.api.types.dispatch.DispatchTable;
import com.eischet.janitor.api.types.dispatch.Dispatcher;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public class DocusignEnvelopesApi extends JanitorComposed<DocusignEnvelopesApi> {

    public static final DispatchTable<DocusignEnvelopesApi> DISPATCHER = new DispatchTable<>();

    static {
        // EnvelopesApi.CreateEnvelopeOptions
        DISPATCHER.addMethod("CreateEnvelopeOptions", (self, process, arguments) ->
                DocusignModule.enableApply(process, new DocusignCreateEnvelopeOptions(self.getCreateEnvelopeOptions()), arguments));
        DISPATCHER.addMethod("createEnvelope", (self, process, arguments) -> {
            final String accountId = arguments.getRequiredStringValue(0);
            final DocusignEnvelopeDefinition envDef = arguments.getRequired(1, DocusignEnvelopeDefinition.class);
            try {
                final EnvelopeSummary result = self.envelopesApi.createEnvelope(
                        accountId, envDef.getWrapped());
                return new DocusignEnvelopeSummary(result);
            } catch (Exception e) {
                throw new JanitorNativeException(process, "Failed to create envelope", e);
            }

        });
    }

    protected final EnvelopesApi envelopesApi;

    public DocusignEnvelopesApi(final EnvelopesApi envelopesApi) {
        super(DISPATCHER);
        this.envelopesApi = envelopesApi;
    }

    public DocusignEnvelopesApi(final ApiClient apiClient) {
        super(DISPATCHER);
        this.envelopesApi = new EnvelopesApi(apiClient);
    }

    public EnvelopesApi.CreateEnvelopeOptions getCreateEnvelopeOptions() {
        return envelopesApi.new CreateEnvelopeOptions(); // I learned about this syntax just now.
    }

}
