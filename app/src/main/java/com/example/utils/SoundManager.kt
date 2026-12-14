package com.example.utils

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.sin

object SoundManager {
    var isSoundEnabled: Boolean = true

    fun playCorrect() {
        if (!isSoundEnabled) return
        playTones(listOf(523.25 to 100, 659.25 to 150)) // C5 (100ms) then E5 (150ms)
    }

    fun playLevelUp() {
        if (!isSoundEnabled) return
        playTones(listOf(
            523.25 to 150,  // C5
            659.25 to 150,  // E5
            783.99 to 150,  // G5
            1046.50 to 300  // C6
        ))
    }

    fun playBadge() {
        if (!isSoundEnabled) return
        playTones(listOf(
            880.00 to 120,  // A5
            987.77 to 120,  // B5
            1174.66 to 250  // D6
        ))
    }

    private fun playTones(tones: List<Pair<Double, Int>>) {
        CoroutineScope(Dispatchers.Default).launch {
            try {
                val sampleRate = 8000
                val totalDurationMs = tones.sumOf { it.second }
                val numSamples = (sampleRate * (totalDurationMs / 1000.0)).toInt()
                val buffer = ShortArray(numSamples)

                var currentSampleOffset = 0
                for ((freq, durationMs) in tones) {
                    val durationSamples = (sampleRate * (durationMs / 1000.0)).toInt()
                    for (i in 0 until durationSamples) {
                        val idx = currentSampleOffset + i
                        if (idx >= buffer.size) break
                        val angle = 2.0 * Math.PI * i * freq / sampleRate
                        
                        // Apply quick attack and decay envelope to prevent sound clicks
                        val envelope = if (i < 100) {
                            i / 100.0
                        } else if (i > durationSamples - 100) {
                            (durationSamples - i) / 100.0
                        } else {
                            1.0
                        }
                        
                        buffer[idx] = (sin(angle) * Short.MAX_VALUE * envelope * 0.5).toInt().toShort()
                    }
                    currentSampleOffset += durationSamples
                }

                val audioTrack = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(buffer.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                audioTrack.write(buffer, 0, buffer.size)
                audioTrack.play()
                
                // Allow tone to play synchronously in Background channel
                Thread.sleep(totalDurationMs.toLong() + 50)
                audioTrack.stop()
                audioTrack.release()
            } catch (e: Exception) {
                Log.e("SoundManager", "Error playing synthesized sound: ${e.message}")
            }
        }
    }
}
