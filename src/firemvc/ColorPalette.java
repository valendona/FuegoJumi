package firemvc;

public class ColorPalette {

    public static int[] generatePalette(int size) {
        int[] pal = new int[size];

        int s1 = 16;
        int s2 = 32;
        int s3 = 32;
        int s4 = size - (s1 + s2 + s3);

        int idx = 0;
        for (int i = 0; i < s1 && idx < size; i++, idx++) {
            float t = (s1 == 1) ? 1f : (float)i / (s1 - 1);
            int r = (int)(0 + t * (255 - 0));
            int g = 0;
            int b = 0;
            pal[idx] = rgba(r,g,b,255);
        }

        for (int i = 0; i < s2 && idx < size; i++, idx++) {
            float t = (s2 == 1) ? 1f : (float)i / (s2 - 1);
            // first half: red -> orange (255,165,0), second half: orange -> yellow (255,255,0)
            float tt = t * 2f;
            int r = 255;
            int g;
            int b;
            if (tt <= 1f) {
                g = (int)(0 + tt * 165);
                b = 0;
            } else {
                float u = (tt - 1f);
                g = (int)(165 + u * (255 - 165));
                b = 0;
            }
            pal[idx] = rgba(r,g,b,255);
        }
        for (int i = 0; i < s3 && idx < size; i++, idx++) {
            float t = (s3 == 1) ? 1f : (float)i / (s3 - 1);
            int r = 255;
            int g = 255;
            int b = (int)(0 + t * (255 - 0));
            pal[idx] = rgba(r,g,b,255);
        }
        for (int i = 0; i < s4 && idx < size; i++, idx++) {
            float t = (s4 == 1) ? 1f : (float)i / (s4 - 1);
            int v = (int)(230 + t * (25)); // 230..255
            pal[idx] = rgba(v,v,v,255);
        }

        for (; idx < size; idx++) pal[idx] = rgba(255,255,255,255);

        return pal;
    }

    private static int rgba(int r, int g, int b, int a) {
        r = clamp(r,0,255);
        g = clamp(g,0,255);
        b = clamp(b,0,255);
        a = clamp(a,0,255);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int clamp(int v, int lo, int hi) {
        if (v < lo) return lo;
        if (v > hi) return hi;
        return v;
    }
}

