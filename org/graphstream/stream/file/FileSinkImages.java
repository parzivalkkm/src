// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkImages.java

package org.graphstream.stream.file;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.*;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import org.graphstream.graph.Graph;
import org.graphstream.stream.*;
import org.graphstream.stream.thread.ThreadProxyPipe;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.layout.*;
import org.graphstream.ui.swingViewer.GraphRenderer;
import org.graphstream.ui.view.Camera;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceDGS, FileSink

public class FileSinkImages
    implements FileSink
{
    protected class OutputRunner extends Thread
    {

        public void run()
        {
            while(outputRunnerAlive && outputPolicy == OutputPolicy.ON_RUNNER) 
            {
                outputRunnerProxy.pump();
                if(hasBegan)
                    outputNewImage();
                try
                {
                    Thread.sleep(outputRunnerDelay);
                }
                catch(InterruptedException e)
                {
                    outputRunnerAlive = false;
                }
            }
        }

        final FileSinkImages this$0;

        public OutputRunner()
        {
            this$0 = FileSinkImages.this;
            super();
            setDaemon(true);
        }
    }

    protected class InnerLayoutRunner extends LayoutRunner
    {

        public void run()
        {
            int stepAfterStabilization = 0;
            do
            {
                pumpPipe.pump();
                layout.compute();
                if(layout.getStabilization() > layout.getStabilizationLimit())
                    stepAfterStabilization++;
                else
                    stepAfterStabilization = 0;
                nap(80L);
                if(stepAfterStabilization > layoutStepAfterStabilization)
                    loop = false;
            } while(loop);
        }

        final FileSinkImages this$0;

        public InnerLayoutRunner()
        {
            this$0 = FileSinkImages.this;
            super(gg, layout, true, true);
            layoutPipeIn = newLayoutPipe();
            layoutPipeIn.addAttributeSink(gg);
        }
    }

    public static final class Option extends Enum
    {

        public static Option[] values()
        {
            return (Option[])$VALUES.clone();
        }

        public static Option valueOf(String name)
        {
            return (Option)Enum.valueOf(org/graphstream/stream/file/FileSinkImages$Option, name);
        }

        public static final Option IMAGE_PREFIX;
        public static final Option IMAGE_TYPE;
        public static final Option IMAGE_RESOLUTION;
        public static final Option OUTPUT_POLICY;
        public static final Option LOGO;
        public static final Option STYLESHEET;
        public static final Option QUALITY;
        String fullopts;
        char shortopts;
        String description;
        boolean optional;
        boolean valuable;
        String defaultValue;
        private static final Option $VALUES[];

        static 
        {
            IMAGE_PREFIX = new Option("IMAGE_PREFIX", 0, "image-prefix", 'p', "prefix of outputted images", true, true, "image_");
            IMAGE_TYPE = new Option("IMAGE_TYPE", 1, "image-type", 't', (new StringBuilder()).append("image type. one of ").append(Arrays.toString(OutputType.values())).toString(), true, true, "PNG");
            IMAGE_RESOLUTION = new Option("IMAGE_RESOLUTION", 2, "image-resolution", 'r', (new StringBuilder()).append("defines images resolution. \"width x height\" or one of ").append(Arrays.toString(Resolutions.values())).toString(), true, true, "HD720");
            OUTPUT_POLICY = new Option("OUTPUT_POLICY", 3, "output-policy", 'e', (new StringBuilder()).append("defines when images are outputted. one of ").append(Arrays.toString(OutputPolicy.values())).toString(), true, true, "ByStepOutput");
            LOGO = new Option("LOGO", 4, "logo", 'l', "add a logo to images", true, true, null);
            STYLESHEET = new Option("STYLESHEET", 5, "stylesheet", 's', "defines stylesheet of graph. can be a file or a string.", true, true, null);
            QUALITY = new Option("QUALITY", 6, "quality", 'q', (new StringBuilder()).append("defines quality of rendering. one of ").append(Arrays.toString(Quality.values())).toString(), true, true, "HIGH");
            $VALUES = (new Option[] {
                IMAGE_PREFIX, IMAGE_TYPE, IMAGE_RESOLUTION, OUTPUT_POLICY, LOGO, STYLESHEET, QUALITY
            });
        }

        private Option(String s, int i, String fullopts, char shortopts, String description, boolean optional, boolean valuable, 
                String defaultValue)
        {
            super(s, i);
            this.fullopts = fullopts;
            this.shortopts = shortopts;
            this.description = description;
            this.optional = optional;
            this.valuable = valuable;
            this.defaultValue = defaultValue;
        }
    }

    public static final class Quality extends Enum
    {

        public static Quality[] values()
        {
            return (Quality[])$VALUES.clone();
        }

        public static Quality valueOf(String name)
        {
            return (Quality)Enum.valueOf(org/graphstream/stream/file/FileSinkImages$Quality, name);
        }

        public static final Quality LOW;
        public static final Quality MEDIUM;
        public static final Quality HIGH;
        private static final Quality $VALUES[];

        static 
        {
            LOW = new Quality("LOW", 0);
            MEDIUM = new Quality("MEDIUM", 1);
            HIGH = new Quality("HIGH", 2);
            $VALUES = (new Quality[] {
                LOW, MEDIUM, HIGH
            });
        }

        private Quality(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class RendererType extends Enum
    {

        public static RendererType[] values()
        {
            return (RendererType[])$VALUES.clone();
        }

        public static RendererType valueOf(String name)
        {
            return (RendererType)Enum.valueOf(org/graphstream/stream/file/FileSinkImages$RendererType, name);
        }

        public static final RendererType BASIC;
        public static final RendererType SCALA;
        final String classname;
        private static final RendererType $VALUES[];

        static 
        {
            BASIC = new RendererType("BASIC", 0, "org.graphstream.ui.swingViewer.basicRenderer.SwingBasicGraphRenderer");
            SCALA = new RendererType("SCALA", 1, "org.graphstream.ui.j2dviewer.J2DGraphRenderer");
            $VALUES = (new RendererType[] {
                BASIC, SCALA
            });
        }

        private RendererType(String s, int i, String cn)
        {
            super(s, i);
            classname = cn;
        }
    }

    protected static class AddLogoRenderer
        implements PostRenderer
    {

        public void render(Graphics2D g)
        {
            g.drawImage(logo, x, y, null);
        }

        BufferedImage logo;
        int x;
        int y;

        public AddLogoRenderer(String logoFile, int x, int y)
            throws IOException
        {
            File f = new File(logoFile);
            if(f.exists())
                logo = ImageIO.read(f);
            else
                logo = ImageIO.read(ClassLoader.getSystemResource(logoFile));
            this.x = x;
            this.y = y;
        }
    }

    public static interface PostRenderer
    {

        public abstract void render(Graphics2D graphics2d);
    }

    public static final class LayoutPolicy extends Enum
    {

        public static LayoutPolicy[] values()
        {
            return (LayoutPolicy[])$VALUES.clone();
        }

        public static LayoutPolicy valueOf(String name)
        {
            return (LayoutPolicy)Enum.valueOf(org/graphstream/stream/file/FileSinkImages$LayoutPolicy, name);
        }

        public static final LayoutPolicy NO_LAYOUT;
        public static final LayoutPolicy COMPUTED_IN_LAYOUT_RUNNER;
        public static final LayoutPolicy COMPUTED_ONCE_AT_NEW_IMAGE;
        public static final LayoutPolicy COMPUTED_FULLY_AT_NEW_IMAGE;
        private static final LayoutPolicy $VALUES[];

        static 
        {
            NO_LAYOUT = new LayoutPolicy("NO_LAYOUT", 0);
            COMPUTED_IN_LAYOUT_RUNNER = new LayoutPolicy("COMPUTED_IN_LAYOUT_RUNNER", 1);
            COMPUTED_ONCE_AT_NEW_IMAGE = new LayoutPolicy("COMPUTED_ONCE_AT_NEW_IMAGE", 2);
            COMPUTED_FULLY_AT_NEW_IMAGE = new LayoutPolicy("COMPUTED_FULLY_AT_NEW_IMAGE", 3);
            $VALUES = (new LayoutPolicy[] {
                NO_LAYOUT, COMPUTED_IN_LAYOUT_RUNNER, COMPUTED_ONCE_AT_NEW_IMAGE, COMPUTED_FULLY_AT_NEW_IMAGE
            });
        }

        private LayoutPolicy(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class OutputPolicy extends Enum
    {

        public static OutputPolicy[] values()
        {
            return (OutputPolicy[])$VALUES.clone();
        }

        public static OutputPolicy valueOf(String name)
        {
            return (OutputPolicy)Enum.valueOf(org/graphstream/stream/file/FileSinkImages$OutputPolicy, name);
        }

        public static final OutputPolicy BY_EVENT;
        public static final OutputPolicy BY_ELEMENT_EVENT;
        public static final OutputPolicy BY_ATTRIBUTE_EVENT;
        public static final OutputPolicy BY_NODE_EVENT;
        public static final OutputPolicy BY_EDGE_EVENT;
        public static final OutputPolicy BY_GRAPH_EVENT;
        public static final OutputPolicy BY_STEP;
        public static final OutputPolicy BY_NODE_ADDED_REMOVED;
        public static final OutputPolicy BY_EDGE_ADDED_REMOVED;
        public static final OutputPolicy BY_NODE_ATTRIBUTE;
        public static final OutputPolicy BY_EDGE_ATTRIBUTE;
        public static final OutputPolicy BY_GRAPH_ATTRIBUTE;
        public static final OutputPolicy BY_LAYOUT_STEP;
        public static final OutputPolicy BY_NODE_MOVED;
        public static final OutputPolicy ON_RUNNER;
        public static final OutputPolicy NONE;
        private static final OutputPolicy $VALUES[];

        static 
        {
            BY_EVENT = new OutputPolicy("BY_EVENT", 0);
            BY_ELEMENT_EVENT = new OutputPolicy("BY_ELEMENT_EVENT", 1);
            BY_ATTRIBUTE_EVENT = new OutputPolicy("BY_ATTRIBUTE_EVENT", 2);
            BY_NODE_EVENT = new OutputPolicy("BY_NODE_EVENT", 3);
            BY_EDGE_EVENT = new OutputPolicy("BY_EDGE_EVENT", 4);
            BY_GRAPH_EVENT = new OutputPolicy("BY_GRAPH_EVENT", 5);
            BY_STEP = new OutputPolicy("BY_STEP", 6);
            BY_NODE_ADDED_REMOVED = new OutputPolicy("BY_NODE_ADDED_REMOVED", 7);
            BY_EDGE_ADDED_REMOVED = new OutputPolicy("BY_EDGE_ADDED_REMOVED", 8);
            BY_NODE_ATTRIBUTE = new OutputPolicy("BY_NODE_ATTRIBUTE", 9);
            BY_EDGE_ATTRIBUTE = new OutputPolicy("BY_EDGE_ATTRIBUTE", 10);
            BY_GRAPH_ATTRIBUTE = new OutputPolicy("BY_GRAPH_ATTRIBUTE", 11);
            BY_LAYOUT_STEP = new OutputPolicy("BY_LAYOUT_STEP", 12);
            BY_NODE_MOVED = new OutputPolicy("BY_NODE_MOVED", 13);
            ON_RUNNER = new OutputPolicy("ON_RUNNER", 14);
            NONE = new OutputPolicy("NONE", 15);
            $VALUES = (new OutputPolicy[] {
                BY_EVENT, BY_ELEMENT_EVENT, BY_ATTRIBUTE_EVENT, BY_NODE_EVENT, BY_EDGE_EVENT, BY_GRAPH_EVENT, BY_STEP, BY_NODE_ADDED_REMOVED, BY_EDGE_ADDED_REMOVED, BY_NODE_ATTRIBUTE, 
                BY_EDGE_ATTRIBUTE, BY_GRAPH_ATTRIBUTE, BY_LAYOUT_STEP, BY_NODE_MOVED, ON_RUNNER, NONE
            });
        }

        private OutputPolicy(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class OutputType extends Enum
    {

        public static OutputType[] values()
        {
            return (OutputType[])$VALUES.clone();
        }

        public static OutputType valueOf(String name)
        {
            return (OutputType)Enum.valueOf(org/graphstream/stream/file/FileSinkImages$OutputType, name);
        }

        public static final OutputType PNG;
        public static final OutputType JPG;
        public static final OutputType png;
        public static final OutputType jpg;
        final int imageType;
        final String ext;
        private static final OutputType $VALUES[];

        static 
        {
            PNG = new OutputType("PNG", 0, 2, "png");
            JPG = new OutputType("JPG", 1, 1, "jpg");
            png = new OutputType("png", 2, 2, "png");
            jpg = new OutputType("jpg", 3, 1, "jpg");
            $VALUES = (new OutputType[] {
                PNG, JPG, png, jpg
            });
        }

        private OutputType(String s, int i, int imageType, String ext)
        {
            super(s, i);
            this.imageType = imageType;
            this.ext = ext;
        }
    }

    public static class CustomResolution
        implements Resolution
    {

        public int getWidth()
        {
            return width;
        }

        public int getHeight()
        {
            return height;
        }

        public String toString()
        {
            return String.format("%dx%d", new Object[] {
                Integer.valueOf(width), Integer.valueOf(height)
            });
        }

        final int width;
        final int height;

        public CustomResolution(int width, int height)
        {
            this.width = width;
            this.height = height;
        }
    }

    public static final class Resolutions extends Enum
        implements Resolution
    {

        public static Resolutions[] values()
        {
            return (Resolutions[])$VALUES.clone();
        }

        public static Resolutions valueOf(String name)
        {
            return (Resolutions)Enum.valueOf(org/graphstream/stream/file/FileSinkImages$Resolutions, name);
        }

        public int getWidth()
        {
            return width;
        }

        public int getHeight()
        {
            return height;
        }

        public String toString()
        {
            return String.format("%s (%dx%d)", new Object[] {
                name(), Integer.valueOf(width), Integer.valueOf(height)
            });
        }

        public static final Resolutions QVGA;
        public static final Resolutions CGA;
        public static final Resolutions VGA;
        public static final Resolutions NTSC;
        public static final Resolutions PAL;
        public static final Resolutions WVGA_5by3;
        public static final Resolutions SVGA;
        public static final Resolutions WVGA_16by9;
        public static final Resolutions WSVGA;
        public static final Resolutions XGA;
        public static final Resolutions HD720;
        public static final Resolutions WXGA_5by3;
        public static final Resolutions WXGA_8by5;
        public static final Resolutions SXGA;
        public static final Resolutions FWXGA;
        public static final Resolutions SXGAp;
        public static final Resolutions WSXGAp;
        public static final Resolutions UXGA;
        public static final Resolutions HD1080;
        public static final Resolutions WUXGA;
        public static final Resolutions TwoK;
        public static final Resolutions QXGA;
        public static final Resolutions WQXGA;
        public static final Resolutions QSXGA;
        public static final Resolutions UHD_4K;
        public static final Resolutions UHD_8K_16by9;
        public static final Resolutions UHD_8K_17by8;
        public static final Resolutions UHD_8K_1by1;
        final int width;
        final int height;
        private static final Resolutions $VALUES[];

        static 
        {
            QVGA = new Resolutions("QVGA", 0, 320, 240);
            CGA = new Resolutions("CGA", 1, 320, 200);
            VGA = new Resolutions("VGA", 2, 640, 480);
            NTSC = new Resolutions("NTSC", 3, 720, 480);
            PAL = new Resolutions("PAL", 4, 768, 576);
            WVGA_5by3 = new Resolutions("WVGA_5by3", 5, 800, 480);
            SVGA = new Resolutions("SVGA", 6, 800, 600);
            WVGA_16by9 = new Resolutions("WVGA_16by9", 7, 854, 480);
            WSVGA = new Resolutions("WSVGA", 8, 1024, 600);
            XGA = new Resolutions("XGA", 9, 1024, 768);
            HD720 = new Resolutions("HD720", 10, 1280, 720);
            WXGA_5by3 = new Resolutions("WXGA_5by3", 11, 1280, 768);
            WXGA_8by5 = new Resolutions("WXGA_8by5", 12, 1280, 800);
            SXGA = new Resolutions("SXGA", 13, 1280, 1024);
            FWXGA = new Resolutions("FWXGA", 14, 1366, 768);
            SXGAp = new Resolutions("SXGAp", 15, 1400, 1050);
            WSXGAp = new Resolutions("WSXGAp", 16, 1680, 1050);
            UXGA = new Resolutions("UXGA", 17, 1600, 1200);
            HD1080 = new Resolutions("HD1080", 18, 1920, 1080);
            WUXGA = new Resolutions("WUXGA", 19, 1920, 1200);
            TwoK = new Resolutions("TwoK", 20, 2048, 1080);
            QXGA = new Resolutions("QXGA", 21, 2048, 1536);
            WQXGA = new Resolutions("WQXGA", 22, 2560, 1600);
            QSXGA = new Resolutions("QSXGA", 23, 2560, 2048);
            UHD_4K = new Resolutions("UHD_4K", 24, 3840, 2160);
            UHD_8K_16by9 = new Resolutions("UHD_8K_16by9", 25, 7680, 4320);
            UHD_8K_17by8 = new Resolutions("UHD_8K_17by8", 26, 8192, 4320);
            UHD_8K_1by1 = new Resolutions("UHD_8K_1by1", 27, 8192, 8192);
            $VALUES = (new Resolutions[] {
                QVGA, CGA, VGA, NTSC, PAL, WVGA_5by3, SVGA, WVGA_16by9, WSVGA, XGA, 
                HD720, WXGA_5by3, WXGA_8by5, SXGA, FWXGA, SXGAp, WSXGAp, UXGA, HD1080, WUXGA, 
                TwoK, QXGA, WQXGA, QSXGA, UHD_4K, UHD_8K_16by9, UHD_8K_17by8, UHD_8K_1by1
            });
        }

        private Resolutions(String s, int i, int width, int height)
        {
            super(s, i);
            this.width = width;
            this.height = height;
        }
    }

    public static interface Resolution
    {

        public abstract int getWidth();

        public abstract int getHeight();
    }


    public FileSinkImages()
    {
        this(OutputType.PNG, ((Resolution) (Resolutions.HD720)));
    }

    public FileSinkImages(OutputType type, Resolution resolution)
    {
        this("frame_", type, resolution, OutputPolicy.NONE);
    }

    public FileSinkImages(String prefix, OutputType type, Resolution resolution, OutputPolicy outputPolicy)
    {
        layoutStabilizationLimit = 0.9F;
        layoutStepAfterStabilization = 10;
        layoutStepPerFrame = 4;
        layoutStepWithoutFrame = 0;
        outputRunnerDelay = 10L;
        outputRunnerAlive = false;
        clearImageBeforeOutput = false;
        hasBegan = false;
        autofit = true;
        styleSheet = null;
        this.resolution = resolution;
        outputType = type;
        filePrefix = prefix;
        counter = 0;
        gg = new GraphicGraph(prefix);
        postRenderers = new LinkedList();
        layoutPolicy = LayoutPolicy.NO_LAYOUT;
        layout = null;
        optLayout = null;
        layoutPipeIn = null;
        sink = gg;
        setOutputPolicy(outputPolicy);
        setRenderer(RendererType.BASIC);
        initImage();
    }

    public void setQuality(Quality q)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$stream$file$FileSinkImages$Quality[];
            static final int $SwitchMap$org$graphstream$stream$file$FileSinkImages$LayoutPolicy[];
            static final int $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[];

            static 
            {
                $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy = new int[OutputPolicy.values().length];
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_EVENT.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_EDGE_EVENT.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_EDGE_ATTRIBUTE.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_ATTRIBUTE_EVENT.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_GRAPH_EVENT.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_GRAPH_ATTRIBUTE.ordinal()] = 6;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_NODE_EVENT.ordinal()] = 7;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_NODE_ATTRIBUTE.ordinal()] = 8;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_EDGE_ADDED_REMOVED.ordinal()] = 9;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_ELEMENT_EVENT.ordinal()] = 10;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_NODE_ADDED_REMOVED.ordinal()] = 11;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$OutputPolicy[OutputPolicy.BY_STEP.ordinal()] = 12;
                }
                catch(NoSuchFieldError ex) { }
                $SwitchMap$org$graphstream$stream$file$FileSinkImages$LayoutPolicy = new int[LayoutPolicy.values().length];
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$LayoutPolicy[LayoutPolicy.COMPUTED_IN_LAYOUT_RUNNER.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$LayoutPolicy[LayoutPolicy.COMPUTED_ONCE_AT_NEW_IMAGE.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$LayoutPolicy[LayoutPolicy.COMPUTED_FULLY_AT_NEW_IMAGE.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                $SwitchMap$org$graphstream$stream$file$FileSinkImages$Quality = new int[Quality.values().length];
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$Quality[Quality.LOW.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$Quality[Quality.MEDIUM.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$FileSinkImages$Quality[Quality.HIGH.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.Quality[q.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
            if(gg.hasAttribute("ui.quality"))
                gg.removeAttribute("ui.quality");
            if(gg.hasAttribute("ui.antialias"))
                gg.removeAttribute("ui.antialias");
            break;

        case 2: // '\002'
            if(!gg.hasAttribute("ui.quality"))
                gg.addAttribute("ui.quality", new Object[0]);
            if(gg.hasAttribute("ui.antialias"))
                gg.removeAttribute("ui.antialias");
            break;

        case 3: // '\003'
            if(!gg.hasAttribute("ui.quality"))
                gg.addAttribute("ui.quality", new Object[0]);
            if(!gg.hasAttribute("ui.antialias"))
                gg.addAttribute("ui.antialias", new Object[0]);
            break;
        }
    }

    public void setStyleSheet(String styleSheet)
    {
        this.styleSheet = styleSheet;
        gg.addAttribute("ui.stylesheet", new Object[] {
            styleSheet
        });
    }

    public void setResolution(Resolution r)
    {
        if(r != resolution)
        {
            resolution = r;
            initImage();
        }
    }

    public void setResolution(int width, int height)
    {
        if(resolution == null || resolution.getWidth() != width || resolution.getHeight() != height)
        {
            resolution = new CustomResolution(width, height);
            initImage();
        }
    }

    public void setRenderer(RendererType rendererType)
    {
        try
        {
            Class clazz = Class.forName(rendererType.classname);
            GraphRenderer obj = (GraphRenderer)clazz.newInstance();
            if(renderer != null)
                renderer.close();
            renderer = obj;
            renderer.open(gg, null);
        }
        catch(ClassNotFoundException e)
        {
            e.printStackTrace();
        }
        catch(ClassCastException e)
        {
            LOGGER.warning(String.format("not a renderer \"%s\"%n", new Object[] {
                rendererType.classname
            }));
        }
        catch(InstantiationException e)
        {
            e.printStackTrace();
        }
        catch(IllegalAccessException e)
        {
            e.printStackTrace();
        }
    }

    public void setOutputPolicy(OutputPolicy policy)
    {
        outputPolicy = policy;
    }

    public synchronized void setLayoutPolicy(LayoutPolicy policy)
    {
        if(policy != layoutPolicy)
        {
            switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.LayoutPolicy[layoutPolicy.ordinal()])
            {
            case 1: // '\001'
                optLayout.release();
                optLayout = null;
                layoutPipeIn.removeAttributeSink(gg);
                layoutPipeIn = null;
                layout = null;
                break;

            case 2: // '\002'
                gg.removeSink(layout);
                layout.removeAttributeSink(gg);
                layout = null;
                break;
            }
            switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.LayoutPolicy[policy.ordinal()])
            {
            case 1: // '\001'
                layout = Layouts.newLayoutAlgorithm();
                optLayout = new InnerLayoutRunner();
                break;

            case 2: // '\002'
            case 3: // '\003'
                layout = Layouts.newLayoutAlgorithm();
                gg.addSink(layout);
                layout.addAttributeSink(gg);
                break;
            }
            layoutPolicy = policy;
        }
    }

    public void setLayoutStepPerFrame(int spf)
    {
        layoutStepPerFrame = spf;
    }

    public void setLayoutStepAfterStabilization(int sas)
    {
        layoutStepAfterStabilization = sas;
    }

    public void setLayoutStabilizationLimit(double limit)
    {
        if(layout == null)
        {
            throw new NullPointerException("did you enable layout ?");
        } else
        {
            layout.setStabilizationLimit(limit);
            return;
        }
    }

    public void addLogo(String logoFile, int x, int y)
    {
        try
        {
            PostRenderer pr = new AddLogoRenderer(logoFile, x, y);
            postRenderers.add(pr);
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    public synchronized void setOutputRunnerEnabled(boolean on)
    {
        if(!on && outputRunnerAlive)
        {
            outputRunnerAlive = false;
            try
            {
                if(outputRunner != null)
                    outputRunner.join();
            }
            catch(InterruptedException e) { }
            outputRunner = null;
            sink = gg;
            if(outputRunnerProxy != null)
                outputRunnerProxy.pump();
        }
        outputRunnerAlive = on;
        if(outputRunnerAlive)
        {
            if(outputRunnerProxy == null)
            {
                outputRunnerProxy = new ThreadProxyPipe();
                outputRunnerProxy.init(gg);
            }
            sink = outputRunnerProxy;
            outputRunner = new OutputRunner();
            outputRunner.start();
        }
    }

    public void setOutputRunnerDelay(long delay)
    {
        outputRunnerDelay = delay;
    }

    public void stabilizeLayout(double limit)
    {
        if(layout != null)
            for(; layout.getStabilization() < limit; layout.compute());
    }

    public Point3 getViewCenter()
    {
        return renderer.getCamera().getViewCenter();
    }

    public void setViewCenter(double x, double y)
    {
        renderer.getCamera().setViewCenter(x, y, 0.0D);
    }

    public double getViewPercent()
    {
        return renderer.getCamera().getViewPercent();
    }

    public void setViewPercent(double zoom)
    {
        renderer.getCamera().setViewPercent(zoom);
    }

    public void setGraphViewport(double minx, double miny, double maxx, double maxy)
    {
        renderer.getCamera().setGraphViewport(minx, miny, maxx, maxy);
    }

    public void setClearImageBeforeOutputEnabled(boolean on)
    {
        clearImageBeforeOutput = on;
    }

    public void setAutofit(boolean on)
    {
        autofit = on;
    }

    protected void initImage()
    {
        image = new BufferedImage(resolution.getWidth(), resolution.getHeight(), outputType.imageType);
        g2d = image.createGraphics();
    }

    protected void clearGG()
    {
        gg.clear();
        if(styleSheet != null)
            gg.setAttribute("ui.stylesheet", new Object[] {
                styleSheet
            });
        if(layout != null)
            layout.clear();
    }

    public void outputNewImage()
    {
        outputNewImage(String.format("%s%06d.%s", new Object[] {
            filePrefix, Integer.valueOf(counter++), outputType.ext
        }));
    }

    public synchronized void outputNewImage(String filename)
    {
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.LayoutPolicy[layoutPolicy.ordinal()])
        {
        case 1: // '\001'
            layoutPipeIn.pump();
            break;

        case 2: // '\002'
            if(layout != null)
                layout.compute();
            break;

        case 3: // '\003'
            stabilizeLayout(layout.getStabilizationLimit());
            break;
        }
        if(resolution.getWidth() != image.getWidth() || resolution.getHeight() != image.getHeight())
            initImage();
        if(clearImageBeforeOutput)
        {
            for(int x = 0; x < resolution.getWidth(); x++)
            {
                for(int y = 0; y < resolution.getHeight(); y++)
                    image.setRGB(x, y, 0);

            }

        }
        if(gg.getNodeCount() > 0)
        {
            if(autofit)
            {
                gg.computeBounds();
                Point3 lo = gg.getMinPos();
                Point3 hi = gg.getMaxPos();
                renderer.getCamera().setBounds(lo.x, lo.y, lo.z, hi.x, hi.y, hi.z);
            }
            renderer.render(g2d, 0, 0, resolution.getWidth(), resolution.getHeight());
        }
        PostRenderer action;
        for(Iterator i$ = postRenderers.iterator(); i$.hasNext(); action.render(g2d))
            action = (PostRenderer)i$.next();

        image.flush();
        try
        {
            File out = new File(filename);
            if(out.getParent() != null && !out.getParentFile().exists())
                out.getParentFile().mkdirs();
            ImageIO.write(image, outputType.name(), out);
            printProgress();
        }
        catch(IOException e) { }
    }

    protected void printProgress()
    {
        LOGGER.info(String.format("\033[s\033[K%d images written\033[u", new Object[] {
            Integer.valueOf(counter)
        }));
    }

    public void begin(OutputStream stream)
        throws IOException
    {
        throw new IOException("not implemented");
    }

    public void begin(Writer writer)
        throws IOException
    {
        throw new IOException("not implemented");
    }

    public void begin(String prefix)
        throws IOException
    {
        filePrefix = prefix;
        hasBegan = true;
    }

    public void flush()
        throws IOException
    {
    }

    public void end()
        throws IOException
    {
        flush();
        hasBegan = false;
    }

    public void writeAll(Graph g, OutputStream stream)
        throws IOException
    {
        throw new IOException("not implemented");
    }

    public void writeAll(Graph g, Writer writer)
        throws IOException
    {
        throw new IOException("not implemented");
    }

    public synchronized void writeAll(Graph g, String filename)
        throws IOException
    {
        clearGG();
        GraphReplay replay = new GraphReplay(String.format("file_sink_image-write_all-replay-%x", new Object[] {
            Long.valueOf(System.nanoTime())
        }));
        replay.addSink(gg);
        replay.replay(g);
        replay.removeSink(gg);
        outputNewImage(filename);
        clearGG();
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        sink.edgeAttributeAdded(sourceId, timeId, edgeId, attribute, value);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        sink.edgeAttributeChanged(sourceId, timeId, edgeId, attribute, oldValue, newValue);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void edgeAttributeRemoved(String sourceId, long timeId, String edgeId, String attribute)
    {
        sink.edgeAttributeRemoved(sourceId, timeId, edgeId, attribute);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void graphAttributeAdded(String sourceId, long timeId, String attribute, Object value)
    {
        sink.graphAttributeAdded(sourceId, timeId, attribute, value);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        case 2: // '\002'
        case 3: // '\003'
        default:
            break;

        case 1: // '\001'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void graphAttributeChanged(String sourceId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        sink.graphAttributeChanged(sourceId, timeId, attribute, oldValue, newValue);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        case 2: // '\002'
        case 3: // '\003'
        default:
            break;

        case 1: // '\001'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void graphAttributeRemoved(String sourceId, long timeId, String attribute)
    {
        sink.graphAttributeRemoved(sourceId, timeId, attribute);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        case 2: // '\002'
        case 3: // '\003'
        default:
            break;

        case 1: // '\001'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        sink.nodeAttributeAdded(sourceId, timeId, nodeId, attribute, value);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        case 2: // '\002'
        case 3: // '\003'
        case 5: // '\005'
        case 6: // '\006'
        default:
            break;

        case 1: // '\001'
        case 4: // '\004'
        case 7: // '\007'
        case 8: // '\b'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        sink.nodeAttributeChanged(sourceId, timeId, nodeId, attribute, oldValue, newValue);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        case 2: // '\002'
        case 3: // '\003'
        case 5: // '\005'
        case 6: // '\006'
        default:
            break;

        case 1: // '\001'
        case 4: // '\004'
        case 7: // '\007'
        case 8: // '\b'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void nodeAttributeRemoved(String sourceId, long timeId, String nodeId, String attribute)
    {
        sink.nodeAttributeRemoved(sourceId, timeId, nodeId, attribute);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        case 2: // '\002'
        case 3: // '\003'
        case 5: // '\005'
        case 6: // '\006'
        default:
            break;

        case 1: // '\001'
        case 4: // '\004'
        case 7: // '\007'
        case 8: // '\b'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void edgeAdded(String sourceId, long timeId, String edgeId, String fromNodeId, String toNodeId, boolean directed)
    {
        sink.edgeAdded(sourceId, timeId, edgeId, fromNodeId, toNodeId, directed);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        default:
            break;

        case 1: // '\001'
        case 2: // '\002'
        case 9: // '\t'
        case 10: // '\n'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void edgeRemoved(String sourceId, long timeId, String edgeId)
    {
        sink.edgeRemoved(sourceId, timeId, edgeId);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        default:
            break;

        case 1: // '\001'
        case 2: // '\002'
        case 9: // '\t'
        case 10: // '\n'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void graphCleared(String sourceId, long timeId)
    {
        sink.graphCleared(sourceId, timeId);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        default:
            break;

        case 1: // '\001'
        case 5: // '\005'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void nodeAdded(String sourceId, long timeId, String nodeId)
    {
        sink.nodeAdded(sourceId, timeId, nodeId);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
        case 7: // '\007'
        case 10: // '\n'
        case 11: // '\013'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void nodeRemoved(String sourceId, long timeId, String nodeId)
    {
        sink.nodeRemoved(sourceId, timeId, nodeId);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
        case 7: // '\007'
        case 10: // '\n'
        case 11: // '\013'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public void stepBegins(String sourceId, long timeId, double step)
    {
        sink.stepBegins(sourceId, timeId, step);
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSinkImages.OutputPolicy[outputPolicy.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
        case 12: // '\f'
            if(hasBegan)
                outputNewImage();
            break;
        }
    }

    public static void usage()
    {
        LOGGER.info(String.format("usage: java %s [options] fichier.dgs%n", new Object[] {
            org/graphstream/stream/file/FileSinkImages.getName()
        }));
        LOGGER.info(String.format("where options in:%n", new Object[0]));
        Option arr$[] = Option.values();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Option option = arr$[i$];
            LOGGER.info(String.format("%n --%s%s , -%s %s%n%s%n", new Object[] {
                option.fullopts, option.valuable ? "=..." : "", Character.valueOf(option.shortopts), option.valuable ? "..." : "", option.description
            }));
        }

    }

    public static transient void main(String args[])
        throws IOException
    {
        HashMap options = new HashMap();
        LinkedList others = new LinkedList();
        Option arr$[] = Option.values();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Option option = arr$[i$];
            if(option.defaultValue != null)
                options.put(option, option.defaultValue);
        }

        if(args != null && args.length > 0)
        {
            Pattern valueGetter = Pattern.compile("^--\\w[\\w-]*\\w?(?:=(?:\"([^\"]*)\"|([^\\s]*)))$");
            for(int i = 0; i < args.length; i++)
                if(args[i].matches("^--\\w[\\w-]*\\w?(=(\"[^\"]*\"|[^\\s]*))?$"))
                {
                    boolean found = false;
                    Option arr$[] = Option.values();
                    int len$ = arr$.length;
                    int i$ = 0;
                    do
                    {
                        if(i$ >= len$)
                            break;
                        Option option = arr$[i$];
                        if(args[i].startsWith((new StringBuilder()).append("--").append(option.fullopts).append("=").toString()))
                        {
                            Matcher m = valueGetter.matcher(args[i]);
                            if(m.matches())
                                options.put(option, m.group(1) != null ? ((Object) (m.group(1))) : ((Object) (m.group(2))));
                            found = true;
                            break;
                        }
                        i$++;
                    } while(true);
                    if(!found)
                    {
                        LOGGER.severe(String.format("unknown option: %s%n", new Object[] {
                            args[i].substring(0, args[i].indexOf('='))
                        }));
                        System.exit(1);
                    }
                } else
                if(args[i].matches("^-\\w$"))
                {
                    boolean found = false;
                    Option arr$[] = Option.values();
                    int len$ = arr$.length;
                    int i$ = 0;
                    do
                    {
                        if(i$ >= len$)
                            break;
                        Option option = arr$[i$];
                        if(args[i].equals((new StringBuilder()).append("-").append(option.shortopts).toString()))
                        {
                            options.put(option, args[++i]);
                            break;
                        }
                        i$++;
                    } while(true);
                    if(!found)
                    {
                        LOGGER.severe(String.format("unknown option: %s%n", new Object[] {
                            args[i]
                        }));
                        System.exit(1);
                    }
                } else
                {
                    others.addLast(args[i]);
                }

        } else
        {
            usage();
            System.exit(0);
        }
        LinkedList errors = new LinkedList();
        if(others.size() == 0)
            errors.add("dgs file name missing.");
        OutputType outputType = null;
        OutputPolicy outputPolicy = null;
        Resolution resolution = null;
        Quality quality = null;
        String imagePrefix = (String)options.get(Option.IMAGE_PREFIX);
        try
        {
            outputType = OutputType.valueOf((String)options.get(Option.IMAGE_TYPE));
        }
        catch(IllegalArgumentException e)
        {
            errors.add((new StringBuilder()).append("bad image type: ").append((String)options.get(Option.IMAGE_TYPE)).toString());
        }
        try
        {
            outputPolicy = OutputPolicy.valueOf((String)options.get(Option.OUTPUT_POLICY));
        }
        catch(IllegalArgumentException e)
        {
            errors.add((new StringBuilder()).append("bad output policy: ").append((String)options.get(Option.OUTPUT_POLICY)).toString());
        }
        try
        {
            quality = Quality.valueOf((String)options.get(Option.QUALITY));
        }
        catch(IllegalArgumentException e)
        {
            errors.add((new StringBuilder()).append("bad quality: ").append((String)options.get(Option.QUALITY)).toString());
        }
        String logo = (String)options.get(Option.LOGO);
        String stylesheet = (String)options.get(Option.STYLESHEET);
        try
        {
            resolution = Resolutions.valueOf((String)options.get(Option.IMAGE_RESOLUTION));
        }
        catch(IllegalArgumentException e)
        {
            Pattern p = Pattern.compile("^\\s*(\\d+)\\s*x\\s*(\\d+)\\s*$");
            Matcher m = p.matcher((CharSequence)options.get(Option.IMAGE_RESOLUTION));
            if(m.matches())
                resolution = new CustomResolution(Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2)));
            else
                errors.add((new StringBuilder()).append("bad resolution: ").append((String)options.get(Option.IMAGE_RESOLUTION)).toString());
        }
        File test;
        if(stylesheet != null && stylesheet.length() < 1024)
        {
            test = new File(stylesheet);
            if(test.exists())
            {
                FileReader in = new FileReader(test);
                char buffer[] = new char[128];
                String content;
                int c;
                for(content = ""; in.ready(); content = (new StringBuilder()).append(content).append(new String(buffer, 0, c)).toString())
                    c = in.read(buffer, 0, 128);

                stylesheet = content;
                in.close();
            }
        }
        test = new File((String)others.peek());
        if(!test.exists())
            errors.add(String.format("file \"%s\" does not exist", new Object[] {
                others.peek()
            }));
        if(errors.size() > 0)
        {
            LOGGER.info(String.format("error:%n", new Object[0]));
            String error;
            for(Iterator i$ = errors.iterator(); i$.hasNext(); LOGGER.info(String.format("- %s%n", new Object[] {
    error
})))
                error = (String)i$.next();

            System.exit(1);
        }
        FileSourceDGS dgs = new FileSourceDGS();
        FileSinkImages fsi = new FileSinkImages(imagePrefix, outputType, resolution, outputPolicy);
        dgs.addSink(fsi);
        if(logo != null)
            fsi.addLogo(logo, 0, 0);
        fsi.setQuality(quality);
        if(stylesheet != null)
            fsi.setStyleSheet(stylesheet);
        boolean next = true;
        dgs.begin((String)others.get(0));
        for(; next; next = dgs.nextStep());
        dgs.end();
    }

    private static final Logger LOGGER = Logger.getLogger(org/graphstream/stream/file/FileSinkImages.getName());
    protected Resolution resolution;
    protected OutputType outputType;
    protected GraphRenderer renderer;
    protected String filePrefix;
    protected BufferedImage image;
    protected Graphics2D g2d;
    protected final GraphicGraph gg;
    protected Sink sink;
    protected int counter;
    protected OutputPolicy outputPolicy;
    protected LinkedList postRenderers;
    protected LayoutPolicy layoutPolicy;
    protected LayoutRunner optLayout;
    protected ProxyPipe layoutPipeIn;
    protected Layout layout;
    protected float layoutStabilizationLimit;
    protected int layoutStepAfterStabilization;
    protected int layoutStepPerFrame;
    protected int layoutStepWithoutFrame;
    protected long outputRunnerDelay;
    protected boolean outputRunnerAlive;
    protected OutputRunner outputRunner;
    protected ThreadProxyPipe outputRunnerProxy;
    protected boolean clearImageBeforeOutput;
    protected boolean hasBegan;
    protected boolean autofit;
    protected String styleSheet;

}
