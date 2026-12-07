package com.professorassistant.app.core.feature.registry

enum class FeatureCategory(val displayName: String) {
    CORE_ASSISTANT("Core Assistant"),
    ANDROID_CONTROL("Android Control"),
    AI_INTELLIGENCE("AI Intelligence"),
    COMMUNICATION("Communication"),
    AUTOMATION("Automation"),
    ADVANCED("Advanced"),
    PRIVACY_SECURITY("Privacy & Security"),
}

enum class FeatureAvailability {
    AVAILABLE,
    COMING_SOON,
    BETA,
    DISABLED,
}

enum class ImplementationStatus {
    NOT_STARTED,
    IN_PROGRESS,
    IMPLEMENTED,
    VERIFIED,
}

enum class FeaturePermission {
    MICROPHONE,
    ACCESSIBILITY,
    NOTIFICATIONS,
    CONTACTS,
    PHONE,
    SMS,
    SCREEN_CAPTURE,
    MODIFY_SYSTEM_SETTINGS,
    BLUETOOTH,
    FOREGROUND_SERVICE,
    CALENDAR,
    ALARM,
    POST_NOTIFICATIONS,
    INTERNET,
}

data class ProfessorFeature(
    val id: String,
    val displayName: String,
    val description: String,
    val category: FeatureCategory,
    val availability: FeatureAvailability = FeatureAvailability.COMING_SOON,
    val requiredPermissions: Set<FeaturePermission> = emptySet(),
    val implementationStatus: ImplementationStatus = ImplementationStatus.NOT_STARTED,
) {
    val isUsable: Boolean
        get() = availability == FeatureAvailability.AVAILABLE || availability == FeatureAvailability.BETA
}

