// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text:
//            DocumentException, Element, ElementListener

public class Annotation
    implements Element
{

    private Annotation(float f, float f1, float f2, float f3)
    {
        annotationAttributes = new HashMap();
        llx = (0.0F / 0.0F);
        lly = (0.0F / 0.0F);
        urx = (0.0F / 0.0F);
        ury = (0.0F / 0.0F);
        llx = f;
        lly = f1;
        urx = f2;
        ury = f3;
    }

    public Annotation(Annotation annotation)
    {
        annotationAttributes = new HashMap();
        llx = (0.0F / 0.0F);
        lly = (0.0F / 0.0F);
        urx = (0.0F / 0.0F);
        ury = (0.0F / 0.0F);
        annotationtype = annotation.annotationtype;
        annotationAttributes = annotation.annotationAttributes;
        llx = annotation.llx;
        lly = annotation.lly;
        urx = annotation.urx;
        ury = annotation.ury;
    }

    public Annotation(String s, String s1)
    {
        annotationAttributes = new HashMap();
        llx = (0.0F / 0.0F);
        lly = (0.0F / 0.0F);
        urx = (0.0F / 0.0F);
        ury = (0.0F / 0.0F);
        annotationtype = 0;
        annotationAttributes.put("title", s);
        annotationAttributes.put("content", s1);
    }

    public Annotation(String s, String s1, float f, float f1, float f2, float f3)
    {
        this(f, f1, f2, f3);
        annotationtype = 0;
        annotationAttributes.put("title", s);
        annotationAttributes.put("content", s1);
    }

    public Annotation(float f, float f1, float f2, float f3, URL url)
    {
        this(f, f1, f2, f3);
        annotationtype = 1;
        annotationAttributes.put("url", url);
    }

    public Annotation(float f, float f1, float f2, float f3, String s)
    {
        this(f, f1, f2, f3);
        annotationtype = 2;
        annotationAttributes.put("file", s);
    }

    public Annotation(float f, float f1, float f2, float f3, String s, String s1)
    {
        this(f, f1, f2, f3);
        annotationtype = 3;
        annotationAttributes.put("file", s);
        annotationAttributes.put("destination", s1);
    }

    public Annotation(float f, float f1, float f2, float f3, String s, String s1, boolean flag)
    {
        this(f, f1, f2, f3);
        annotationtype = 7;
        annotationAttributes.put("file", s);
        annotationAttributes.put("mime", s1);
        annotationAttributes.put("parameters", new boolean[] {
            false, flag
        });
    }

    public Annotation(float f, float f1, float f2, float f3, String s, int i)
    {
        this(f, f1, f2, f3);
        annotationtype = 4;
        annotationAttributes.put("file", s);
        annotationAttributes.put("page", new Integer(i));
    }

    public Annotation(float f, float f1, float f2, float f3, int i)
    {
        this(f, f1, f2, f3);
        annotationtype = 5;
        annotationAttributes.put("named", new Integer(i));
    }

    public Annotation(float f, float f1, float f2, float f3, String s, String s1, String s2, 
            String s3)
    {
        this(f, f1, f2, f3);
        annotationtype = 6;
        annotationAttributes.put("application", s);
        annotationAttributes.put("parameters", s1);
        annotationAttributes.put("operation", s2);
        annotationAttributes.put("defaultdir", s3);
    }

    public int type()
    {
        return 29;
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

    public ArrayList getChunks()
    {
        return new ArrayList();
    }

    public void setDimensions(float f, float f1, float f2, float f3)
    {
        llx = f;
        lly = f1;
        urx = f2;
        ury = f3;
    }

    public float llx()
    {
        return llx;
    }

    public float lly()
    {
        return lly;
    }

    public float urx()
    {
        return urx;
    }

    public float ury()
    {
        return ury;
    }

    public float llx(float f)
    {
        if(Float.isNaN(llx))
            return f;
        else
            return llx;
    }

    public float lly(float f)
    {
        if(Float.isNaN(lly))
            return f;
        else
            return lly;
    }

    public float urx(float f)
    {
        if(Float.isNaN(urx))
            return f;
        else
            return urx;
    }

    public float ury(float f)
    {
        if(Float.isNaN(ury))
            return f;
        else
            return ury;
    }

    public int annotationType()
    {
        return annotationtype;
    }

    public String title()
    {
        String s = (String)annotationAttributes.get("title");
        if(s == null)
            s = "";
        return s;
    }

    public String content()
    {
        String s = (String)annotationAttributes.get("content");
        if(s == null)
            s = "";
        return s;
    }

    public HashMap attributes()
    {
        return annotationAttributes;
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return true;
    }

    public static final int TEXT = 0;
    public static final int URL_NET = 1;
    public static final int URL_AS_STRING = 2;
    public static final int FILE_DEST = 3;
    public static final int FILE_PAGE = 4;
    public static final int NAMED_DEST = 5;
    public static final int LAUNCH = 6;
    public static final int SCREEN = 7;
    public static final String TITLE = "title";
    public static final String CONTENT = "content";
    public static final String URL = "url";
    public static final String FILE = "file";
    public static final String DESTINATION = "destination";
    public static final String PAGE = "page";
    public static final String NAMED = "named";
    public static final String APPLICATION = "application";
    public static final String PARAMETERS = "parameters";
    public static final String OPERATION = "operation";
    public static final String DEFAULTDIR = "defaultdir";
    public static final String LLX = "llx";
    public static final String LLY = "lly";
    public static final String URX = "urx";
    public static final String URY = "ury";
    public static final String MIMETYPE = "mime";
    protected int annotationtype;
    protected HashMap annotationAttributes;
    protected float llx;
    protected float lly;
    protected float urx;
    protected float ury;
}
