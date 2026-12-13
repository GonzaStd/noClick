package io.gonzastd.noclick.noclick.screens.options;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

public final class AudioSettings {
    private static final String PREFERENCES_NAME = "audio";
    private static final String MUSIC_VOLUME_KEY = "music_volume";
    private static final String SOUND_VOLUME_KEY = "sound_volume";
    private static final float DEFAULT_MUSIC_VOLUME = 0.4f;
    private static final float DEFAULT_SOUND_VOLUME = 0.8f;

    private AudioSettings() {}

    private static Preferences getPreferences() {
        return Gdx.app.getPreferences(PREFERENCES_NAME);
    }

    public static float getMusicVolume() {
        return getPreferences().getFloat(MUSIC_VOLUME_KEY, DEFAULT_MUSIC_VOLUME);
    }

    public static float getSoundVolume() {
        return getPreferences().getFloat(SOUND_VOLUME_KEY, DEFAULT_SOUND_VOLUME);
    }

    public static void setMusicVolume(float volume) {
        getPreferences().putFloat(MUSIC_VOLUME_KEY, clamp(volume)).flush();
    }

    public static void setSoundVolume(float volume) {
        getPreferences().putFloat(SOUND_VOLUME_KEY, clamp(volume)).flush();
    }

    private static float clamp(float volume) {
        return Math.clamp(volume, 0f, 1f);
    }
}
