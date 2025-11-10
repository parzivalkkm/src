// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.HyphenationEvent;
import com.lowagie.text.pdf.PdfAction;
import com.lowagie.text.pdf.PdfAnnotation;
import com.lowagie.text.pdf.draw.DrawInterface;
import java.awt.Color;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text:
//            Font, DocumentException, Image, Element, 
//            ElementListener, Utilities, SplitCharacter

public class Chunk
    implements Element
{

    public Chunk()
    {
        content = null;
        font = null;
        attributes = null;
        content = new StringBuffer();
        font = new Font();
    }

    public Chunk(Chunk chunk)
    {
        content = null;
        font = null;
        attributes = null;
        if(chunk.content != null)
            content = new StringBuffer(chunk.content.toString());
        if(chunk.font != null)
            font = new Font(chunk.font);
        if(chunk.attributes != null)
            attributes = new HashMap(chunk.attributes);
    }

    public Chunk(String s, Font font1)
    {
        content = null;
        font = null;
        attributes = null;
        content = new StringBuffer(s);
        font = font1;
    }

    public Chunk(String s)
    {
        this(s, new Font());
    }

    public Chunk(char c, Font font1)
    {
        content = null;
        font = null;
        attributes = null;
        content = new StringBuffer();
        content.append(c);
        font = font1;
    }

    public Chunk(char c)
    {
        this(c, new Font());
    }

    public Chunk(Image image, float f, float f1)
    {
        this("\uFFFC", new Font());
        Image image1 = Image.getInstance(image);
        image1.setAbsolutePosition((0.0F / 0.0F), (0.0F / 0.0F));
        setAttribute("IMAGE", ((Object) (new Object[] {
            image1, new Float(f), new Float(f1), Boolean.FALSE
        })));
    }

    public Chunk(DrawInterface drawinterface)
    {
        this(drawinterface, false);
    }

    public Chunk(DrawInterface drawinterface, boolean flag)
    {
        this("\uFFFC", new Font());
        setAttribute("SEPARATOR", ((Object) (new Object[] {
            drawinterface, Boolean.valueOf(flag)
        })));
    }

    public Chunk(DrawInterface drawinterface, float f)
    {
        this(drawinterface, f, false);
    }

    public Chunk(DrawInterface drawinterface, float f, boolean flag)
    {
        this("\uFFFC", new Font());
        if(f < 0.0F)
        {
            throw new IllegalArgumentException("A tab position may not be lower than 0; yours is " + f);
        } else
        {
            setAttribute("TAB", ((Object) (new Object[] {
                drawinterface, new Float(f), Boolean.valueOf(flag), new Float(0.0F)
            })));
            return;
        }
    }

    public Chunk(Image image, float f, float f1, boolean flag)
    {
        this("\uFFFC", new Font());
        setAttribute("IMAGE", ((Object) (new Object[] {
            image, new Float(f), new Float(f1), Boolean.valueOf(flag)
        })));
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            return elementlistener.add(this);
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public int type()
    {
        return 10;
    }

    public ArrayList getChunks()
    {
        ArrayList arraylist = new ArrayList();
        arraylist.add(this);
        return arraylist;
    }

    public StringBuffer append(String s)
    {
        return content.append(s);
    }

    public void setFont(Font font1)
    {
        font = font1;
    }

    public Font getFont()
    {
        return font;
    }

    public String getContent()
    {
        return content.toString();
    }

    public String toString()
    {
        return getContent();
    }

    public boolean isEmpty()
    {
        return content.toString().trim().length() == 0 && content.toString().indexOf("\n") == -1 && attributes == null;
    }

    public float getWidthPoint()
    {
        if(getImage() != null)
            return getImage().getScaledWidth();
        else
            return font.getCalculatedBaseFont(true).getWidthPoint(getContent(), font.getCalculatedSize()) * getHorizontalScaling();
    }

    public boolean hasAttributes()
    {
        return attributes != null;
    }

    public HashMap getAttributes()
    {
        return attributes;
    }

    public void setAttributes(HashMap hashmap)
    {
        attributes = hashmap;
    }

    private Chunk setAttribute(String s, Object obj)
    {
        if(attributes == null)
            attributes = new HashMap();
        attributes.put(s, obj);
        return this;
    }

    public Chunk setHorizontalScaling(float f)
    {
        return setAttribute("HSCALE", new Float(f));
    }

    public float getHorizontalScaling()
    {
        if(attributes == null)
            return 1.0F;
        Float float1 = (Float)attributes.get("HSCALE");
        if(float1 == null)
            return 1.0F;
        else
            return float1.floatValue();
    }

    public Chunk setUnderline(float f, float f1)
    {
        return setUnderline(null, f, 0.0F, f1, 0.0F, 0);
    }

    public Chunk setUnderline(Color color, float f, float f1, float f2, float f3, int i)
    {
        if(attributes == null)
            attributes = new HashMap();
        Object aobj[] = {
            color, new float[] {
                f, f1, f2, f3, (float)i
            }
        };
        Object aobj1[][] = Utilities.addToArray((Object[][])attributes.get("UNDERLINE"), aobj);
        return setAttribute("UNDERLINE", ((Object) (aobj1)));
    }

    public Chunk setTextRise(float f)
    {
        return setAttribute("SUBSUPSCRIPT", new Float(f));
    }

    public float getTextRise()
    {
        if(attributes != null && attributes.containsKey("SUBSUPSCRIPT"))
        {
            Float float1 = (Float)attributes.get("SUBSUPSCRIPT");
            return float1.floatValue();
        } else
        {
            return 0.0F;
        }
    }

    public Chunk setSkew(float f, float f1)
    {
        f = (float)Math.tan(((double)f * 3.1415926535897931D) / 180D);
        f1 = (float)Math.tan(((double)f1 * 3.1415926535897931D) / 180D);
        return setAttribute("SKEW", new float[] {
            f, f1
        });
    }

    public Chunk setBackground(Color color)
    {
        return setBackground(color, 0.0F, 0.0F, 0.0F, 0.0F);
    }

    public Chunk setBackground(Color color, float f, float f1, float f2, float f3)
    {
        return setAttribute("BACKGROUND", ((Object) (new Object[] {
            color, new float[] {
                f, f1, f2, f3
            }
        })));
    }

    public Chunk setTextRenderMode(int i, float f, Color color)
    {
        return setAttribute("TEXTRENDERMODE", ((Object) (new Object[] {
            new Integer(i), new Float(f), color
        })));
    }

    public Chunk setSplitCharacter(SplitCharacter splitcharacter)
    {
        return setAttribute("SPLITCHARACTER", splitcharacter);
    }

    public Chunk setHyphenation(HyphenationEvent hyphenationevent)
    {
        return setAttribute("HYPHENATION", hyphenationevent);
    }

    public Chunk setRemoteGoto(String s, String s1)
    {
        return setAttribute("REMOTEGOTO", ((Object) (new Object[] {
            s, s1
        })));
    }

    public Chunk setRemoteGoto(String s, int i)
    {
        return setAttribute("REMOTEGOTO", ((Object) (new Object[] {
            s, new Integer(i)
        })));
    }

    public Chunk setLocalGoto(String s)
    {
        return setAttribute("LOCALGOTO", s);
    }

    public Chunk setLocalDestination(String s)
    {
        return setAttribute("LOCALDESTINATION", s);
    }

    public Chunk setGenericTag(String s)
    {
        return setAttribute("GENERICTAG", s);
    }

    public Image getImage()
    {
        if(attributes == null)
            return null;
        Object aobj[] = (Object[])attributes.get("IMAGE");
        if(aobj == null)
            return null;
        else
            return (Image)aobj[0];
    }

    public Chunk setAction(PdfAction pdfaction)
    {
        return setAttribute("ACTION", pdfaction);
    }

    public Chunk setAnchor(URL url)
    {
        return setAttribute("ACTION", new PdfAction(url.toExternalForm()));
    }

    public Chunk setAnchor(String s)
    {
        return setAttribute("ACTION", new PdfAction(s));
    }

    public Chunk setNewPage()
    {
        return setAttribute("NEWPAGE", null);
    }

    public Chunk setAnnotation(PdfAnnotation pdfannotation)
    {
        return setAttribute("PDFANNOTATION", pdfannotation);
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return true;
    }

    public HyphenationEvent getHyphenation()
    {
        if(attributes == null)
            return null;
        else
            return (HyphenationEvent)attributes.get("HYPHENATION");
    }

    public static final String OBJECT_REPLACEMENT_CHARACTER = "\uFFFC";
    public static final Chunk NEWLINE = new Chunk("\n");
    public static final Chunk NEXTPAGE;
    protected StringBuffer content;
    protected Font font;
    protected HashMap attributes;
    public static final String SEPARATOR = "SEPARATOR";
    public static final String TAB = "TAB";
    public static final String HSCALE = "HSCALE";
    public static final String UNDERLINE = "UNDERLINE";
    public static final String SUBSUPSCRIPT = "SUBSUPSCRIPT";
    public static final String SKEW = "SKEW";
    public static final String BACKGROUND = "BACKGROUND";
    public static final String TEXTRENDERMODE = "TEXTRENDERMODE";
    public static final String SPLITCHARACTER = "SPLITCHARACTER";
    public static final String HYPHENATION = "HYPHENATION";
    public static final String REMOTEGOTO = "REMOTEGOTO";
    public static final String LOCALGOTO = "LOCALGOTO";
    public static final String LOCALDESTINATION = "LOCALDESTINATION";
    public static final String GENERICTAG = "GENERICTAG";
    public static final String IMAGE = "IMAGE";
    public static final String ACTION = "ACTION";
    public static final String NEWPAGE = "NEWPAGE";
    public static final String PDFANNOTATION = "PDFANNOTATION";
    public static final String COLOR = "COLOR";
    public static final String ENCODING = "ENCODING";

    static 
    {
        NEXTPAGE = new Chunk("");
        NEXTPAGE.setNewPage();
    }
}
