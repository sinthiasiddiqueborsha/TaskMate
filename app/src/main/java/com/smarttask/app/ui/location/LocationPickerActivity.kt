package com.smarttask.app.ui.location

import android.content.Intent
import android.location.Geocoder
import android.os.Bundle
import android.preference.PreferenceManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.smarttask.app.databinding.ActivityLocationPickerBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.osmdroid.config.Configuration
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.Marker
import java.util.Locale

class LocationPickerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLocationPickerBinding

    private var selectedLat: Double = 23.8103
    private var selectedLng: Double = 90.4125
    private var selectedLocationName: String = "Dhaka, Bangladesh"
    private var mapMarker: Marker? = null

    companion object {
        const val EXTRA_LOCATION_NAME = "EXTRA_LOCATION_NAME"
        const val EXTRA_LATITUDE = "EXTRA_LATITUDE"
        const val EXTRA_LONGITUDE = "EXTRA_LONGITUDE"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize OpenStreetMap Configuration & UserAgent (Required by OSM servers)
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this))
        Configuration.getInstance().userAgentValue = packageName

        binding = ActivityLocationPickerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupMapView()
        setupListeners()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupMapView() {
        binding.osmMapView.apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(15.0)
            val startPoint = GeoPoint(selectedLat, selectedLng)
            controller.setCenter(startPoint)
        }

        mapMarker = Marker(binding.osmMapView).apply {
            position = GeoPoint(selectedLat, selectedLng)
            title = "Task Location"
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        }
        binding.osmMapView.overlays.add(mapMarker)

        // Map Click Listener
        val mapEventsOverlay = MapEventsOverlay(object : MapEventsReceiver {
            override fun singleTapConfirmedHelper(p: GeoPoint): Boolean {
                updateSelectedLocation(p.latitude, p.longitude)
                return true
            }

            override fun longPressHelper(p: GeoPoint): Boolean {
                updateSelectedLocation(p.latitude, p.longitude)
                return true
            }
        })
        binding.osmMapView.overlays.add(0, mapEventsOverlay)

        updateAddressPreview()
    }

    private fun updateSelectedLocation(lat: Double, lng: Double) {
        selectedLat = lat
        selectedLng = lng
        val geoPoint = GeoPoint(lat, lng)
        mapMarker?.position = geoPoint
        binding.osmMapView.controller.animateTo(geoPoint)
        binding.osmMapView.invalidate()

        reverseGeocode(lat, lng)
    }

    private fun reverseGeocode(lat: Double, lng: Double) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val geocoder = Geocoder(this@LocationPickerActivity, Locale.getDefault())
                @Suppress("DEPRECATION")
                val addresses = geocoder.getFromLocation(lat, lng, 1)
                val addressName = addresses?.firstOrNull()?.let {
                    val feature = it.featureName ?: ""
                    val locality = it.locality ?: it.subAdminArea ?: ""
                    "$feature $locality".trim().ifEmpty { "Selected Location" }
                } ?: "Location (${String.format(Locale.getDefault(), "%.4f, %.4f", lat, lng)})"

                withContext(Dispatchers.Main) {
                    selectedLocationName = addressName
                    updateAddressPreview()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    selectedLocationName = "Location (${String.format(Locale.getDefault(), "%.4f, %.4f", lat, lng)})"
                    updateAddressPreview()
                }
            }
        }
    }

    private fun updateAddressPreview() {
        binding.tvSelectedAddress.text = "📍 $selectedLocationName\nCoordinates: ($selectedLat, $selectedLng)"
    }

    private fun setupListeners() {
        binding.btnSearchLocation.setOnClickListener {
            val query = binding.etSearchLocation.text?.toString() ?: ""
            if (query.isNotBlank()) {
                searchLocation(query)
            }
        }

        binding.btnConfirmLocation.setOnClickListener {
            val resultIntent = Intent().apply {
                putExtra(EXTRA_LOCATION_NAME, selectedLocationName)
                putExtra(EXTRA_LATITUDE, selectedLat)
                putExtra(EXTRA_LONGITUDE, selectedLng)
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }

    private fun searchLocation(query: String) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val geocoder = Geocoder(this@LocationPickerActivity, Locale.getDefault())
                @Suppress("DEPRECATION")
                val addresses = geocoder.getFromLocationName(query, 1)
                val first = addresses?.firstOrNull()
                if (first != null) {
                    withContext(Dispatchers.Main) {
                        updateSelectedLocation(first.latitude, first.longitude)
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@LocationPickerActivity, "Location not found", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@LocationPickerActivity, "Search error: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        binding.osmMapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        binding.osmMapView.onPause()
    }
}
