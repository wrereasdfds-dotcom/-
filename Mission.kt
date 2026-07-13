package ma.forevertechnology.missionflow

/**
 * Domain model representing an IT consulting mission.
 * In a full Android project, this file would live in:
 * app/src/main/java/ma/forevertechnology/missionflow/domain/Mission.kt
 */
data class Mission(
    val id: Int,
    val clientName: String,
    val title: String,
    val consultantName: String,
    val status: MissionStatus,
    val priority: Priority,
    val progress: Int,
    val dueDate: String,
    val monthlyOnSiteRequired: Boolean
)

enum class MissionStatus {
    PLANNED,
    IN_PROGRESS,
    BLOCKED,
    DELIVERED
}

enum class Priority {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL
}
