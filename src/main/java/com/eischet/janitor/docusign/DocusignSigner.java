package com.eischet.janitor.docusign;

import com.docusign.esign.model.Signer;
import com.eischet.janitor.api.types.composed.JanitorComposed;
import com.eischet.janitor.api.types.dispatch.DispatchTable;

public class DocusignSigner extends JanitorComposed<DocusignSigner> {

    public static final DispatchTable<DocusignSigner> DISPATCHER = new DispatchTable<>();

    static {
        DISPATCHER.addStringProperty("email", self -> self.wrapped.getEmail(), (self, value) -> self.wrapped.setEmail(value));
        DISPATCHER.addStringProperty("name", self -> self.wrapped.getName(), (self, value) -> self.wrapped.setName(value));
        DISPATCHER.addStringProperty("clientUserId", self -> self.wrapped.getClientUserId(), (self, value) -> self.wrapped.setClientUserId(value));
        DISPATCHER.addStringProperty("accessCode", self -> self.wrapped.getAccessCode(), (self, value) -> self.wrapped.setAccessCode(value));
        DISPATCHER.addStringProperty("routingOrder", self -> self.wrapped.getRoutingOrder(), (self, value) -> self.wrapped.setRoutingOrder(value));
        DISPATCHER.addStringProperty("recipientId", self -> self.wrapped.getRecipientId(), (self, value) -> self.wrapped.setRecipientId(value));
        DISPATCHER.addStringProperty("recipientType", self -> self.wrapped.getRecipientType(), (self, value) -> self.wrapped.setRecipientType(value));


        // private PropertyMetadata accessCodeMetadata = null;

        /*
        @JsonProperty("addAccessCodeToEmail")
        private String addAccessCodeToEmail = null;

        @JsonProperty("additionalNotifications")
        private java.util.List<RecipientAdditionalNotification> additionalNotifications = null;

        @JsonProperty("agentCanEditEmail")
        private String agentCanEditEmail = null;

        @JsonProperty("agentCanEditName")
        private String agentCanEditName = null;

        @JsonProperty("allowSystemOverrideForLockedRecipient")
        private String allowSystemOverrideForLockedRecipient = null;

        @JsonProperty("autoNavigation")
        private String autoNavigation = null;

        @JsonProperty("autoRespondedReason")
        private String autoRespondedReason = null;

        @JsonProperty("bulkRecipientsUri")
        private String bulkRecipientsUri = null;

        @JsonProperty("bulkSendV2Recipient")
        private String bulkSendV2Recipient = null;

        @JsonProperty("canSignOffline")
        private String canSignOffline = null;

        @JsonProperty("clientUserId")
        private String clientUserId = null;

        @JsonProperty("completedCount")
        private String completedCount = null;

        @JsonProperty("consentDetailsList")
        private java.util.List<ConsentDetails> consentDetailsList = null;

        @JsonProperty("creationReason")
        private String creationReason = null;

        @JsonProperty("customFields")
        private java.util.List<String> customFields = null;

        @JsonProperty("declinedDateTime")
        private String declinedDateTime = null;

        @JsonProperty("declinedReason")
        private String declinedReason = null;

        @JsonProperty("defaultRecipient")
        private String defaultRecipient = null;

        @JsonProperty("delegatedBy")
        private DelegationInfo delegatedBy = null;

        @JsonProperty("delegatedTo")
        private java.util.List<DelegationInfo> delegatedTo = null;

        @JsonProperty("deliveredDateTime")
        private String deliveredDateTime = null;

        @JsonProperty("deliveryMethod")
        private String deliveryMethod = null;

        @JsonProperty("deliveryMethodMetadata")
        private PropertyMetadata deliveryMethodMetadata = null;

        @JsonProperty("designatorId")
        private String designatorId = null;

        @JsonProperty("designatorIdGuid")
        private String designatorIdGuid = null;

        @JsonProperty("documentTemplateId")
        private String documentTemplateId = null;

        @JsonProperty("documentVisibility")
        private java.util.List<DocumentVisibility> documentVisibility = null;

        @JsonProperty("email")
        private String email = null;

        @JsonProperty("emailMetadata")
        private PropertyMetadata emailMetadata = null;

        @JsonProperty("emailNotification")
        private RecipientEmailNotification emailNotification = null;

        @JsonProperty("emailRecipientPostSigningURL")
        private String emailRecipientPostSigningURL = null;

        @JsonProperty("embeddedRecipientStartURL")
        private String embeddedRecipientStartURL = null;

        @JsonProperty("errorDetails")
        private ErrorDetails errorDetails = null;

        @JsonProperty("excludedDocuments")
        private java.util.List<String> excludedDocuments = null;

        @JsonProperty("faxNumber")
        private String faxNumber = null;

        @JsonProperty("faxNumberMetadata")
        private PropertyMetadata faxNumberMetadata = null;

        @JsonProperty("firstName")
        private String firstName = null;

        @JsonProperty("firstNameMetadata")
        private PropertyMetadata firstNameMetadata = null;

        @JsonProperty("fullName")
        private String fullName = null;

        @JsonProperty("fullNameMetadata")
        private PropertyMetadata fullNameMetadata = null;

        @JsonProperty("idCheckConfigurationName")
        private String idCheckConfigurationName = null;

        @JsonProperty("idCheckConfigurationNameMetadata")
        private PropertyMetadata idCheckConfigurationNameMetadata = null;

        @JsonProperty("idCheckInformationInput")
        private IdCheckInformationInput idCheckInformationInput = null;

        @JsonProperty("identityVerification")
        private RecipientIdentityVerification identityVerification = null;

        @JsonProperty("inheritEmailNotificationConfiguration")
        private String inheritEmailNotificationConfiguration = null;

        @JsonProperty("isBulkRecipient")
        private String isBulkRecipient = null;

        @JsonProperty("isBulkRecipientMetadata")
        private PropertyMetadata isBulkRecipientMetadata = null;

        @JsonProperty("lastName")
        private String lastName = null;

        @JsonProperty("lastNameMetadata")
        private PropertyMetadata lastNameMetadata = null;

        @JsonProperty("lockedRecipientPhoneAuthEditable")
        private String lockedRecipientPhoneAuthEditable = null;

        @JsonProperty("lockedRecipientSmsEditable")
        private String lockedRecipientSmsEditable = null;

        @JsonProperty("name")
        private String name = null;

        @JsonProperty("nameMetadata")
        private PropertyMetadata nameMetadata = null;

        @JsonProperty("notaryId")
        private String notaryId = null;

        @JsonProperty("notarySignerEmailSent")
        private String notarySignerEmailSent = null;

        @JsonProperty("note")
        private String note = null;

        @JsonProperty("noteMetadata")
        private PropertyMetadata noteMetadata = null;

        @JsonProperty("offlineAttributes")
        private OfflineAttributes offlineAttributes = null;

        @JsonProperty("phoneAuthentication")
        private RecipientPhoneAuthentication phoneAuthentication = null;

        @JsonProperty("phoneNumber")
        private RecipientPhoneNumber phoneNumber = null;

        @JsonProperty("proofFile")
        private RecipientProofFile proofFile = null;

        @JsonProperty("recipientAttachments")
        private java.util.List<RecipientAttachment> recipientAttachments = null;

        @JsonProperty("recipientAuthenticationStatus")
        private AuthenticationStatus recipientAuthenticationStatus = null;

        @JsonProperty("recipientFeatureMetadata")
        private java.util.List<FeatureAvailableMetadata> recipientFeatureMetadata = null;

        @JsonProperty("recipientIdGuid")
        private String recipientIdGuid = null;

        @JsonProperty("recipientSignatureProviders")
        private java.util.List<RecipientSignatureProvider> recipientSignatureProviders = null;

        @JsonProperty("recipientSuppliesTabs")
        private String recipientSuppliesTabs = null;

        @JsonProperty("recipientType")
        private String recipientType = null;

        @JsonProperty("recipientTypeMetadata")
        private PropertyMetadata recipientTypeMetadata = null;

        @JsonProperty("requireIdLookup")
        private String requireIdLookup = null;

        @JsonProperty("requireIdLookupMetadata")
        private PropertyMetadata requireIdLookupMetadata = null;

        @JsonProperty("requireSignerCertificate")
        private String requireSignerCertificate = null;

        @JsonProperty("requireSignOnPaper")
        private String requireSignOnPaper = null;

        @JsonProperty("requireUploadSignature")
        private String requireUploadSignature = null;

        @JsonProperty("roleName")
        private String roleName = null;


        // @JsonProperty("routingOrderMetadata") private PropertyMetadata routingOrderMetadata = null;

        @JsonProperty("sentDateTime")
        private String sentDateTime = null;

        @JsonProperty("signatureInfo")
        private RecipientSignatureInformation signatureInfo = null;

        @JsonProperty("signedDateTime")
        private String signedDateTime = null;

        @JsonProperty("signInEachLocation")
        private String signInEachLocation = null;

        @JsonProperty("signInEachLocationMetadata")
        private PropertyMetadata signInEachLocationMetadata = null;

        @JsonProperty("signingGroupId")
        private String signingGroupId = null;

        @JsonProperty("signingGroupIdMetadata")
        private PropertyMetadata signingGroupIdMetadata = null;

        @JsonProperty("signingGroupName")
        private String signingGroupName = null;

        @JsonProperty("signingGroupUsers")
        private java.util.List<UserInfo> signingGroupUsers = null;

        @JsonProperty("smsAuthentication")
        private RecipientSMSAuthentication smsAuthentication = null;

        @JsonProperty("socialAuthentications")
        private java.util.List<SocialAuthentication> socialAuthentications = null;

        @JsonProperty("status")
        private String status = null;

        @JsonProperty("statusCode")
        private String statusCode = null;

        @JsonProperty("suppressEmails")
        private String suppressEmails = null;

        @JsonProperty("tabs")
        private Tabs tabs = null;

        @JsonProperty("templateLocked")
        private String templateLocked = null;

        @JsonProperty("templateRequired")
        private String templateRequired = null;

        @JsonProperty("totalTabCount")
        private String totalTabCount = null;

        @JsonProperty("userId")
        private String userId = null;

        @JsonProperty("webFormRecipientViewId")
        private String webFormRecipientViewId = null;
*/
    }

    private final Signer wrapped;

    public DocusignSigner() {
        super(DISPATCHER);
        this.wrapped = new Signer();
    }

}
