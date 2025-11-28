package firemvc;

import java.awt.*;
import java.util.Random;

public class FireModel {

    private final int width;
    private final int height;
    private final int[] palette;
    private int[] fireBuffer;
    private final Random rand;

    private int cooling = 25;
    private int ignitionIntensity = 80;
    private int convectionShift = 0;

    public FireModel(int width, int height) {
        this.width = width;
        this.height = height;
        this.rand = new Random();
        this.fireBuffer = new int[width * height];
        this.palette = generatePalette();
        ignite(fireBuffer);
    }

    private int[] generatePalette() {
        int[] pal = new int[113];
        int idx = 0;
        for (int i = 0; i < 16; i++) pal[idx++] = new Color(i * 16, 0, 0).getRGB();
        for (int i = 0; i < 32; i++) pal[idx++] = new Color(255, i * 8, 0).getRGB();
        for (int i = 0; i < 32; i++) pal[idx++] = new Color(255, 255, i * 8).getRGB();
        for (int i = 0; i < 32; i++) pal[idx++] = new Color(255, 255, 255).getRGB();
        return pal;
    }

    public void updateFire() {
        int[] newBuffer = new int[fireBuffer.length];

        for (int y = 1; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int srcY = y;
                int srcX = x + convectionShift;
                if (srcX < 0) srcX = 0;
                else if (srcX >= width) srcX = width - 1;

                int src = srcY * width + srcX;
                int dst = (y - 1) * width + x;

                int decay = rand.nextInt(cooling) + 1;
                int value = fireBuffer[src] - decay;
                if (value < 0) value = 0;

                int sum = value;
                int count = 1;

                if (x > 0) {
                    int left = src - 1;
                    if (left >= 0) {
                        sum += fireBuffer[left];
                        count++;
                    }
                }
                if (x < width - 1) {
                    int right = src + 1;
                    if (right < fireBuffer.length) {
                        sum += fireBuffer[right];
                        count++;
                    }
                }
                if (y < height - 1) {
                    int neighborIndex = src + width;
                    if (neighborIndex < fireBuffer.length) {
                        sum += fireBuffer[neighborIndex];
                        count++;
                    }
                }

                newBuffer[dst] = sum / count;
            }
        }

        ignite(newBuffer);
        fireBuffer = newBuffer;
    }

    public void ignite(int[] buffer) {
        int baseY = height - 1;
        for (int x = 0; x < width; x++) {
            int idx = baseY * width + x;
            if (rand.nextInt(100) < ignitionIntensity) {
                buffer[idx] = palette.length - 1 - rand.nextInt(5);
            } else {
                buffer[idx] = rand.nextInt(30);
            }
        }
    }

    public void render(Graphics g) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int val = fireBuffer[y * width + x];
                if (val >= palette.length) val = palette.length - 1;
                g.setColor(new Color(palette[val]));
                g.fillRect(x, y, 1, 1);
            }
        }
    }

    public void setCooling(int cooling) {
        this.cooling = Math.max(1, Math.min(50, cooling));
    }

    public void setIgnitionIntensity(int ignitionIntensity) {
        this.ignitionIntensity = Math.min(100, Math.max(0, ignitionIntensity));
    }

    public void setConvectionShift(int convectionShift) {
        this.convectionShift = Math.min(3, Math.max(-3, convectionShift));
    }

    public int getCooling() { return cooling; }
    public int getIgnitionIntensity() { return ignitionIntensity; }
    public int getConvectionShift() { return convectionShift; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
