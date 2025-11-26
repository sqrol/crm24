package ui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;
import java.io.InputStream;
import java.util.Arrays;

public class Fonts {

    private static final Logger LOGGER = LoggerFactory.getLogger(Fonts.class);

    public static Font montserratRegular(float size) {
        try {
            InputStream is = Fonts.class.getResourceAsStream("/fonts/Montserrat-Regular.ttf");

            Font font = Font.createFont(Font.TRUETYPE_FONT, is);
            return font.deriveFont(size);
        } catch (Exception e) {
            LOGGER.warn("Error while loading font: {}", Thread.currentThread().getStackTrace()[1].getMethodName());
            LOGGER.warn(Arrays.toString(e.getStackTrace()));
            e.printStackTrace();
            return new Font("SansSerif", Font.PLAIN, (int) size);
        }
    }

    public static Font montserratBold(float size) {
        try {
            InputStream is = Fonts.class.getResourceAsStream("/fonts/Montserrat-Bold.ttf");

            Font font = Font.createFont(Font.TRUETYPE_FONT, is);
            return font.deriveFont(size);
        } catch (Exception e) {
            LOGGER.warn("Error while loading font : {}", Thread.currentThread().getStackTrace()[1].getMethodName());
            LOGGER.warn(Arrays.toString(e.getStackTrace()));
            e.printStackTrace();
            return new Font("SansSerif", Font.PLAIN, (int) size);
        }
    }

    public static Font montserratSemiBold(float size) {
        try {
            InputStream is = Fonts.class.getResourceAsStream("/fonts/Montserrat-Semibold.ttf");
            Font font = Font.createFont(Font.TRUETYPE_FONT, is);
            return  font.deriveFont(size);
        } catch (Exception e) {
            LOGGER.warn("Error while loading font : {}", Thread.currentThread().getStackTrace()[1].getMethodName());
            LOGGER.warn(Arrays.toString(e.getStackTrace()));
            e.printStackTrace();
            return new Font("SansSerif", Font.PLAIN, (int) size);
        }
    }

    public static Font montserratItalic(float size) {
        try {
            InputStream is = Fonts.class.getResourceAsStream("/fonts/Montserrat-Italic.ttf");
            Font font = Font.createFont(Font.TRUETYPE_FONT, is);
            return  font.deriveFont(size);
        } catch (Exception e) {
            LOGGER.warn("Error while loading font : {}", Thread.currentThread().getStackTrace()[1].getMethodName());
            LOGGER.warn(Arrays.toString(e.getStackTrace()));
            e.printStackTrace();
            return new Font("SansSerif", Font.PLAIN, (int) size);
        }
    }

    public static Font montserratThin(float size) {
        try {
            InputStream is = Fonts.class.getResourceAsStream("/fonts/Montserrat-Thin.ttf");
            Font font = Font.createFont(Font.TRUETYPE_FONT, is);
            return  font.deriveFont(size);
        } catch (Exception e) {
            LOGGER.warn("Error while loading font : {}", Thread.currentThread().getStackTrace()[1].getMethodName());
            LOGGER.warn(Arrays.toString(e.getStackTrace()));
            e.printStackTrace();
            return new Font("SansSerif", Font.PLAIN, (int) size);
        }
    }

    public static Font montserratMedium(float size) {
        try {
            InputStream is = Fonts.class.getResourceAsStream("/fonts/Montserrat-Medium.ttf");
            Font font = Font.createFont(Font.TRUETYPE_FONT, is);
            return  font.deriveFont(size);
        } catch (Exception e) {
            LOGGER.warn("Error while loading font : {}", Thread.currentThread().getStackTrace()[1].getMethodName());
            LOGGER.warn(Arrays.toString(e.getStackTrace()));
            e.printStackTrace();
            return new Font("SansSerif", Font.PLAIN, (int) size);
        }
    }
}
