package com.example.ads

import android.app.Activity
import android.content.Context
import android.os.SystemClock
import android.util.Log
import com.example.BuildConfig
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicBoolean

object AdMobManager {
    private const val TAG = "AdMobManager"
    private const val INTERSTITIAL_COOLDOWN_MS = 120_000L
    private const val DEFAULT_BANNER_UNIT_ID = "ca-app-pub-7000367900559989/2397300604"
    private const val DEFAULT_INTERSTITIAL_UNIT_ID = "ca-app-pub-7000367900559989/4180834765"
    private val AD_UNIT_ID_PATTERN = Regex("^ca-app-pub-\\d{16}/\\d{10}$")

    private val isMobileAdsInitialized = AtomicBoolean(false)
    private val isInterstitialLoading = AtomicBoolean(false)

    private var interstitialAd: InterstitialAd? = null
    private var lastInterstitialShownElapsedMs: Long = 0L

    private val _canRequestAds = MutableStateFlow(false)
    val canRequestAds: StateFlow<Boolean> = _canRequestAds.asStateFlow()

    val bannerAdUnitId: String
        get() = BuildConfig.ADMOB_BANNER_AD_UNIT_ID.trim().takeIf {
            AD_UNIT_ID_PATTERN.matches(it)
        } ?: DEFAULT_BANNER_UNIT_ID

    val interstitialAdUnitId: String
        get() = BuildConfig.ADMOB_INTERSTITIAL_AD_UNIT_ID.trim().takeIf {
            AD_UNIT_ID_PATTERN.matches(it)
        } ?: DEFAULT_INTERSTITIAL_UNIT_ID

    fun initializeWithConsent(activity: Activity, scope: CoroutineScope) {
        if (activity.isFinishing || activity.isDestroyed) return

        if (_canRequestAds.value) {
            preloadInterstitial(activity.applicationContext)
            return
        }

        try {
            val consentInfo = UserMessagingPlatform.getConsentInformation(activity)
            val params = ConsentRequestParameters.Builder().build()

            consentInfo.requestConsentInfoUpdate(
                activity,
                params,
                {
                    if (activity.isFinishing || activity.isDestroyed) return@requestConsentInfoUpdate
                    UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) { formError ->
                        if (formError != null) {
                            Log.w(TAG, "UMP consent form error: ${formError.message}")
                        }
                        if (consentInfo.canRequestAds()) {
                            onConsentReady(activity.applicationContext, scope)
                        }
                    }
                },
                { requestError ->
                    Log.w(TAG, "UMP consent update failed: ${requestError.message}")
                    if (consentInfo.canRequestAds()) {
                        onConsentReady(activity.applicationContext, scope)
                    }
                }
            )

            if (consentInfo.canRequestAds()) {
                onConsentReady(activity.applicationContext, scope)
            }
        } catch (t: Throwable) {
            Log.w(TAG, "UMP initialization skipped: ${t.message}")
        }
    }

    private fun onConsentReady(appContext: Context, scope: CoroutineScope) {
        _canRequestAds.value = true
        if (!isMobileAdsInitialized.getAndSet(true)) {
            scope.launch(Dispatchers.IO) {
                try {
                    MobileAds.initialize(appContext) {
                        scope.launch(Dispatchers.Main) {
                            preloadInterstitial(appContext)
                        }
                    }
                } catch (t: Throwable) {
                    Log.w(TAG, "MobileAds initialization failed: ${t.message}")
                }
            }
        }
    }

    fun preloadInterstitial(context: Context) {
        if (!_canRequestAds.value) return
        if (interstitialAd != null || !isInterstitialLoading.compareAndSet(false, true)) return

        val adUnitId = interstitialAdUnitId
        if (adUnitId.isBlank()) {
            isInterstitialLoading.set(false)
            return
        }

        InterstitialAd.load(
            context.applicationContext,
            adUnitId,
            AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    isInterstitialLoading.set(false)
                    interstitialAd = ad
                }

                override fun onAdFailedToLoad(loadError: LoadAdError) {
                    isInterstitialLoading.set(false)
                    interstitialAd = null
                    Log.w(TAG, "Interstitial failed to load: ${loadError.message}")
                }
            }
        )
    }

    fun showInterstitialIfReady(activity: Activity, onContinue: () -> Unit) {
        if (activity.isFinishing || activity.isDestroyed) {
            onContinue()
            return
        }

        val now = SystemClock.elapsedRealtime()
        val cooldownElapsed = lastInterstitialShownElapsedMs == 0L ||
            (now - lastInterstitialShownElapsedMs) >= INTERSTITIAL_COOLDOWN_MS

        val ad = interstitialAd
        if (!_canRequestAds.value || !cooldownElapsed || ad == null) {
            preloadInterstitial(activity.applicationContext)
            onContinue()
            return
        }

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdShowedFullScreenContent() {
                lastInterstitialShownElapsedMs = SystemClock.elapsedRealtime()
            }

            override fun onAdDismissedFullScreenContent() {
                interstitialAd = null
                preloadInterstitial(activity.applicationContext)
                onContinue()
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                interstitialAd = null
                preloadInterstitial(activity.applicationContext)
                onContinue()
            }
        }
        ad.show(activity)
    }
}
