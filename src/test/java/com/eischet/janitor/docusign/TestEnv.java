package com.eischet.janitor.docusign;

import com.eischet.janitor.api.errors.runtime.JanitorRuntimeException;
import com.eischet.janitor.env.JanitorDefaultEnvironment;
import com.eischet.janitor.runtime.JanitorFormattingGerman;
import com.eischet.janitor.runtime.modules.CollectionsModule;

public class TestEnv {
    public static final JanitorDefaultEnvironment env = new JanitorDefaultEnvironment(new JanitorFormattingGerman()) {
        @Override
        public void warn(final String message) {
            System.err.println("WARN: " + message);
        }
    };

    static {
        // LATER: move these to a saner place!
        env.addModule(CollectionsModule.REGISTRATION);
        env.addModule(DocusignModule.REGISTRATION);
    }

    public interface ScriptConsumer {
        void accept(String script) throws JanitorRuntimeException;
    }
}

