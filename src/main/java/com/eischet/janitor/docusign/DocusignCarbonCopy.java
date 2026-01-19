package com.eischet.janitor.docusign;

import com.docusign.esign.model.CarbonCopy;
import com.eischet.janitor.api.types.composed.JanitorComposed;
import com.eischet.janitor.api.types.dispatch.DispatchTable;

public class DocusignCarbonCopy extends JanitorComposed<DocusignCarbonCopy> {

    public static final DispatchTable<DocusignCarbonCopy> DISPATCHER = new DispatchTable<>();

    static {
        DISPATCHER.addStringProperty("email", self -> self.wrapped.getEmail(), (self, value) -> self.wrapped.setEmail(value));
        // TODO: all the other properties...
    }

    private final CarbonCopy wrapped;

    public DocusignCarbonCopy() {
        super(DISPATCHER);
        this.wrapped = new CarbonCopy();
    }


}
