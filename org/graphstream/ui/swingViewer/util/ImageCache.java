// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImageCache.java

package org.graphstream.ui.swingViewer.util;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;

// Referenced classes of package org.graphstream.ui.swingViewer.util:
//            DefaultCamera

public class ImageCache
{

    public ImageCache()
    {
        BufferedImage img = new BufferedImage(16, 16, 1);
        Graphics2D g2 = img.createGraphics();
        g2.setColor(Color.RED);
        g2.drawRect(0, 0, img.getWidth() - 1, img.getHeight() - 1);
        g2.drawLine(0, 0, img.getWidth() - 1, img.getHeight() - 1);
        g2.drawLine(0, img.getHeight() - 1, img.getWidth() - 1, 0);
        dummy = img;
    }

    public static ImageCache defaultImageCache()
    {
        if(defaultImageCache == null)
            defaultImageCache = new ImageCache();
        return defaultImageCache;
    }

    public Image getImage(String fileNameOrUrl)
    {
        return getImage(fileNameOrUrl, false);
    }

    public Image getImage(String fileNameOrUrl, boolean forceTryReload)
    {
        Image ii = (Image)imageCache.get(fileNameOrUrl);
        if(ii == dummy && !forceTryReload)
            return null;
        if(ii == null)
        {
            URL url = org/graphstream/ui/swingViewer/util/ImageCache.getClassLoader().getResource(fileNameOrUrl);
            if(url != null)
                try
                {
                    ii = ImageIO.read(url);
                    imageCache.put(fileNameOrUrl, ii);
                }
                catch(IOException e)
                {
                    e.printStackTrace();
                }
            else
                try
                {
                    url = new URL(fileNameOrUrl);
                    ii = ImageIO.read(url);
                    imageCache.put(fileNameOrUrl, ii);
                }
                catch(Exception e)
                {
                    try
                    {
                        ii = ImageIO.read(new File(fileNameOrUrl));
                        imageCache.put(fileNameOrUrl, ii);
                    }
                    catch(IOException ee)
                    {
                        imageCache.put(fileNameOrUrl, dummy);
                        logger.log(Level.WARNING, String.format("Cannot read image '%s'.", new Object[] {
                            fileNameOrUrl
                        }), e);
                    }
                }
        }
        return ii;
    }

    public Image getDummyImage()
    {
        return dummy;
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/swingViewer/util/DefaultCamera.getSimpleName());
    protected final Map imageCache = new TreeMap();
    protected final Image dummy;
    protected static ImageCache defaultImageCache;

}
