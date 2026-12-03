package com.eduardo.alrededor.domain.repository

import com.eduardo.alrededor.domain.model.GeoPoint
import kotlinx.coroutines.flow.Flow

interface LocationRepository {
    fun locationUpdates(): Flow<GeoPoint>
}
