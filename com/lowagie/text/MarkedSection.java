// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text:
//            MarkedObject, Section, Element, DocumentException, 
//            Paragraph, ElementListener

public class MarkedSection extends MarkedObject
{

    public MarkedSection(Section section)
    {
        title = null;
        if(section.title != null)
        {
            title = new MarkedObject(section.title);
            section.setTitle(null);
        }
        element = section;
    }

    public void add(int i, Object obj)
    {
        ((Section)element).add(i, obj);
    }

    public boolean add(Object obj)
    {
        return ((Section)element).add(obj);
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            Element element;
            for(Iterator iterator = ((Section)this.element).iterator(); iterator.hasNext(); elementlistener.add(element))
                element = (Element)iterator.next();

            return true;
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public boolean addAll(Collection collection)
    {
        return ((Section)element).addAll(collection);
    }

    public MarkedSection addSection(float f, int i)
    {
        MarkedSection markedsection = ((Section)element).addMarkedSection();
        markedsection.setIndentation(f);
        markedsection.setNumberDepth(i);
        return markedsection;
    }

    public MarkedSection addSection(float f)
    {
        MarkedSection markedsection = ((Section)element).addMarkedSection();
        markedsection.setIndentation(f);
        return markedsection;
    }

    public MarkedSection addSection(int i)
    {
        MarkedSection markedsection = ((Section)element).addMarkedSection();
        markedsection.setNumberDepth(i);
        return markedsection;
    }

    public MarkedSection addSection()
    {
        return ((Section)element).addMarkedSection();
    }

    public void setTitle(MarkedObject markedobject)
    {
        if(markedobject.element instanceof Paragraph)
            title = markedobject;
    }

    public MarkedObject getTitle()
    {
        Paragraph paragraph = Section.constructTitle((Paragraph)title.element, ((Section)element).numbers, ((Section)element).numberDepth, ((Section)element).numberStyle);
        MarkedObject markedobject = new MarkedObject(paragraph);
        markedobject.markupAttributes = title.markupAttributes;
        return markedobject;
    }

    public void setNumberDepth(int i)
    {
        ((Section)element).setNumberDepth(i);
    }

    public void setIndentationLeft(float f)
    {
        ((Section)element).setIndentationLeft(f);
    }

    public void setIndentationRight(float f)
    {
        ((Section)element).setIndentationRight(f);
    }

    public void setIndentation(float f)
    {
        ((Section)element).setIndentation(f);
    }

    public void setBookmarkOpen(boolean flag)
    {
        ((Section)element).setBookmarkOpen(flag);
    }

    public void setTriggerNewPage(boolean flag)
    {
        ((Section)element).setTriggerNewPage(flag);
    }

    public void setBookmarkTitle(String s)
    {
        ((Section)element).setBookmarkTitle(s);
    }

    public void newPage()
    {
        ((Section)element).newPage();
    }

    protected MarkedObject title;
}