object FeatureRegistry {
    private val features = listOf(
        feature("core.voice_assistant", "Voice Assistant", "Natural voice conversation and spoken responses.", FeatureCategory.CORE_ASSISTANT, setOf(FeaturePermission.MICROPHONE)),
        feature("core.text_chat", "Text Chat", "Type messages and receive assistant responses.", FeatureCategory.CORE_ASSISTANT),
        feature("core.speech_recognition", "Speech Recognition", "Convert spoken input into text on supported Android devices.", FeatureCategory.CORE_ASSISTANT, setOf(FeaturePermission.MICROPHONE)),
        feature("core.text_to_speech", "Text-to-Speech", "Speak assistant responses using Android TTS.", FeatureCategory.CORE_ASSISTANT),
        feature("core.bangla_language", "Bangla Language", "Bangla conversation and response support.", FeatureCategory.CORE_ASSISTANT),
        feature("core.english_language", "English Language", "English conversation and response support.", FeatureCategory.CORE_ASSISTANT),
        feature("core.conversation_history", "Conversation History", "Review locally retained conversations.", FeatureCategory.CORE_ASSISTANT),
        feature("core.context_awareness", "Context Awareness", "Resolve follow-up requests using approved conversation context.", FeatureCategory.CORE_ASSISTANT),
        feature("core.personal_memory", "Personal Memory", "Store only user-approved preferences and useful context.", FeatureCategory.CORE_ASSISTANT),
        feature("core.custom_personality", "Custom Assistant Personality", "Configure tone and response style.", FeatureCategory.CORE_ASSISTANT),

        feature("control.open_apps", "Open Applications", "Launch explicitly requested installed applications.", FeatureCategory.ANDROID_CONTROL),
        feature("control.switch_apps", "Switch Applications", "Move between applications using supported Android APIs.", FeatureCategory.ANDROID_CONTROL),
        feature("control.home", "Home Navigation", "Navigate to the Android home screen.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("control.back", "Back Navigation", "Perform a back navigation action.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("control.recent_apps", "Recent Apps", "Open the Android recent apps interface.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("control.tap", "Tap Interaction", "Perform confirmed taps through accessibility.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("control.long_press", "Long Press", "Perform confirmed long-press gestures.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("control.swipe", "Swipe", "Perform confirmed swipe gestures.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("control.scroll", "Scroll", "Scroll supported screens.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("control.text_input", "Text Input", "Enter text in approved user-selected fields.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("control.screen_interaction", "Screen Interaction", "Coordinate supported accessibility actions.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("control.screenshot", "Screenshot", "Capture a screenshot only after Android authorization.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.SCREEN_CAPTURE)),
        feature("control.brightness", "Brightness Control", "Adjust screen brightness with user permission.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.MODIFY_SYSTEM_SETTINGS)),
        feature("control.volume", "Volume Control", "Adjust supported audio streams.", FeatureCategory.ANDROID_CONTROL),
        feature("control.flashlight", "Flashlight", "Control the device flashlight.", FeatureCategory.ANDROID_CONTROL),
        feature("control.bluetooth", "Bluetooth Settings", "Open Bluetooth settings or report status.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.BLUETOOTH)),
        feature("control.wifi", "Wi-Fi Settings", "Open Wi-Fi settings or report status.", FeatureCategory.ANDROID_CONTROL),
        feature("control.alarms", "Alarm Management", "Create or inspect alarms through supported intents.", FeatureCategory.ANDROID_CONTROL, setOf(FeaturePermission.ALARM)),

        feature("ai.intent", "Intent Understanding", "Detect a bounded set of supported user intentions.", FeatureCategory.AI_INTELLIGENCE),
        feature("ai.planning", "Task Planning", "Plan allowed multi-step task workflows.", FeatureCategory.AI_INTELLIGENCE),
        feature("ai.multi_step", "Multi-Step Execution", "Execute typed, allowlisted action sequences.", FeatureCategory.AI_INTELLIGENCE),
        feature("ai.screen_understanding", "Screen Understanding", "Understand only explicitly shared, authorized screen content.", FeatureCategory.AI_INTELLIGENCE, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("ai.contextual_assistance", "Contextual Assistance", "Offer assistance grounded in approved context.", FeatureCategory.AI_INTELLIGENCE),
        feature("ai.task_verification", "Task Verification", "Verify execution results before reporting success.", FeatureCategory.AI_INTELLIGENCE),
        feature("ai.error_recovery", "Error Recovery", "Explain failures and attempt only safe recoveries.", FeatureCategory.AI_INTELLIGENCE),
        feature("ai.smart_suggestions", "Smart Suggestions", "Suggest useful next steps without executing them.", FeatureCategory.AI_INTELLIGENCE),
        feature("ai.preference_learning", "User Preference Learning", "Learn preferences only with explicit approval.", FeatureCategory.AI_INTELLIGENCE),

        feature("communication.contacts", "Contact Search", "Search contacts only after permission is granted.", FeatureCategory.COMMUNICATION, setOf(FeaturePermission.CONTACTS)),
        feature("communication.dialer", "Dialer Integration", "Open the dialer or initiate an authorized call.", FeatureCategory.COMMUNICATION, setOf(FeaturePermission.PHONE)),
        feature("communication.call_assistance", "Call Assistance", "Prepare and confirm supported call actions.", FeatureCategory.COMMUNICATION, setOf(FeaturePermission.PHONE)),
        feature("communication.sms", "SMS Composition", "Open a composed SMS for explicit review.", FeatureCategory.COMMUNICATION, setOf(FeaturePermission.SMS)),
        feature("communication.message_preview", "Message Preview", "Preview communication content before sending.", FeatureCategory.COMMUNICATION),
        feature("communication.messaging_apps", "Supported Messaging App Integration", "Interact only with explicitly supported messaging applications.", FeatureCategory.COMMUNICATION),
        feature("communication.notification_reading", "Notification Reading", "Read notifications only while notification access is enabled.", FeatureCategory.COMMUNICATION, setOf(FeaturePermission.NOTIFICATIONS)),
        feature("communication.notification_summary", "Notification Summarization", "Summarize authorized notification content.", FeatureCategory.COMMUNICATION, setOf(FeaturePermission.NOTIFICATIONS)),
        feature("communication.notification_actions", "Supported Notification Actions", "Offer allowlisted notification actions with confirmation.", FeatureCategory.COMMUNICATION, setOf(FeaturePermission.NOTIFICATIONS)),

        feature("automation.custom_commands", "Custom Voice Commands", "Create explicit local voice command mappings.", FeatureCategory.AUTOMATION, setOf(FeaturePermission.MICROPHONE)),
        feature("automation.routines", "Routine Creation", "Create reviewed routines from predefined actions.", FeatureCategory.AUTOMATION),
        feature("automation.scheduled", "Scheduled Tasks", "Schedule supported tasks with Android background limits respected.", FeatureCategory.AUTOMATION, setOf(FeaturePermission.FOREGROUND_SERVICE)),
        feature("automation.conditional", "Conditional Automation", "Run explicit conditions and allowlisted actions.", FeatureCategory.AUTOMATION),
        feature("automation.queue", "Task Queue", "Queue and track supported tasks.", FeatureCategory.AUTOMATION),
        feature("automation.history", "Automation History", "Inspect execution and verification history.", FeatureCategory.AUTOMATION),
        feature("automation.emergency_stop", "Emergency Stop", "Immediately stop active tasks and automation.", FeatureCategory.AUTOMATION),

        feature("advanced.wake_word", "Wake Word", "Listen for a wake phrase through an authorized foreground service.", FeatureCategory.ADVANCED, setOf(FeaturePermission.MICROPHONE, FeaturePermission.FOREGROUND_SERVICE)),
        feature("advanced.hands_free", "Hands-Free Mode", "Control supported hands-free interactions with visible status.", FeatureCategory.ADVANCED, setOf(FeaturePermission.MICROPHONE, FeaturePermission.FOREGROUND_SERVICE)),
        feature("advanced.offline_commands", "Offline Voice Commands", "Process a bounded set of commands locally.", FeatureCategory.ADVANCED, setOf(FeaturePermission.MICROPHONE)),
        feature("advanced.on_device_ai", "On-Device AI", "Run an explicitly packaged local model adapter.", FeatureCategory.ADVANCED),
        feature("advanced.cloud_ai", "Cloud AI", "Use an external AI service only after consent.", FeatureCategory.ADVANCED, setOf(FeaturePermission.INTERNET)),
        feature("advanced.hybrid_ai", "Hybrid AI", "Coordinate local and consented cloud AI adapters.", FeatureCategory.ADVANCED, setOf(FeaturePermission.INTERNET)),
        feature("advanced.voice_personalization", "Voice Personalization", "Configure approved speech input and output preferences.", FeatureCategory.ADVANCED, setOf(FeaturePermission.MICROPHONE)),
        feature("advanced.context_memory", "Advanced Context Memory", "Retain and manage long-term context with user controls.", FeatureCategory.ADVANCED),

        feature(
            id = "privacy.permission_center",
            displayName = "Permission Center",
            description = "Review declared app permissions and open Android settings. Special access controls are still in development.",
            category = FeatureCategory.PRIVACY_SECURITY,
            availability = FeatureAvailability.BETA,
            implementationStatus = ImplementationStatus.IN_PROGRESS,
        ),
        feature("privacy.accessibility_control", "Accessibility Control", "Enable, inspect, or disable accessibility-based controls.", FeatureCategory.PRIVACY_SECURITY, setOf(FeaturePermission.ACCESSIBILITY)),
        feature("privacy.dashboard", "Privacy Dashboard", "Review data and service activity.", FeatureCategory.PRIVACY_SECURITY),
        feature("privacy.local_data", "Local Data Management", "Export or delete locally stored data.", FeatureCategory.PRIVACY_SECURITY),
        feature("privacy.voice_history", "Voice History Management", "Review and delete retained voice-related data.", FeatureCategory.PRIVACY_SECURITY, setOf(FeaturePermission.MICROPHONE)),
        feature("privacy.cloud_consent", "Cloud AI Consent", "Grant, review, and revoke cloud AI consent.", FeatureCategory.PRIVACY_SECURITY, setOf(FeaturePermission.INTERNET)),
        feature("privacy.action_confirmation", "Action Confirmation", "Require confirmation before sensitive actions.", FeatureCategory.PRIVACY_SECURITY),
        feature("privacy.audit_log", "Security Audit Log", "Record assistant decisions and execution outcomes.", FeatureCategory.PRIVACY_SECURITY),
        feature("privacy.emergency_disable", "Emergency Disable", "Disable all sensitive Professor services immediately.", FeatureCategory.PRIVACY_SECURITY),
    )

    val all: List<ProfessorFeature> = features

    fun byCategory(category: FeatureCategory): List<ProfessorFeature> =
        features.filter { it.category == category }

    fun find(id: String): ProfessorFeature? =
        features.firstOrNull { it.id == id }

    private fun feature(
        id: String,
        displayName: String,
        description: String,
        category: FeatureCategory,
        permissions: Set<FeaturePermission> = emptySet(),
        availability: FeatureAvailability = FeatureAvailability.COMING_SOON,
        implementationStatus: ImplementationStatus = ImplementationStatus.NOT_STARTED,
    ) = ProfessorFeature(
        id = id,
        displayName = displayName,
        description = description,
        category = category,
        availability = availability,
        requiredPermissions = permissions,
        implementationStatus = implementationStatus,
    )
}
