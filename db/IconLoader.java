package Hospital.Management.System;

import javax.swing.*;
import java.awt.*;

/**
 * Utility to safely load icons. Returns a placeholder if the resource is missing.
 */
public class IconLoader {

    /**
     * Loads an icon from the classpath resource. If not found, returns
     * a simple colored placeholder icon with the first letter of the filename.
     */
    public static ImageIcon loadIcon(String resourcePath, int width, int height) {
        try {
            java.net.URL url = IconLoader.class.getClassLoader().getResource(resourcePath);
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image scaled = icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT);
                return new ImageIcon(scaled);
            }
        } catch (Exception e) {
            // fall through to placeholder
        }
        return createPlaceholder(width, height, resourcePath);
    }

    private static ImageIcon createPlaceholder(int w, int h, String name) {
        // Create a simple gray placeholder image
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setColor(new Color(200, 200, 200));
        g2.fillRect(0, 0, w, h);
        g2.setColor(new Color(150, 150, 150));
        g2.drawRect(0, 0, w - 1, h - 1);
        g2.setColor(new Color(100, 100, 100));
        g2.setFont(new Font("SansSerif", Font.BOLD, Math.min(w, h) / 3));
        String label = name.contains("/") ? name.substring(name.lastIndexOf("/") + 1) : name;
        label = label.replaceAll("\\.[^.]+$", ""); // remove extension
        if (label.length() > 3) label = label.substring(0, 3).toUpperCase();
        FontMetrics fm = g2.getFontMetrics();
        int textX = (w - fm.stringWidth(label)) / 2;
        int textY = (h + fm.getAscent()) / 2 - 2;
        g2.drawString(label, textX, textY);
        g2.dispose();
        return new ImageIcon(img);
    }
}
