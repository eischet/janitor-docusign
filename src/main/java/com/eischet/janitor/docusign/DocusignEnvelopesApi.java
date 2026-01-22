package com.eischet.janitor.docusign;

import com.docusign.esign.api.EnvelopesApi;
import com.docusign.esign.client.ApiException;
import com.docusign.esign.model.EnvelopeDefinition;
import com.docusign.esign.model.EnvelopeSummary;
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
        // TODO: DISPATCH.addMethod("createEnvelope")
    }

    protected final EnvelopesApi envelopesApi;

    public DocusignEnvelopesApi(final EnvelopesApi envelopesApi) {
        super(DISPATCHER);
        this.envelopesApi = envelopesApi;
    }

    public EnvelopesApi.CreateEnvelopeOptions getCreateEnvelopeOptions() {
        return envelopesApi.new CreateEnvelopeOptions(); // I learned about this syntax just now.
    }

    /*
    //ds-snippet-start:eSign2Step3
    public static EnvelopeSummary signingViaEmail(
            EnvelopesApi envelopesApi,
            String accountId,
            EnvelopeDefinition envelope) throws ApiException {
        var createEnvelopeResponse = envelopesApi.createEnvelopeWithHttpInfo(accountId, envelope,
                envelopesApi.new CreateEnvelopeOptions());
        Map<String, List<String>> headers = createEnvelopeResponse.getHeaders();
        java.util.List<String> remaining = headers.get("X-RateLimit-Remaining");
        java.util.List<String> reset = headers.get("X-RateLimit-Reset");

        if (remaining != null & reset != null) {
            Instant resetInstant = Instant.ofEpochSecond(Long.parseLong(reset.get(0)));
            System.out.println("API calls remaining: " + remaining);
            System.out.println("Next Reset: " + resetInstant);
        }
        return createEnvelopeResponse.getData();
    }
     */

}
