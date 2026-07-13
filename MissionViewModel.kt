package ma.forevertechnology.missionflow

/**
 * Simplified ViewModel-style class.
 * In a full Android project, this would extend AndroidX ViewModel and expose StateFlow.
 */
class MissionViewModel(
    private val repository: MissionRepository = MissionRepository()
) {
    fun getDashboardState(): DashboardState {
        val missions = repository.getMissions()

        return DashboardState(
            totalMissions = missions.size,
            activeMissions = missions.count { it.status == MissionStatus.IN_PROGRESS },
            blockedMissions = missions.count { it.status == MissionStatus.BLOCKED },
            onSiteRequired = missions.count { it.monthlyOnSiteRequired },
            missions = missions
        )
    }
}

data class DashboardState(
    val totalMissions: Int,
    val activeMissions: Int,
    val blockedMissions: Int,
    val onSiteRequired: Int,
    val missions: List<Mission>
)
