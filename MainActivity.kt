package ma.forevertechnology.missionflow

/**
 * Simplified MainActivity example.
 * In a full Android app this class would extend AppCompatActivity and bind XML views.
 */
class MainActivity {

    private val viewModel = MissionViewModel()

    fun renderDashboard(): String {
        val state = viewModel.getDashboardState()

        return buildString {
            appendLine("MissionFlow Dashboard")
            appendLine("Total missions: ${state.totalMissions}")
            appendLine("Active missions: ${state.activeMissions}")
            appendLine("Blocked missions: ${state.blockedMissions}")
            appendLine("Monthly on-site required: ${state.onSiteRequired}")
            appendLine()
            state.missions.forEach { mission ->
                appendLine("${mission.clientName} - ${mission.title} - ${mission.status} - ${mission.progress}%")
            }
        }
    }
}
