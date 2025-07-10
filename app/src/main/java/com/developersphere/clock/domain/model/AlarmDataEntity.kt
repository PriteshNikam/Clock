<<<<<<<< HEAD:app/src/main/java/com/developersphere/clock/domain/model/AlarmDataEntity.kt
package com.developersphere.clock.domain.model

import com.developersphere.clock.domain.enum.Day
import java.time.LocalDateTime

data class AlarmDataEntity(
    val alarmId: Int? = null,
    var title: String? = null,
    var alarmTime: LocalDateTime? = null,
    var onDay: Map<Day, Boolean>? = null,
    var isActive: Boolean? = null,
)
========
>>>>>>>> origin/feature/integrate_local_db:app/src/main/java/com/developersphere/clock/domain/model/AlarmDataModel.kt
