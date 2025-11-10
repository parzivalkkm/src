// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.awt.Color;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfFont, HyphenationEvent, BaseFont, DefaultSplitCharacter, 
//            PdfAction

public class PdfChunk
{

    PdfChunk(String s, PdfChunk pdfchunk)
    {
        value = "";
        encoding = "Cp1252";
        attributes = new HashMap();
        noStroke = new HashMap();
        changeLeading = false;
        thisChunk[0] = this;
        value = s;
        font = pdfchunk.font;
        attributes = pdfchunk.attributes;
        noStroke = pdfchunk.noStroke;
        baseFont = pdfchunk.baseFont;
        Object aobj[] = (Object[])attributes.get("IMAGE");
        if(aobj == null)
        {
            image = null;
        } else
        {
            image = (Image)aobj[0];
            offsetX = ((Float)aobj[1]).floatValue();
            offsetY = ((Float)aobj[2]).floatValue();
            changeLeading = ((Boolean)aobj[3]).booleanValue();
        }
        encoding = font.getFont().getEncoding();
        splitCharacter = (SplitCharacter)noStroke.get("SPLITCHARACTER");
        if(splitCharacter == null)
            splitCharacter = DefaultSplitCharacter.DEFAULT;
    }

    PdfChunk(Chunk chunk, PdfAction pdfaction)
    {
        value = "";
        encoding = "Cp1252";
        attributes = new HashMap();
        noStroke = new HashMap();
        changeLeading = false;
        thisChunk[0] = this;
        value = chunk.getContent();
        Font font1 = chunk.getFont();
        float f = font1.getSize();
        if(f == -1F)
            f = 12F;
        baseFont = font1.getBaseFont();
        int i = font1.getStyle();
        if(i == -1)
            i = 0;
        if(baseFont == null)
        {
            baseFont = font1.getCalculatedBaseFont(false);
        } else
        {
            if((i & 1) != 0)
                attributes.put("TEXTRENDERMODE", ((Object) (new Object[] {
                    new Integer(2), new Float(f / 30F), null
                })));
            if((i & 2) != 0)
                attributes.put("SKEW", new float[] {
                    0.0F, 0.21256F
                });
        }
        font = new PdfFont(baseFont, f);
        HashMap hashmap = chunk.getAttributes();
        if(hashmap != null)
        {
            Iterator iterator = hashmap.entrySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                Object obj = entry.getKey();
                if(keysAttributes.containsKey(obj))
                    attributes.put(obj, entry.getValue());
                else
                if(keysNoStroke.containsKey(obj))
                    noStroke.put(obj, entry.getValue());
            } while(true);
            if("".equals(hashmap.get("GENERICTAG")))
                attributes.put("GENERICTAG", chunk.getContent());
        }
        if(font1.isUnderlined())
        {
            Object aobj[] = {
                null, new float[] {
                    0.0F, 0.06666667F, 0.0F, -0.3333333F, 0.0F
                }
            };
            Object aobj3[][] = Utilities.addToArray((Object[][])attributes.get("UNDERLINE"), aobj);
            attributes.put("UNDERLINE", ((Object) (aobj3)));
        }
        if(font1.isStrikethru())
        {
            Object aobj1[] = {
                null, new float[] {
                    0.0F, 0.06666667F, 0.0F, 0.3333333F, 0.0F
                }
            };
            Object aobj4[][] = Utilities.addToArray((Object[][])attributes.get("UNDERLINE"), aobj1);
            attributes.put("UNDERLINE", ((Object) (aobj4)));
        }
        if(pdfaction != null)
            attributes.put("ACTION", pdfaction);
        noStroke.put("COLOR", font1.getColor());
        noStroke.put("ENCODING", font.getFont().getEncoding());
        Object aobj2[] = (Object[])attributes.get("IMAGE");
        if(aobj2 == null)
        {
            image = null;
        } else
        {
            attributes.remove("HSCALE");
            image = (Image)aobj2[0];
            offsetX = ((Float)aobj2[1]).floatValue();
            offsetY = ((Float)aobj2[2]).floatValue();
            changeLeading = ((Boolean)aobj2[3]).booleanValue();
        }
        font.setImage(image);
        Float float1 = (Float)attributes.get("HSCALE");
        if(float1 != null)
            font.setHorizontalScaling(float1.floatValue());
        encoding = font.getFont().getEncoding();
        splitCharacter = (SplitCharacter)noStroke.get("SPLITCHARACTER");
        if(splitCharacter == null)
            splitCharacter = DefaultSplitCharacter.DEFAULT;
    }

    public int getUnicodeEquivalent(int i)
    {
        return baseFont.getUnicodeEquivalent(i);
    }

    protected int getWord(String s, int i)
    {
        for(int j = s.length(); i < j && Character.isLetter(s.charAt(i)); i++);
        return i;
    }

    PdfChunk split(float f)
    {
        newlineSplit = false;
        if(image != null)
            if(image.getScaledWidth() > f)
            {
                PdfChunk pdfchunk = new PdfChunk("\uFFFC", this);
                value = "";
                attributes = new HashMap();
                image = null;
                font = PdfFont.getDefaultFont();
                return pdfchunk;
            } else
            {
                return null;
            }
        HyphenationEvent hyphenationevent = (HyphenationEvent)noStroke.get("HYPHENATION");
        int i = 0;
        int j = -1;
        float f1 = 0.0F;
        int k = -1;
        float f2 = 0.0F;
        int l = value.length();
        char ac[] = value.toCharArray();
        boolean flag = false;
        BaseFont basefont = font.getFont();
        boolean flag1 = false;
        if(basefont.getFontType() == 2 && basefont.getUnicodeEquivalent(32) != 32)
            do
            {
                if(i >= l)
                    break;
                char c2 = ac[i];
                char c = (char)basefont.getUnicodeEquivalent(c2);
                if(c == '\n')
                {
                    newlineSplit = true;
                    String s2 = value.substring(i + 1);
                    value = value.substring(0, i);
                    if(value.length() < 1)
                        value = "\001";
                    PdfChunk pdfchunk3 = new PdfChunk(s2, this);
                    return pdfchunk3;
                }
                f1 += font.width(c2);
                if(c == ' ')
                {
                    k = i + 1;
                    f2 = f1;
                }
                if(f1 > f)
                    break;
                if(splitCharacter.isSplitCharacter(0, i, l, ac, thisChunk))
                    j = i + 1;
                i++;
            } while(true);
        else
            for(; i < l; i++)
            {
                char c1 = ac[i];
                if(c1 == '\r' || c1 == '\n')
                {
                    newlineSplit = true;
                    byte byte0 = 1;
                    if(c1 == '\r' && i + 1 < l && ac[i + 1] == '\n')
                        byte0 = 2;
                    String s3 = value.substring(i + byte0);
                    value = value.substring(0, i);
                    if(value.length() < 1)
                        value = " ";
                    PdfChunk pdfchunk4 = new PdfChunk(s3, this);
                    return pdfchunk4;
                }
                boolean flag2 = Utilities.isSurrogatePair(ac, i);
                if(flag2)
                    f1 += font.width(Utilities.convertToUtf32(ac[i], ac[i + 1]));
                else
                    f1 += font.width(c1);
                if(c1 == ' ')
                {
                    k = i + 1;
                    f2 = f1;
                }
                if(flag2)
                    i++;
                if(f1 > f)
                    break;
                if(splitCharacter.isSplitCharacter(0, i, l, ac, null))
                    j = i + 1;
            }

        if(i == l)
            return null;
        if(j < 0)
        {
            String s = value;
            value = "";
            PdfChunk pdfchunk1 = new PdfChunk(s, this);
            return pdfchunk1;
        }
        if(k > j && splitCharacter.isSplitCharacter(0, 0, 1, singleSpace, null))
            j = k;
        if(hyphenationevent != null && k >= 0 && k < i)
        {
            int i1 = getWord(value, k);
            if(i1 > k)
            {
                String s4 = hyphenationevent.getHyphenatedWordPre(value.substring(k, i1), font.getFont(), font.size(), f - f2);
                String s5 = hyphenationevent.getHyphenatedWordPost();
                if(s4.length() > 0)
                {
                    String s6 = s5 + value.substring(i1);
                    value = trim(value.substring(0, k) + s4);
                    PdfChunk pdfchunk5 = new PdfChunk(s6, this);
                    return pdfchunk5;
                }
            }
        }
        String s1 = value.substring(j);
        value = trim(value.substring(0, j));
        PdfChunk pdfchunk2 = new PdfChunk(s1, this);
        return pdfchunk2;
    }

    PdfChunk truncate(float f)
    {
        if(image != null)
            if(image.getScaledWidth() > f)
            {
                PdfChunk pdfchunk = new PdfChunk("", this);
                value = "";
                attributes.remove("IMAGE");
                image = null;
                font = PdfFont.getDefaultFont();
                return pdfchunk;
            } else
            {
                return null;
            }
        int i = 0;
        float f1 = 0.0F;
        if(f < font.width())
        {
            String s = value.substring(1);
            value = value.substring(0, 1);
            PdfChunk pdfchunk1 = new PdfChunk(s, this);
            return pdfchunk1;
        }
        int j = value.length();
        boolean flag = false;
        for(; i < j; i++)
        {
            flag = Utilities.isSurrogatePair(value, i);
            if(flag)
                f1 += font.width(Utilities.convertToUtf32(value, i));
            else
                f1 += font.width(value.charAt(i));
            if(f1 > f)
                break;
            if(flag)
                i++;
        }

        if(i == j)
            return null;
        if(i == 0)
        {
            i = 1;
            if(flag)
                i++;
        }
        String s1 = value.substring(i);
        value = value.substring(0, i);
        PdfChunk pdfchunk2 = new PdfChunk(s1, this);
        return pdfchunk2;
    }

    PdfFont font()
    {
        return font;
    }

    Color color()
    {
        return (Color)noStroke.get("COLOR");
    }

    float width()
    {
        return font.width(value);
    }

    public boolean isNewlineSplit()
    {
        return newlineSplit;
    }

    public float getWidthCorrected(float f, float f1)
    {
        if(image != null)
            return image.getScaledWidth() + f;
        int i = 0;
        for(int j = -1; (j = value.indexOf(' ', j + 1)) >= 0;)
            i++;

        return width() + ((float)value.length() * f + (float)i * f1);
    }

    public float getTextRise()
    {
        Float float1 = (Float)getAttribute("SUBSUPSCRIPT");
        if(float1 != null)
            return float1.floatValue();
        else
            return 0.0F;
    }

    public float trimLastSpace()
    {
        BaseFont basefont = font.getFont();
        if(basefont.getFontType() == 2 && basefont.getUnicodeEquivalent(32) != 32)
        {
            if(value.length() > 1 && value.endsWith("\001"))
            {
                value = value.substring(0, value.length() - 1);
                return font.width(1);
            }
        } else
        if(value.length() > 1 && value.endsWith(" "))
        {
            value = value.substring(0, value.length() - 1);
            return font.width(32);
        }
        return 0.0F;
    }

    public float trimFirstSpace()
    {
        BaseFont basefont = font.getFont();
        if(basefont.getFontType() == 2 && basefont.getUnicodeEquivalent(32) != 32)
        {
            if(value.length() > 1 && value.startsWith("\001"))
            {
                value = value.substring(1);
                return font.width(1);
            }
        } else
        if(value.length() > 1 && value.startsWith(" "))
        {
            value = value.substring(1);
            return font.width(32);
        }
        return 0.0F;
    }

    Object getAttribute(String s)
    {
        if(attributes.containsKey(s))
            return attributes.get(s);
        else
            return noStroke.get(s);
    }

    boolean isAttribute(String s)
    {
        if(attributes.containsKey(s))
            return true;
        else
            return noStroke.containsKey(s);
    }

    boolean isStroked()
    {
        return !attributes.isEmpty();
    }

    boolean isSeparator()
    {
        return isAttribute("SEPARATOR");
    }

    boolean isHorizontalSeparator()
    {
        if(isAttribute("SEPARATOR"))
        {
            Object aobj[] = (Object[])getAttribute("SEPARATOR");
            return !((Boolean)aobj[1]).booleanValue();
        } else
        {
            return false;
        }
    }

    boolean isTab()
    {
        return isAttribute("TAB");
    }

    void adjustLeft(float f)
    {
        Object aobj[] = (Object[])attributes.get("TAB");
        if(aobj != null)
            attributes.put("TAB", ((Object) (new Object[] {
                aobj[0], aobj[1], aobj[2], new Float(f)
            })));
    }

    boolean isImage()
    {
        return image != null;
    }

    Image getImage()
    {
        return image;
    }

    void setImageOffsetX(float f)
    {
        offsetX = f;
    }

    float getImageOffsetX()
    {
        return offsetX;
    }

    void setImageOffsetY(float f)
    {
        offsetY = f;
    }

    float getImageOffsetY()
    {
        return offsetY;
    }

    void setValue(String s)
    {
        value = s;
    }

    public String toString()
    {
        return value;
    }

    boolean isSpecialEncoding()
    {
        return encoding.equals("UnicodeBigUnmarked") || encoding.equals("Identity-H");
    }

    String getEncoding()
    {
        return encoding;
    }

    int length()
    {
        return value.length();
    }

    int lengthUtf32()
    {
        if(!"Identity-H".equals(encoding))
            return value.length();
        int i = 0;
        int j = value.length();
        for(int k = 0; k < j; k++)
        {
            if(Utilities.isSurrogateHigh(value.charAt(k)))
                k++;
            i++;
        }

        return i;
    }

    boolean isExtSplitCharacter(int i, int j, int k, char ac[], PdfChunk apdfchunk[])
    {
        return splitCharacter.isSplitCharacter(i, j, k, ac, apdfchunk);
    }

    String trim(String s)
    {
        BaseFont basefont = font.getFont();
        if(basefont.getFontType() == 2 && basefont.getUnicodeEquivalent(32) != 32)
            for(; s.endsWith("\001"); s = s.substring(0, s.length() - 1));
        else
            for(; s.endsWith(" ") || s.endsWith("\t"); s = s.substring(0, s.length() - 1));
        return s;
    }

    public boolean changeLeading()
    {
        return changeLeading;
    }

    float getCharWidth(int i)
    {
        if(noPrint(i))
            return 0.0F;
        else
            return font.width(i);
    }

    public static boolean noPrint(int i)
    {
        return i >= 8203 && i <= 8207 || i >= 8234 && i <= 8238;
    }

    private static final char singleSpace[] = {
        ' '
    };
    private static final PdfChunk thisChunk[] = new PdfChunk[1];
    private static final float ITALIC_ANGLE = 0.21256F;
    private static final HashMap keysAttributes;
    private static final HashMap keysNoStroke;
    protected String value;
    protected String encoding;
    protected PdfFont font;
    protected BaseFont baseFont;
    protected SplitCharacter splitCharacter;
    protected HashMap attributes;
    protected HashMap noStroke;
    protected boolean newlineSplit;
    protected Image image;
    protected float offsetX;
    protected float offsetY;
    protected boolean changeLeading;

    static 
    {
        keysAttributes = new HashMap();
        keysNoStroke = new HashMap();
        keysAttributes.put("ACTION", null);
        keysAttributes.put("UNDERLINE", null);
        keysAttributes.put("REMOTEGOTO", null);
        keysAttributes.put("LOCALGOTO", null);
        keysAttributes.put("LOCALDESTINATION", null);
        keysAttributes.put("GENERICTAG", null);
        keysAttributes.put("NEWPAGE", null);
        keysAttributes.put("IMAGE", null);
        keysAttributes.put("BACKGROUND", null);
        keysAttributes.put("PDFANNOTATION", null);
        keysAttributes.put("SKEW", null);
        keysAttributes.put("HSCALE", null);
        keysAttributes.put("SEPARATOR", null);
        keysAttributes.put("TAB", null);
        keysNoStroke.put("SUBSUPSCRIPT", null);
        keysNoStroke.put("SPLITCHARACTER", null);
        keysNoStroke.put("HYPHENATION", null);
        keysNoStroke.put("TEXTRENDERMODE", null);
    }
}
