package Engine;

import javafx.scene.image.Image;

import java.io.IOException;
import java.net.URL;

/** טעינת תמונות. בניגוד לבנאי של Image, כישלון תמיד נזרק כחריגה. */
public final class ImageLoader {

    private ImageLoader() {}

    /** טוען מה-resources בגודל המקורי, למשל "/Backgrounds/back.png". */
    public static Image fromResource(String path) throws IOException {
        return load(resourceUrl(path), 0, 0);
    }

    /** טוען מה-resources ומשנה לגודל המבוקש. */
    public static Image fromResource(String path, int width, int height) throws IOException {
        return load(resourceUrl(path), width, height);
    }

    private static String resourceUrl(String path) throws IOException {
        URL url = ImageLoader.class.getResource(path);
        if (url == null) {
            throw new IOException("Resource not found: " + path);
        }
        return url.toExternalForm();
    }

    private static Image load(String url, int width, int height) throws IOException {
        Image image = new Image(url, width, height, false, true);
        if (image.isError()) {
            throw new IOException("Cannot load image: " + url, image.getException());
        }
        return image;
    }
}
