// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.text.SimpleDateFormat;
import java.util.*;

// Referenced classes of package com.lowagie.text:
//            DocumentException, ChapterAutoNumber, DocListener, LargeElement, 
//            Header, ExceptionConverter, Meta, PageSize, 
//            Element, Rectangle, HeaderFooter

public class Document
    implements DocListener
{

    public Document()
    {
        this(PageSize.A4);
    }

    public Document(Rectangle rectangle)
    {
        this(rectangle, 36F, 36F, 36F, 36F);
    }

    public Document(Rectangle rectangle, float f, float f1, float f2, float f3)
    {
        listeners = new ArrayList();
        marginLeft = 0.0F;
        marginRight = 0.0F;
        marginTop = 0.0F;
        marginBottom = 0.0F;
        marginMirroring = false;
        javaScript_onLoad = null;
        javaScript_onUnLoad = null;
        htmlStyleClass = null;
        pageN = 0;
        header = null;
        footer = null;
        chapternumber = 0;
        pageSize = rectangle;
        marginLeft = f;
        marginRight = f1;
        marginTop = f2;
        marginBottom = f3;
    }

    public void addDocListener(DocListener doclistener)
    {
        listeners.add(doclistener);
    }

    public void removeDocListener(DocListener doclistener)
    {
        listeners.remove(doclistener);
    }

    public boolean add(Element element)
        throws DocumentException
    {
        if(close)
            throw new DocumentException("The document has been closed. You can't add any Elements.");
        if(!open && element.isContent())
            throw new DocumentException("The document is not open yet; you can only add Meta information.");
        boolean flag = false;
        if(element instanceof ChapterAutoNumber)
            chapternumber = ((ChapterAutoNumber)element).setAutomaticNumber(chapternumber);
        for(Iterator iterator = listeners.iterator(); iterator.hasNext();)
        {
            DocListener doclistener = (DocListener)iterator.next();
            flag |= doclistener.add(element);
        }

        if(element instanceof LargeElement)
        {
            LargeElement largeelement = (LargeElement)element;
            if(!largeelement.isComplete())
                largeelement.flushContent();
        }
        return flag;
    }

    public void open()
    {
        if(!close)
            open = true;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.open())
        {
            doclistener = (DocListener)iterator.next();
            doclistener.setPageSize(pageSize);
            doclistener.setMargins(marginLeft, marginRight, marginTop, marginBottom);
        }

    }

    public boolean setPageSize(Rectangle rectangle)
    {
        pageSize = rectangle;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.setPageSize(rectangle))
            doclistener = (DocListener)iterator.next();

        return true;
    }

    public boolean setMargins(float f, float f1, float f2, float f3)
    {
        marginLeft = f;
        marginRight = f1;
        marginTop = f2;
        marginBottom = f3;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.setMargins(f, f1, f2, f3))
            doclistener = (DocListener)iterator.next();

        return true;
    }

    public boolean newPage()
    {
        if(!open || close)
            return false;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.newPage())
            doclistener = (DocListener)iterator.next();

        return true;
    }

    public void setHeader(HeaderFooter headerfooter)
    {
        header = headerfooter;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.setHeader(headerfooter))
            doclistener = (DocListener)iterator.next();

    }

    public void resetHeader()
    {
        header = null;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.resetHeader())
            doclistener = (DocListener)iterator.next();

    }

    public void setFooter(HeaderFooter headerfooter)
    {
        footer = headerfooter;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.setFooter(headerfooter))
            doclistener = (DocListener)iterator.next();

    }

    public void resetFooter()
    {
        footer = null;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.resetFooter())
            doclistener = (DocListener)iterator.next();

    }

    public void resetPageCount()
    {
        pageN = 0;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.resetPageCount())
            doclistener = (DocListener)iterator.next();

    }

    public void setPageCount(int i)
    {
        pageN = i;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.setPageCount(i))
            doclistener = (DocListener)iterator.next();

    }

    public int getPageNumber()
    {
        return pageN;
    }

    public void close()
    {
        if(!close)
        {
            open = false;
            close = true;
        }
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.close())
            doclistener = (DocListener)iterator.next();

    }

    public boolean addHeader(String s, String s1)
    {
        try
        {
            return add(new Header(s, s1));
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    public boolean addTitle(String s)
    {
        try
        {
            return add(new Meta(1, s));
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    public boolean addSubject(String s)
    {
        try
        {
            return add(new Meta(2, s));
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    public boolean addKeywords(String s)
    {
        try
        {
            return add(new Meta(3, s));
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    public boolean addAuthor(String s)
    {
        try
        {
            return add(new Meta(4, s));
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    public boolean addCreator(String s)
    {
        try
        {
            return add(new Meta(7, s));
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    public boolean addProducer()
    {
        try
        {
            return add(new Meta(5, "iText by lowagie.com"));
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    public boolean addCreationDate()
    {
        try
        {
            SimpleDateFormat simpledateformat = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy");
            return add(new Meta(6, simpledateformat.format(new Date())));
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    public float leftMargin()
    {
        return marginLeft;
    }

    public float rightMargin()
    {
        return marginRight;
    }

    public float topMargin()
    {
        return marginTop;
    }

    public float bottomMargin()
    {
        return marginBottom;
    }

    public float left()
    {
        return pageSize.getLeft(marginLeft);
    }

    public float right()
    {
        return pageSize.getRight(marginRight);
    }

    public float top()
    {
        return pageSize.getTop(marginTop);
    }

    public float bottom()
    {
        return pageSize.getBottom(marginBottom);
    }

    public float left(float f)
    {
        return pageSize.getLeft(marginLeft + f);
    }

    public float right(float f)
    {
        return pageSize.getRight(marginRight + f);
    }

    public float top(float f)
    {
        return pageSize.getTop(marginTop + f);
    }

    public float bottom(float f)
    {
        return pageSize.getBottom(marginBottom + f);
    }

    public Rectangle getPageSize()
    {
        return pageSize;
    }

    public boolean isOpen()
    {
        return open;
    }

    public static final String getVersion()
    {
        return "iText 2.1.5 (by lowagie.com)";
    }

    public void setJavaScript_onLoad(String s)
    {
        javaScript_onLoad = s;
    }

    public String getJavaScript_onLoad()
    {
        return javaScript_onLoad;
    }

    public void setJavaScript_onUnLoad(String s)
    {
        javaScript_onUnLoad = s;
    }

    public String getJavaScript_onUnLoad()
    {
        return javaScript_onUnLoad;
    }

    public void setHtmlStyleClass(String s)
    {
        htmlStyleClass = s;
    }

    public String getHtmlStyleClass()
    {
        return htmlStyleClass;
    }

    public boolean setMarginMirroring(boolean flag)
    {
        marginMirroring = flag;
        DocListener doclistener;
        for(Iterator iterator = listeners.iterator(); iterator.hasNext(); doclistener.setMarginMirroring(flag))
            doclistener = (DocListener)iterator.next();

        return true;
    }

    public boolean isMarginMirroring()
    {
        return marginMirroring;
    }

    private static final String ITEXT_VERSION = "iText 2.1.5 (by lowagie.com)";
    public static boolean compress = true;
    public static boolean plainRandomAccess = false;
    public static float wmfFontCorrection = 0.86F;
    private ArrayList listeners;
    protected boolean open;
    protected boolean close;
    protected Rectangle pageSize;
    protected float marginLeft;
    protected float marginRight;
    protected float marginTop;
    protected float marginBottom;
    protected boolean marginMirroring;
    protected String javaScript_onLoad;
    protected String javaScript_onUnLoad;
    protected String htmlStyleClass;
    protected int pageN;
    protected HeaderFooter header;
    protected HeaderFooter footer;
    protected int chapternumber;

}
