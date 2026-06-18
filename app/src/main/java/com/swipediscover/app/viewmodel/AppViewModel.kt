package com.swipediscover.app.viewmodel

import androidx.lifecycle.ViewModel
import com.swipediscover.app.model.Venue
import com.swipediscover.app.model.VenueCategory
import com.swipediscover.app.model.sampleVenues
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppViewModel : ViewModel() {

    private val _isAuthenticated = MutableStateFlow(false)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    private val _savedVenues = MutableStateFlow<List<Venue>>(emptyList())
    val savedVenues: StateFlow<List<Venue>> = _savedVenues.asStateFlow()

    private val _totalSwipes = MutableStateFlow(0)
    val totalSwipes: StateFlow<Int> = _totalSwipes.asStateFlow()

    private val _venueQueue = MutableStateFlow(sampleVenues.toMutableList())
    val venueQueue: StateFlow<MutableList<Venue>> = _venueQueue.asStateFlow()

    private val _discardedVenues = MutableStateFlow<List<Venue>>(emptyList())
    val discardedVenues: StateFlow<List<Venue>> = _discardedVenues.asStateFlow()

    private val _notificationsEnabled = MutableStateFlow(true)
    val notificationsEnabled: StateFlow<Boolean> = _notificationsEnabled.asStateFlow()

    private val _marketingEnabled = MutableStateFlow(false)
    val marketingEnabled: StateFlow<Boolean> = _marketingEnabled.asStateFlow()

    private val _locationEnabled = MutableStateFlow(true)
    val locationEnabled: StateFlow<Boolean> = _locationEnabled.asStateFlow()

    private val _analyticsEnabled = MutableStateFlow(true)
    val analyticsEnabled: StateFlow<Boolean> = _analyticsEnabled.asStateFlow()

    fun signInWithGoogle() {
        _isAuthenticated.value = true
    }

    fun registerWithEmail() {
        _isAuthenticated.value = true
    }

    fun signOut() {
        _isAuthenticated.value = false
    }

    fun toggleDarkTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    fun setDarkTheme(enabled: Boolean) {
        _isDarkTheme.value = enabled
    }

    fun likeVenue(venue: Venue) {
        val current = _savedVenues.value.toMutableList()
        if (!current.any { it.id == venue.id }) {
            current.add(venue)
            _savedVenues.value = current
        }
        removeFromQueue(venue)
        _totalSwipes.value = _totalSwipes.value + 1
    }

    fun nopeVenue(venue: Venue) {
        val discarded = _discardedVenues.value.toMutableList()
        discarded.add(venue)
        _discardedVenues.value = discarded
        removeFromQueue(venue)
        _totalSwipes.value = _totalSwipes.value + 1
    }

    fun rewindLastSwipe() {
        val discarded = _discardedVenues.value.toMutableList()
        if (discarded.isNotEmpty()) {
            val last = discarded.removeLast()
            _discardedVenues.value = discarded
            val queue = _venueQueue.value.toMutableList()
            queue.add(0, last)
            _venueQueue.value = queue
            if (_totalSwipes.value > 0) {
                _totalSwipes.value = _totalSwipes.value - 1
            }
        }
    }

    fun removeFromSaved(venue: Venue) {
        _savedVenues.value = _savedVenues.value.filter { it.id != venue.id }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        _notificationsEnabled.value = enabled
    }

    fun setMarketingEnabled(enabled: Boolean) {
        _marketingEnabled.value = enabled
    }

    fun setLocationEnabled(enabled: Boolean) {
        _locationEnabled.value = enabled
    }

    fun setAnalyticsEnabled(enabled: Boolean) {
        _analyticsEnabled.value = enabled
    }

    private fun removeFromQueue(venue: Venue) {
        val queue = _venueQueue.value.toMutableList()
        queue.removeAll { it.id == venue.id }
        _venueQueue.value = queue
    }

    fun getCategoryCount(): Map<VenueCategory, Int> {
        return _savedVenues.value.groupBy { it.category }.mapValues { it.value.size }
    }
}
