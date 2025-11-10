// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.BaseFont;
import java.awt.Color;

// Referenced classes of package com.lowagie.text:
//            ExceptionConverter, FontFactory

public class Font
    implements Comparable
{

    public Font(Font font)
    {
        family = -1;
        size = -1F;
        style = -1;
        color = null;
        baseFont = null;
        family = font.family;
        size = font.size;
        style = font.style;
        color = font.color;
        baseFont = font.baseFont;
    }

    public Font(int i, float f, int j, Color color1)
    {
        family = -1;
        size = -1F;
        style = -1;
        color = null;
        baseFont = null;
        family = i;
        size = f;
        style = j;
        color = color1;
    }

    public Font(BaseFont basefont, float f, int i, Color color1)
    {
        family = -1;
        size = -1F;
        style = -1;
        color = null;
        baseFont = null;
        baseFont = basefont;
        size = f;
        style = i;
        color = color1;
    }

    public Font(BaseFont basefont, float f, int i)
    {
        this(basefont, f, i, null);
    }

    public Font(BaseFont basefont, float f)
    {
        this(basefont, f, -1, null);
    }

    public Font(BaseFont basefont)
    {
        this(basefont, -1F, -1, null);
    }

    public Font(int i, float f, int j)
    {
        this(i, f, j, null);
    }

    public Font(int i, float f)
    {
        this(i, f, -1, null);
    }

    public Font(int i)
    {
        this(i, -1F, -1, null);
    }

    public Font()
    {
        this(-1, -1F, -1, null);
    }

    public int compareTo(Object obj)
    {
        if(obj == null)
            return -1;
        Font font;
        try
        {
            font = (Font)obj;
            if(baseFont != null && !baseFont.equals(font.getBaseFont()))
                return -2;
        }
        catch(ClassCastException classcastexception)
        {
            return -3;
        }
        if(family != font.getFamily())
            return 1;
        if(size != font.getSize())
            return 2;
        if(style != font.getStyle())
            return 3;
        if(color != null)
            break MISSING_BLOCK_LABEL_93;
        if(font.color == null)
            return 0;
        return 4;
        if(font.color == null)
            return 4;
        if(color.equals(font.getColor()))
            return 0;
        return 4;
    }

    public int getFamily()
    {
        return family;
    }

    public String getFamilyname()
    {
        String s = "unknown";
        switch(getFamily())
        {
        case 0: // '\0'
            return "Courier";

        case 1: // '\001'
            return "Helvetica";

        case 2: // '\002'
            return "Times-Roman";

        case 3: // '\003'
            return "Symbol";

        case 4: // '\004'
            return "ZapfDingbats";
        }
        if(baseFont != null)
        {
            String as[][] = baseFont.getFamilyFontName();
            for(int i = 0; i < as.length; i++)
            {
                if("0".equals(as[i][2]))
                    return as[i][3];
                if("1033".equals(as[i][2]))
                    s = as[i][3];
                if("".equals(as[i][2]))
                    s = as[i][3];
            }

        }
        return s;
    }

    public void setFamily(String s)
    {
        family = getFamilyIndex(s);
    }

    public static int getFamilyIndex(String s)
    {
        if(s.equalsIgnoreCase("Courier"))
            return 0;
        if(s.equalsIgnoreCase("Helvetica"))
            return 1;
        if(s.equalsIgnoreCase("Times-Roman"))
            return 2;
        if(s.equalsIgnoreCase("Symbol"))
            return 3;
        return !s.equalsIgnoreCase("ZapfDingbats") ? -1 : 4;
    }

    public float getSize()
    {
        return size;
    }

    public float getCalculatedSize()
    {
        float f = size;
        if(f == -1F)
            f = 12F;
        return f;
    }

    public float getCalculatedLeading(float f)
    {
        return f * getCalculatedSize();
    }

    public void setSize(float f)
    {
        size = f;
    }

    public int getStyle()
    {
        return style;
    }

    public int getCalculatedStyle()
    {
        int i = style;
        if(i == -1)
            i = 0;
        if(baseFont != null)
            return i;
        if(family == 3 || family == 4)
            return i;
        else
            return i & -4;
    }

    public boolean isBold()
    {
        if(style == -1)
            return false;
        else
            return (style & 1) == 1;
    }

    public boolean isItalic()
    {
        if(style == -1)
            return false;
        else
            return (style & 2) == 2;
    }

    public boolean isUnderlined()
    {
        if(style == -1)
            return false;
        else
            return (style & 4) == 4;
    }

    public boolean isStrikethru()
    {
        if(style == -1)
            return false;
        else
            return (style & 8) == 8;
    }

    public void setStyle(int i)
    {
        style = i;
    }

    public void setStyle(String s)
    {
        if(style == -1)
            style = 0;
        style |= getStyleValue(s);
    }

    public static int getStyleValue(String s)
    {
        int i = 0;
        if(s.indexOf("normal") != -1)
            i |= 0;
        if(s.indexOf("bold") != -1)
            i |= 1;
        if(s.indexOf("italic") != -1)
            i |= 2;
        if(s.indexOf("oblique") != -1)
            i |= 2;
        if(s.indexOf("underline") != -1)
            i |= 4;
        if(s.indexOf("line-through") != -1)
            i |= 8;
        return i;
    }

    public Color getColor()
    {
        return color;
    }

    public void setColor(Color color1)
    {
        color = color1;
    }

    public void setColor(int i, int j, int k)
    {
        color = new Color(i, j, k);
    }

    public BaseFont getBaseFont()
    {
        return baseFont;
    }

    public BaseFont getCalculatedBaseFont(boolean flag)
    {
        if(baseFont != null)
            return baseFont;
        int i = style;
        if(i == -1)
            i = 0;
        String s = "Helvetica";
        String s1 = "Cp1252";
        BaseFont basefont = null;
        switch(family)
        {
        case 0: // '\0'
            switch(i & 3)
            {
            case 1: // '\001'
                s = "Courier-Bold";
                break;

            case 2: // '\002'
                s = "Courier-Oblique";
                break;

            case 3: // '\003'
                s = "Courier-BoldOblique";
                break;

            default:
                s = "Courier";
                break;
            }
            break;

        case 2: // '\002'
            switch(i & 3)
            {
            case 1: // '\001'
                s = "Times-Bold";
                break;

            case 2: // '\002'
                s = "Times-Italic";
                break;

            case 3: // '\003'
                s = "Times-BoldItalic";
                break;

            case 0: // '\0'
            default:
                s = "Times-Roman";
                break;
            }
            break;

        case 3: // '\003'
            s = "Symbol";
            if(flag)
                s1 = "Symbol";
            break;

        case 4: // '\004'
            s = "ZapfDingbats";
            if(flag)
                s1 = "ZapfDingbats";
            break;

        case 1: // '\001'
        default:
            switch(i & 3)
            {
            case 1: // '\001'
                s = "Helvetica-Bold";
                break;

            case 2: // '\002'
                s = "Helvetica-Oblique";
                break;

            case 3: // '\003'
                s = "Helvetica-BoldOblique";
                break;

            case 0: // '\0'
            default:
                s = "Helvetica";
                break;
            }
            break;
        }
        try
        {
            basefont = BaseFont.createFont(s, s1, false);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        return basefont;
    }

    public boolean isStandardFont()
    {
        return family == -1 && size == -1F && style == -1 && color == null && baseFont == null;
    }

    public Font difference(Font font)
    {
        if(font == null)
            return this;
        float f = font.size;
        if(f == -1F)
            f = size;
        int i = -1;
        int j = style;
        int k = font.getStyle();
        if(j != -1 || k != -1)
        {
            if(j == -1)
                j = 0;
            if(k == -1)
                k = 0;
            i = j | k;
        }
        Color color1 = font.color;
        if(color1 == null)
            color1 = color;
        if(font.baseFont != null)
            return new Font(font.baseFont, f, i, color1);
        if(font.getFamily() != -1)
            return new Font(font.family, f, i, color1);
        if(baseFont != null)
        {
            if(i == j)
                return new Font(baseFont, f, i, color1);
            else
                return FontFactory.getFont(getFamilyname(), f, i, color1);
        } else
        {
            return new Font(family, f, i, color1);
        }
    }

    public static final int COURIER = 0;
    public static final int HELVETICA = 1;
    public static final int TIMES_ROMAN = 2;
    public static final int SYMBOL = 3;
    public static final int ZAPFDINGBATS = 4;
    public static final int NORMAL = 0;
    public static final int BOLD = 1;
    public static final int ITALIC = 2;
    public static final int UNDERLINE = 4;
    public static final int STRIKETHRU = 8;
    public static final int BOLDITALIC = 3;
    public static final int UNDEFINED = -1;
    public static final int DEFAULTSIZE = 12;
    private int family;
    private float size;
    private int style;
    private Color color;
    private BaseFont baseFont;
}
