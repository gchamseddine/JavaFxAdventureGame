package launcherfx;

import mvc.Model;

public class ModeSelectorModel implements Model {
    public enum ResolutionPreset {
        FULLSCREEN("Fullscreen", 0, 0, true),
        HD_1280_720("1280 x 720", 1280, 720, false),
        SD_1024_576("1024 x 576", 1024, 576, false);

        private final String label;
        private final int width;
        private final int height;
        private final boolean maximized;

        ResolutionPreset(String label, int width, int height, boolean maximized) {
            this.label = label;
            this.width = width;
            this.height = height;
            this.maximized = maximized;
        }

        public String getLabel() { return label; }
        public int getWidth() { return width; }
        public int getHeight() { return height; }
        public boolean isMaximized() { return maximized; }

        @Override
        public String toString() { return label; }
    }

    private ResolutionPreset resolutionPreset = ResolutionPreset.FULLSCREEN;

    @Override
    public void run() {
        // Rien a executer : ce modele sert juste de support MVC.
    }

    public ResolutionPreset getResolutionPreset() {
        return resolutionPreset;
    }

    public void setResolutionPreset(ResolutionPreset resolutionPreset) {
        if (resolutionPreset != null) {
            this.resolutionPreset = resolutionPreset;
        }
    }
}

