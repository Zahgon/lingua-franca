package org.lflang.diagram.synthesis.util;

// import org.eclipse.swt.graphics.ImageData;
// import org.eclipse.swt.graphics.ImageLoader;
import com.google.inject.Inject;
import de.cau.cs.kieler.klighd.krendering.KContainerRendering;
import de.cau.cs.kieler.klighd.krendering.ViewSynthesisShared;
import de.cau.cs.kieler.klighd.krendering.extensions.KContainerRenderingExtensions;
import de.cau.cs.kieler.klighd.krendering.extensions.KRenderingExtensions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.lflang.AttributeUtils;
import org.lflang.diagram.synthesis.AbstractSynthesisExtensions;
import org.lflang.lf.ReactorDecl;
import org.lflang.util.FileUtil;

/**
 * Utility class to handle icons for reactors in Lingua Franca diagrams.
 *
 * @author Alexander Schulz-Rosengarten
 * @ingroup Diagram
 */
@ViewSynthesisShared
public class ReactorIcons extends AbstractSynthesisExtensions {

    @Inject
    @Extension
    private KRenderingExtensions _kRenderingExtensions;

    @Inject
    @Extension
    private KContainerRenderingExtensions _kContainerRenderingExtensions;

    //    private static final ImageLoader LOADER = new ImageLoader();
    // Image cache during synthesis
    //    private final HashMap<java.net.URI, ImageData> cache = new HashMap<>();
    // Error message
    private String error = null;

    public void handleIcon(KContainerRendering rendering, ReactorDecl reactor, boolean collapsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    //    private ImageData loadImage(final java.net.URI uri) {
    //        try {
    //            if (cache.containsKey(uri)) {
    //                return cache.get(uri);
    //            }
    //            synchronized (LOADER) {
    //                InputStream inStream = null;
    //                try {
    //                    inStream = uri.toURL().openStream();
    //                    ImageData[] data = LOADER.load(inStream);
    //                    if (data != null && data.length > 0) {
    //                        ImageData img = data[0];
    //                        cache.put(uri, img);
    //                        return img;
    //                    } else {
    //                        error = "Could not load icon image.";
    //                        return null;
    //                    }
    //                } finally {
    //                    if (inStream != null) {
    //                        inStream.close();
    //                    }
    //                }
    //            }
    //        } catch (Exception ex) {
    //            ex.printStackTrace();
    //            error = "Could not load icon image.";
    //            return null;
    //        }
    //    }
}
