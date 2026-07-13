package ma.forevertechnology.missionflow

/**
 * Repository layer.
 * In production, this class would combine Retrofit REST data + Room local cache.
 */
class MissionRepository {

    fun getMissions(): List<Mission> {
        return listOf(
            Mission(
                id = 1,
                clientName = "Banking Client",
                title = "Mobile onboarding workflow",
                consultantName = "Android Consultant",
                status = MissionStatus.IN_PROGRESS,
                priority = Priority.HIGH,
                progress = 72,
                dueDate = "2026-08-15",
                monthlyOnSiteRequired = true
            ),
            Mission(
                id = 2,
                clientName = "Retail Group",
                title = "API integration and client portal",
                consultantName = "Kotlin Developer",
                status = MissionStatus.BLOCKED,
                priority = Priority.CRITICAL,
                progress = 45,
                dueDate = "2026-08-02",
                monthlyOnSiteRequired = false
            ),
            Mission(
                id = 3,
                clientName = "Insurance Partner",
                title = "Claims tracking Android module",
                consultantName = "Mobile Engineer",
                status = MissionStatus.PLANNED,
                priority = Priority.MEDIUM,
                progress = 10,
                dueDate = "2026-09-05",
                monthlyOnSiteRequired = true
            )
        )
    }
}
