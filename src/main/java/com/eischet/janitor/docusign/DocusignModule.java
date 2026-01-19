package com.eischet.janitor.docusign;

import com.eischet.janitor.api.modules.JanitorModule;
import com.eischet.janitor.api.modules.JanitorModuleRegistration;
import com.eischet.janitor.api.types.composed.JanitorComposed;
import com.eischet.janitor.api.types.dispatch.DispatchTable;

public class DocusignModule extends JanitorComposed<DocusignModule> implements JanitorModule {

    public static final JanitorModuleRegistration REGISTRATION = new JanitorModuleRegistration("docusign", DocusignModule::new);

    private static final DispatchTable<DocusignModule> DISPATCHER = new DispatchTable<>();

    static {
        DISPATCHER.addMethod("Signer", (self, process, args) -> new DocusignSigner());
        DISPATCHER.addMethod("CarbonCopy", (self, process, args) -> new DocusignCarbonCopy());
    }

    public DocusignModule() {
        super(DISPATCHER);
    }

}
