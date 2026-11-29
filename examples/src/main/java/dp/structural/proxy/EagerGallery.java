package dp.structural.proxy;

import java.util.List;

/**
 * BEFORE: the gallery creates real images up front.
 *
 * Opening the page loads every photo, even though the user may scroll past
 * most of them.
 */
public class EagerGallery {

    private final List<Image> images;

    public EagerGallery(String... fileNames) {
        this.images = java.util.Arrays.stream(fileNames).<Image>map(RealImage::new).toList();
    }

    public String show(int index) {
        return images.get(index).display();
    }
}
