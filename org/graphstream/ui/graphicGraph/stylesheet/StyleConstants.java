// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleConstants.java

package org.graphstream.ui.graphicGraph.stylesheet;

import java.awt.Color;
import java.io.IOException;
import java.net.URL;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Referenced classes of package org.graphstream.ui.graphicGraph.stylesheet:
//            Value

public class StyleConstants
{
    public static final class JComponents extends Enum
    {

        public static JComponents[] values()
        {
            return (JComponents[])$VALUES.clone();
        }

        public static JComponents valueOf(String name)
        {
            return (JComponents)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$JComponents, name);
        }

        public static final JComponents BUTTON;
        public static final JComponents TEXT_FIELD;
        public static final JComponents PANEL;
        private static final JComponents $VALUES[];

        static 
        {
            BUTTON = new JComponents("BUTTON", 0);
            TEXT_FIELD = new JComponents("TEXT_FIELD", 1);
            PANEL = new JComponents("PANEL", 2);
            $VALUES = (new JComponents[] {
                BUTTON, TEXT_FIELD, PANEL
            });
        }

        private JComponents(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class ArrowShape extends Enum
    {

        public static ArrowShape[] values()
        {
            return (ArrowShape[])$VALUES.clone();
        }

        public static ArrowShape valueOf(String name)
        {
            return (ArrowShape)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$ArrowShape, name);
        }

        public static final ArrowShape NONE;
        public static final ArrowShape ARROW;
        public static final ArrowShape CIRCLE;
        public static final ArrowShape DIAMOND;
        public static final ArrowShape IMAGE;
        private static final ArrowShape $VALUES[];

        static 
        {
            NONE = new ArrowShape("NONE", 0);
            ARROW = new ArrowShape("ARROW", 1);
            CIRCLE = new ArrowShape("CIRCLE", 2);
            DIAMOND = new ArrowShape("DIAMOND", 3);
            IMAGE = new ArrowShape("IMAGE", 4);
            $VALUES = (new ArrowShape[] {
                NONE, ARROW, CIRCLE, DIAMOND, IMAGE
            });
        }

        private ArrowShape(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class SpriteOrientation extends Enum
    {

        public static SpriteOrientation[] values()
        {
            return (SpriteOrientation[])$VALUES.clone();
        }

        public static SpriteOrientation valueOf(String name)
        {
            return (SpriteOrientation)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$SpriteOrientation, name);
        }

        public static final SpriteOrientation NONE;
        public static final SpriteOrientation FROM;
        public static final SpriteOrientation NODE0;
        public static final SpriteOrientation TO;
        public static final SpriteOrientation NODE1;
        public static final SpriteOrientation PROJECTION;
        private static final SpriteOrientation $VALUES[];

        static 
        {
            NONE = new SpriteOrientation("NONE", 0);
            FROM = new SpriteOrientation("FROM", 1);
            NODE0 = new SpriteOrientation("NODE0", 2);
            TO = new SpriteOrientation("TO", 3);
            NODE1 = new SpriteOrientation("NODE1", 4);
            PROJECTION = new SpriteOrientation("PROJECTION", 5);
            $VALUES = (new SpriteOrientation[] {
                NONE, FROM, NODE0, TO, NODE1, PROJECTION
            });
        }

        private SpriteOrientation(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class Shape extends Enum
    {

        public static Shape[] values()
        {
            return (Shape[])$VALUES.clone();
        }

        public static Shape valueOf(String name)
        {
            return (Shape)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$Shape, name);
        }

        public static final Shape CIRCLE;
        public static final Shape BOX;
        public static final Shape ROUNDED_BOX;
        public static final Shape DIAMOND;
        public static final Shape POLYGON;
        public static final Shape TRIANGLE;
        public static final Shape CROSS;
        public static final Shape FREEPLANE;
        public static final Shape TEXT_BOX;
        public static final Shape TEXT_ROUNDED_BOX;
        public static final Shape TEXT_PARAGRAPH;
        public static final Shape TEXT_CIRCLE;
        public static final Shape TEXT_DIAMOND;
        public static final Shape JCOMPONENT;
        public static final Shape PIE_CHART;
        public static final Shape FLOW;
        public static final Shape ARROW;
        public static final Shape IMAGES;
        public static final Shape LINE;
        public static final Shape ANGLE;
        public static final Shape CUBIC_CURVE;
        public static final Shape POLYLINE;
        public static final Shape POLYLINE_SCALED;
        public static final Shape SQUARELINE;
        public static final Shape LSQUARELINE;
        public static final Shape HSQUARELINE;
        public static final Shape VSQUARELINE;
        public static final Shape BLOB;
        public ShapeKind kind;
        private static final Shape $VALUES[];

        static 
        {
            CIRCLE = new Shape("CIRCLE", 0, ShapeKind.ELLIPSOID);
            BOX = new Shape("BOX", 1, ShapeKind.RECTANGULAR);
            ROUNDED_BOX = new Shape("ROUNDED_BOX", 2, ShapeKind.RECTANGULAR);
            DIAMOND = new Shape("DIAMOND", 3, ShapeKind.RECTANGULAR);
            POLYGON = new Shape("POLYGON", 4, ShapeKind.RECTANGULAR);
            TRIANGLE = new Shape("TRIANGLE", 5, ShapeKind.RECTANGULAR);
            CROSS = new Shape("CROSS", 6, ShapeKind.RECTANGULAR);
            FREEPLANE = new Shape("FREEPLANE", 7, ShapeKind.RECTANGULAR);
            TEXT_BOX = new Shape("TEXT_BOX", 8, ShapeKind.RECTANGULAR);
            TEXT_ROUNDED_BOX = new Shape("TEXT_ROUNDED_BOX", 9, ShapeKind.RECTANGULAR);
            TEXT_PARAGRAPH = new Shape("TEXT_PARAGRAPH", 10, ShapeKind.RECTANGULAR);
            TEXT_CIRCLE = new Shape("TEXT_CIRCLE", 11, ShapeKind.ELLIPSOID);
            TEXT_DIAMOND = new Shape("TEXT_DIAMOND", 12, ShapeKind.RECTANGULAR);
            JCOMPONENT = new Shape("JCOMPONENT", 13, ShapeKind.RECTANGULAR);
            PIE_CHART = new Shape("PIE_CHART", 14, ShapeKind.ELLIPSOID);
            FLOW = new Shape("FLOW", 15, ShapeKind.LINEAR);
            ARROW = new Shape("ARROW", 16, ShapeKind.RECTANGULAR);
            IMAGES = new Shape("IMAGES", 17, ShapeKind.RECTANGULAR);
            LINE = new Shape("LINE", 18, ShapeKind.LINEAR);
            ANGLE = new Shape("ANGLE", 19, ShapeKind.LINEAR);
            CUBIC_CURVE = new Shape("CUBIC_CURVE", 20, ShapeKind.CURVE);
            POLYLINE = new Shape("POLYLINE", 21, ShapeKind.LINEAR);
            POLYLINE_SCALED = new Shape("POLYLINE_SCALED", 22, ShapeKind.LINEAR);
            SQUARELINE = new Shape("SQUARELINE", 23, ShapeKind.LINEAR);
            LSQUARELINE = new Shape("LSQUARELINE", 24, ShapeKind.LINEAR);
            HSQUARELINE = new Shape("HSQUARELINE", 25, ShapeKind.LINEAR);
            VSQUARELINE = new Shape("VSQUARELINE", 26, ShapeKind.LINEAR);
            BLOB = new Shape("BLOB", 27, ShapeKind.CURVE);
            $VALUES = (new Shape[] {
                CIRCLE, BOX, ROUNDED_BOX, DIAMOND, POLYGON, TRIANGLE, CROSS, FREEPLANE, TEXT_BOX, TEXT_ROUNDED_BOX, 
                TEXT_PARAGRAPH, TEXT_CIRCLE, TEXT_DIAMOND, JCOMPONENT, PIE_CHART, FLOW, ARROW, IMAGES, LINE, ANGLE, 
                CUBIC_CURVE, POLYLINE, POLYLINE_SCALED, SQUARELINE, LSQUARELINE, HSQUARELINE, VSQUARELINE, BLOB
            });
        }

        private Shape(String s, int i, ShapeKind kind)
        {
            super(s, i);
            this.kind = kind;
        }
    }

    public static final class ShapeKind extends Enum
    {

        public static ShapeKind[] values()
        {
            return (ShapeKind[])$VALUES.clone();
        }

        public static ShapeKind valueOf(String name)
        {
            return (ShapeKind)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$ShapeKind, name);
        }

        public static final ShapeKind ELLIPSOID;
        public static final ShapeKind RECTANGULAR;
        public static final ShapeKind LINEAR;
        public static final ShapeKind CURVE;
        private static final ShapeKind $VALUES[];

        static 
        {
            ELLIPSOID = new ShapeKind("ELLIPSOID", 0);
            RECTANGULAR = new ShapeKind("RECTANGULAR", 1);
            LINEAR = new ShapeKind("LINEAR", 2);
            CURVE = new ShapeKind("CURVE", 3);
            $VALUES = (new ShapeKind[] {
                ELLIPSOID, RECTANGULAR, LINEAR, CURVE
            });
        }

        private ShapeKind(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class TextBackgroundMode extends Enum
    {

        public static TextBackgroundMode[] values()
        {
            return (TextBackgroundMode[])$VALUES.clone();
        }

        public static TextBackgroundMode valueOf(String name)
        {
            return (TextBackgroundMode)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$TextBackgroundMode, name);
        }

        public static final TextBackgroundMode NONE;
        public static final TextBackgroundMode PLAIN;
        public static final TextBackgroundMode ROUNDEDBOX;
        private static final TextBackgroundMode $VALUES[];

        static 
        {
            NONE = new TextBackgroundMode("NONE", 0);
            PLAIN = new TextBackgroundMode("PLAIN", 1);
            ROUNDEDBOX = new TextBackgroundMode("ROUNDEDBOX", 2);
            $VALUES = (new TextBackgroundMode[] {
                NONE, PLAIN, ROUNDEDBOX
            });
        }

        private TextBackgroundMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class TextAlignment extends Enum
    {

        public static TextAlignment[] values()
        {
            return (TextAlignment[])$VALUES.clone();
        }

        public static TextAlignment valueOf(String name)
        {
            return (TextAlignment)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$TextAlignment, name);
        }

        public static final TextAlignment CENTER;
        public static final TextAlignment LEFT;
        public static final TextAlignment RIGHT;
        public static final TextAlignment AT_LEFT;
        public static final TextAlignment AT_RIGHT;
        public static final TextAlignment UNDER;
        public static final TextAlignment ABOVE;
        public static final TextAlignment JUSTIFY;
        public static final TextAlignment ALONG;
        private static final TextAlignment $VALUES[];

        static 
        {
            CENTER = new TextAlignment("CENTER", 0);
            LEFT = new TextAlignment("LEFT", 1);
            RIGHT = new TextAlignment("RIGHT", 2);
            AT_LEFT = new TextAlignment("AT_LEFT", 3);
            AT_RIGHT = new TextAlignment("AT_RIGHT", 4);
            UNDER = new TextAlignment("UNDER", 5);
            ABOVE = new TextAlignment("ABOVE", 6);
            JUSTIFY = new TextAlignment("JUSTIFY", 7);
            ALONG = new TextAlignment("ALONG", 8);
            $VALUES = (new TextAlignment[] {
                CENTER, LEFT, RIGHT, AT_LEFT, AT_RIGHT, UNDER, ABOVE, JUSTIFY, ALONG
            });
        }

        private TextAlignment(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class SizeMode extends Enum
    {

        public static SizeMode[] values()
        {
            return (SizeMode[])$VALUES.clone();
        }

        public static SizeMode valueOf(String name)
        {
            return (SizeMode)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$SizeMode, name);
        }

        public static final SizeMode NORMAL;
        public static final SizeMode FIT;
        public static final SizeMode DYN_SIZE;
        private static final SizeMode $VALUES[];

        static 
        {
            NORMAL = new SizeMode("NORMAL", 0);
            FIT = new SizeMode("FIT", 1);
            DYN_SIZE = new SizeMode("DYN_SIZE", 2);
            $VALUES = (new SizeMode[] {
                NORMAL, FIT, DYN_SIZE
            });
        }

        private SizeMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class IconMode extends Enum
    {

        public static IconMode[] values()
        {
            return (IconMode[])$VALUES.clone();
        }

        public static IconMode valueOf(String name)
        {
            return (IconMode)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$IconMode, name);
        }

        public static final IconMode NONE;
        public static final IconMode AT_LEFT;
        public static final IconMode AT_RIGHT;
        public static final IconMode UNDER;
        public static final IconMode ABOVE;
        private static final IconMode $VALUES[];

        static 
        {
            NONE = new IconMode("NONE", 0);
            AT_LEFT = new IconMode("AT_LEFT", 1);
            AT_RIGHT = new IconMode("AT_RIGHT", 2);
            UNDER = new IconMode("UNDER", 3);
            ABOVE = new IconMode("ABOVE", 4);
            $VALUES = (new IconMode[] {
                NONE, AT_LEFT, AT_RIGHT, UNDER, ABOVE
            });
        }

        private IconMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class TextStyle extends Enum
    {

        public static TextStyle[] values()
        {
            return (TextStyle[])$VALUES.clone();
        }

        public static TextStyle valueOf(String name)
        {
            return (TextStyle)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$TextStyle, name);
        }

        public static final TextStyle NORMAL;
        public static final TextStyle ITALIC;
        public static final TextStyle BOLD;
        public static final TextStyle BOLD_ITALIC;
        private static final TextStyle $VALUES[];

        static 
        {
            NORMAL = new TextStyle("NORMAL", 0);
            ITALIC = new TextStyle("ITALIC", 1);
            BOLD = new TextStyle("BOLD", 2);
            BOLD_ITALIC = new TextStyle("BOLD_ITALIC", 3);
            $VALUES = (new TextStyle[] {
                NORMAL, ITALIC, BOLD, BOLD_ITALIC
            });
        }

        private TextStyle(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class TextVisibilityMode extends Enum
    {

        public static TextVisibilityMode[] values()
        {
            return (TextVisibilityMode[])$VALUES.clone();
        }

        public static TextVisibilityMode valueOf(String name)
        {
            return (TextVisibilityMode)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$TextVisibilityMode, name);
        }

        public static final TextVisibilityMode NORMAL;
        public static final TextVisibilityMode HIDDEN;
        public static final TextVisibilityMode AT_ZOOM;
        public static final TextVisibilityMode UNDER_ZOOM;
        public static final TextVisibilityMode OVER_ZOOM;
        public static final TextVisibilityMode ZOOM_RANGE;
        public static final TextVisibilityMode ZOOMS;
        private static final TextVisibilityMode $VALUES[];

        static 
        {
            NORMAL = new TextVisibilityMode("NORMAL", 0);
            HIDDEN = new TextVisibilityMode("HIDDEN", 1);
            AT_ZOOM = new TextVisibilityMode("AT_ZOOM", 2);
            UNDER_ZOOM = new TextVisibilityMode("UNDER_ZOOM", 3);
            OVER_ZOOM = new TextVisibilityMode("OVER_ZOOM", 4);
            ZOOM_RANGE = new TextVisibilityMode("ZOOM_RANGE", 5);
            ZOOMS = new TextVisibilityMode("ZOOMS", 6);
            $VALUES = (new TextVisibilityMode[] {
                NORMAL, HIDDEN, AT_ZOOM, UNDER_ZOOM, OVER_ZOOM, ZOOM_RANGE, ZOOMS
            });
        }

        private TextVisibilityMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class TextMode extends Enum
    {

        public static TextMode[] values()
        {
            return (TextMode[])$VALUES.clone();
        }

        public static TextMode valueOf(String name)
        {
            return (TextMode)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$TextMode, name);
        }

        public static final TextMode NORMAL;
        public static final TextMode TRUNCATED;
        public static final TextMode HIDDEN;
        private static final TextMode $VALUES[];

        static 
        {
            NORMAL = new TextMode("NORMAL", 0);
            TRUNCATED = new TextMode("TRUNCATED", 1);
            HIDDEN = new TextMode("HIDDEN", 2);
            $VALUES = (new TextMode[] {
                NORMAL, TRUNCATED, HIDDEN
            });
        }

        private TextMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class VisibilityMode extends Enum
    {

        public static VisibilityMode[] values()
        {
            return (VisibilityMode[])$VALUES.clone();
        }

        public static VisibilityMode valueOf(String name)
        {
            return (VisibilityMode)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$VisibilityMode, name);
        }

        public static final VisibilityMode NORMAL;
        public static final VisibilityMode HIDDEN;
        public static final VisibilityMode AT_ZOOM;
        public static final VisibilityMode UNDER_ZOOM;
        public static final VisibilityMode OVER_ZOOM;
        public static final VisibilityMode ZOOM_RANGE;
        public static final VisibilityMode ZOOMS;
        private static final VisibilityMode $VALUES[];

        static 
        {
            NORMAL = new VisibilityMode("NORMAL", 0);
            HIDDEN = new VisibilityMode("HIDDEN", 1);
            AT_ZOOM = new VisibilityMode("AT_ZOOM", 2);
            UNDER_ZOOM = new VisibilityMode("UNDER_ZOOM", 3);
            OVER_ZOOM = new VisibilityMode("OVER_ZOOM", 4);
            ZOOM_RANGE = new VisibilityMode("ZOOM_RANGE", 5);
            ZOOMS = new VisibilityMode("ZOOMS", 6);
            $VALUES = (new VisibilityMode[] {
                NORMAL, HIDDEN, AT_ZOOM, UNDER_ZOOM, OVER_ZOOM, ZOOM_RANGE, ZOOMS
            });
        }

        private VisibilityMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class ShadowMode extends Enum
    {

        public static ShadowMode[] values()
        {
            return (ShadowMode[])$VALUES.clone();
        }

        public static ShadowMode valueOf(String name)
        {
            return (ShadowMode)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$ShadowMode, name);
        }

        public static final ShadowMode NONE;
        public static final ShadowMode PLAIN;
        public static final ShadowMode GRADIENT_RADIAL;
        public static final ShadowMode GRADIENT_HORIZONTAL;
        public static final ShadowMode GRADIENT_VERTICAL;
        public static final ShadowMode GRADIENT_DIAGONAL1;
        public static final ShadowMode GRADIENT_DIAGONAL2;
        private static final ShadowMode $VALUES[];

        static 
        {
            NONE = new ShadowMode("NONE", 0);
            PLAIN = new ShadowMode("PLAIN", 1);
            GRADIENT_RADIAL = new ShadowMode("GRADIENT_RADIAL", 2);
            GRADIENT_HORIZONTAL = new ShadowMode("GRADIENT_HORIZONTAL", 3);
            GRADIENT_VERTICAL = new ShadowMode("GRADIENT_VERTICAL", 4);
            GRADIENT_DIAGONAL1 = new ShadowMode("GRADIENT_DIAGONAL1", 5);
            GRADIENT_DIAGONAL2 = new ShadowMode("GRADIENT_DIAGONAL2", 6);
            $VALUES = (new ShadowMode[] {
                NONE, PLAIN, GRADIENT_RADIAL, GRADIENT_HORIZONTAL, GRADIENT_VERTICAL, GRADIENT_DIAGONAL1, GRADIENT_DIAGONAL2
            });
        }

        private ShadowMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class StrokeMode extends Enum
    {

        public static StrokeMode[] values()
        {
            return (StrokeMode[])$VALUES.clone();
        }

        public static StrokeMode valueOf(String name)
        {
            return (StrokeMode)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$StrokeMode, name);
        }

        public static final StrokeMode NONE;
        public static final StrokeMode PLAIN;
        public static final StrokeMode DASHES;
        public static final StrokeMode DOTS;
        public static final StrokeMode DOUBLE;
        private static final StrokeMode $VALUES[];

        static 
        {
            NONE = new StrokeMode("NONE", 0);
            PLAIN = new StrokeMode("PLAIN", 1);
            DASHES = new StrokeMode("DASHES", 2);
            DOTS = new StrokeMode("DOTS", 3);
            DOUBLE = new StrokeMode("DOUBLE", 4);
            $VALUES = (new StrokeMode[] {
                NONE, PLAIN, DASHES, DOTS, DOUBLE
            });
        }

        private StrokeMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class FillMode extends Enum
    {

        public static FillMode[] values()
        {
            return (FillMode[])$VALUES.clone();
        }

        public static FillMode valueOf(String name)
        {
            return (FillMode)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$FillMode, name);
        }

        public static final FillMode NONE;
        public static final FillMode PLAIN;
        public static final FillMode DYN_PLAIN;
        public static final FillMode GRADIENT_RADIAL;
        public static final FillMode GRADIENT_HORIZONTAL;
        public static final FillMode GRADIENT_VERTICAL;
        public static final FillMode GRADIENT_DIAGONAL1;
        public static final FillMode GRADIENT_DIAGONAL2;
        public static final FillMode IMAGE_TILED;
        public static final FillMode IMAGE_SCALED;
        public static final FillMode IMAGE_SCALED_RATIO_MAX;
        public static final FillMode IMAGE_SCALED_RATIO_MIN;
        private static final FillMode $VALUES[];

        static 
        {
            NONE = new FillMode("NONE", 0);
            PLAIN = new FillMode("PLAIN", 1);
            DYN_PLAIN = new FillMode("DYN_PLAIN", 2);
            GRADIENT_RADIAL = new FillMode("GRADIENT_RADIAL", 3);
            GRADIENT_HORIZONTAL = new FillMode("GRADIENT_HORIZONTAL", 4);
            GRADIENT_VERTICAL = new FillMode("GRADIENT_VERTICAL", 5);
            GRADIENT_DIAGONAL1 = new FillMode("GRADIENT_DIAGONAL1", 6);
            GRADIENT_DIAGONAL2 = new FillMode("GRADIENT_DIAGONAL2", 7);
            IMAGE_TILED = new FillMode("IMAGE_TILED", 8);
            IMAGE_SCALED = new FillMode("IMAGE_SCALED", 9);
            IMAGE_SCALED_RATIO_MAX = new FillMode("IMAGE_SCALED_RATIO_MAX", 10);
            IMAGE_SCALED_RATIO_MIN = new FillMode("IMAGE_SCALED_RATIO_MIN", 11);
            $VALUES = (new FillMode[] {
                NONE, PLAIN, DYN_PLAIN, GRADIENT_RADIAL, GRADIENT_HORIZONTAL, GRADIENT_VERTICAL, GRADIENT_DIAGONAL1, GRADIENT_DIAGONAL2, IMAGE_TILED, IMAGE_SCALED, 
                IMAGE_SCALED_RATIO_MAX, IMAGE_SCALED_RATIO_MIN
            });
        }

        private FillMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class Units extends Enum
    {

        public static Units[] values()
        {
            return (Units[])$VALUES.clone();
        }

        public static Units valueOf(String name)
        {
            return (Units)Enum.valueOf(org/graphstream/ui/graphicGraph/stylesheet/StyleConstants$Units, name);
        }

        public static final Units PX;
        public static final Units GU;
        public static final Units PERCENTS;
        private static final Units $VALUES[];

        static 
        {
            PX = new Units("PX", 0);
            GU = new Units("GU", 1);
            PERCENTS = new Units("PERCENTS", 2);
            $VALUES = (new Units[] {
                PX, GU, PERCENTS
            });
        }

        private Units(String s, int i)
        {
            super(s, i);
        }
    }


    public StyleConstants()
    {
    }

    public static Color convertColor(Object anyValue)
    {
        if(anyValue == null)
            return null;
        if(anyValue instanceof Color)
            return (Color)anyValue;
        if(anyValue instanceof String)
        {
            Color c = null;
            String value = (String)anyValue;
            if(value.startsWith("#"))
            {
                Matcher m = sharpColor1.matcher(value);
                if(m.matches())
                    if(value.length() == 7)
                        try
                        {
                            c = Color.decode(value);
                            return c;
                        }
                        catch(NumberFormatException e)
                        {
                            c = null;
                        }
                    else
                    if(value.length() == 9)
                    {
                        int r = Integer.parseInt(m.group(1), 16);
                        int g = Integer.parseInt(m.group(2), 16);
                        int b = Integer.parseInt(m.group(3), 16);
                        int a = Integer.parseInt(m.group(4), 16);
                        return new Color(r, g, b, a);
                    }
                m = sharpColor2.matcher(value);
                if(m.matches() && value.length() >= 4)
                {
                    int r = Integer.parseInt(m.group(1), 16) * 16;
                    int g = Integer.parseInt(m.group(2), 16) * 16;
                    int b = Integer.parseInt(m.group(3), 16) * 16;
                    int a = 255;
                    if(value.length() == 5)
                        a = Integer.parseInt(m.group(4), 16) * 16;
                    return new Color(r, g, b, a);
                }
            } else
            if(value.startsWith("rgb"))
            {
                Matcher m = cssColorA.matcher(value);
                if(m.matches())
                {
                    int r = Integer.parseInt(m.group(1));
                    int g = Integer.parseInt(m.group(2));
                    int b = Integer.parseInt(m.group(3));
                    int a = Integer.parseInt(m.group(4));
                    return new Color(r, g, b, a);
                }
                m = cssColor.matcher(value);
                if(m.matches())
                {
                    int r = Integer.parseInt(m.group(1));
                    int g = Integer.parseInt(m.group(2));
                    int b = Integer.parseInt(m.group(3));
                    return new Color(r, g, b);
                }
            } else
            if(value.startsWith("0x") || value.startsWith("0X"))
            {
                Matcher m = hexaColor.matcher(value);
                if(m.matches())
                    if(value.length() == 8)
                        try
                        {
                            return Color.decode(value);
                        }
                        catch(NumberFormatException e)
                        {
                            c = null;
                        }
                    else
                    if(value.length() == 10)
                    {
                        String r = m.group(1);
                        String g = m.group(2);
                        String b = m.group(3);
                        String a = m.group(4);
                        return new Color(Integer.parseInt(r, 16), Integer.parseInt(g, 16), Integer.parseInt(b, 16), Integer.parseInt(a, 16));
                    }
            } else
            if(value.startsWith("java.awt.Color["))
            {
                Matcher m = awtColor.matcher(value);
                if(m.matches())
                {
                    int r = Integer.parseInt(m.group(1));
                    int g = Integer.parseInt(m.group(2));
                    int b = Integer.parseInt(m.group(3));
                    return new Color(r, g, b);
                }
            }
            return (Color)colorMap.get(value.toLowerCase());
        } else
        {
            return null;
        }
    }

    public static String convertLabel(Object value)
    {
        String label = null;
        if(value != null)
        {
            if(value instanceof CharSequence)
                label = ((CharSequence)value).toString();
            else
                label = value.toString();
            if(label.length() > 128)
                label = String.format("%s...", new Object[] {
                    label.substring(0, 128)
                });
        }
        return label;
    }

    public static float convertWidth(Object value)
    {
        if(value instanceof CharSequence)
            try
            {
                float val = Float.parseFloat(((CharSequence)value).toString());
                return val;
            }
            catch(NumberFormatException e)
            {
                return -1F;
            }
        if(value instanceof Number)
            return ((Number)value).floatValue();
        else
            return -1F;
    }

    public static Value convertValue(Object value)
    {
        if(value instanceof CharSequence)
        {
            CharSequence string = (CharSequence)value;
            if(string.length() < 0)
                throw new RuntimeException("empty size string ...");
            Matcher m = numberUnit.matcher(string);
            if(m.matches())
                return new Value(convertUnit(m.group(2)), Float.parseFloat(m.group(1)));
            m = number.matcher(string);
            if(m.matches())
                return new Value(Units.PX, Float.parseFloat(m.group(1)));
            else
                throw new RuntimeException(String.format("string is not convertible to a value (%s)", new Object[] {
                    string
                }));
        }
        if(value instanceof Number)
            return new Value(Units.PX, ((Number)value).floatValue());
        if(value == null)
            throw new RuntimeException("cannot convert null value");
        else
            throw new RuntimeException(String.format("value is of class %s%n", new Object[] {
                value.getClass().getName()
            }));
    }

    protected static Units convertUnit(String unit)
    {
        if(unit.equals("gu"))
            return Units.GU;
        if(unit.equals("px"))
            return Units.PX;
        if(unit.equals("%"))
            return Units.PERCENTS;
        else
            return Units.PX;
    }

    protected static HashMap colorMap;
    protected static Pattern sharpColor1 = Pattern.compile("#(\\p{XDigit}\\p{XDigit})(\\p{XDigit}\\p{XDigit})(\\p{XDigit}\\p{XDigit})((\\p{XDigit}\\p{XDigit})?)");
    protected static Pattern sharpColor2 = Pattern.compile("#(\\p{XDigit})(\\p{XDigit})(\\p{XDigit})((\\p{XDigit})?)");
    protected static Pattern cssColor = Pattern.compile("rgb\\s*\\(\\s*([0-9]+)\\s*,\\s*([0-9]+)\\s*,\\s*([0-9]+)\\s*\\)");
    protected static Pattern cssColorA = Pattern.compile("rgba\\s*\\(\\s*([0-9]+)\\s*,\\s*([0-9]+)\\s*,\\s*([0-9]+)\\s*,\\s*([0-9]+)\\s*\\)");
    protected static Pattern awtColor = Pattern.compile("java.awt.Color\\[r=([0-9]+),g=([0-9]+),b=([0-9]+)\\]");
    protected static Pattern hexaColor = Pattern.compile("0[xX](\\p{XDigit}\\p{XDigit})(\\p{XDigit}\\p{XDigit})(\\p{XDigit}\\p{XDigit})((\\p{XDigit}\\p{XDigit})?)");
    protected static Pattern numberUnit = Pattern.compile("\\s*(\\p{Digit}+(?:[.]\\p{Digit}+)?)\\s*(gu|px|%)\\s*");
    protected static Pattern number = Pattern.compile("\\s*(\\p{Digit}+([.]\\p{Digit})?)\\s*");

    static 
    {
        colorMap = new HashMap();
        URL url = org/graphstream/ui/graphicGraph/stylesheet/StyleConstants.getResource("rgb.properties");
        if(url == null)
            throw new RuntimeException("corrupted graphstream.jar ? the org/miv/graphstream/ui/graphicGraph/rgb.properties file is not found");
        Properties p = new Properties();
        try
        {
            p.load(url.openStream());
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        String key;
        Color col;
        for(Iterator i$ = p.keySet().iterator(); i$.hasNext(); colorMap.put(key.toLowerCase(), col))
        {
            Object o = i$.next();
            key = (String)o;
            String val = p.getProperty(key);
            col = Color.decode(val);
        }

    }
}
