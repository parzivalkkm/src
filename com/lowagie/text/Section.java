// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.util.*;

// Referenced classes of package com.lowagie.text:
//            Paragraph, Element, DocumentException, MarkedSection, 
//            MarkedObject, Chunk, TextElementArray, LargeElement, 
//            ElementListener

public class Section extends ArrayList
    implements TextElementArray, LargeElement
{

    protected Section()
    {
        numberStyle = 0;
        bookmarkOpen = true;
        triggerNewPage = false;
        subsections = 0;
        numbers = null;
        complete = true;
        addedCompletely = false;
        notAddedYet = true;
        title = new Paragraph();
        numberDepth = 1;
    }

    protected Section(Paragraph paragraph, int i)
    {
        numberStyle = 0;
        bookmarkOpen = true;
        triggerNewPage = false;
        subsections = 0;
        numbers = null;
        complete = true;
        addedCompletely = false;
        notAddedYet = true;
        numberDepth = i;
        title = paragraph;
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            Element element;
            for(Iterator iterator = iterator(); iterator.hasNext(); elementlistener.add(element))
                element = (Element)iterator.next();

            return true;
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public int type()
    {
        return 13;
    }

    public boolean isChapter()
    {
        return type() == 16;
    }

    public boolean isSection()
    {
        return type() == 13;
    }

    public ArrayList getChunks()
    {
        ArrayList arraylist = new ArrayList();
        for(Iterator iterator = iterator(); iterator.hasNext(); arraylist.addAll(((Element)iterator.next()).getChunks()));
        return arraylist;
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return false;
    }

    public void add(int i, Object obj)
    {
        if(isAddedCompletely())
            throw new IllegalStateException("This LargeElement has already been added to the Document.");
        try
        {
            Element element = (Element)obj;
            if(element.isNestable())
                super.add(i, element);
            else
                throw new ClassCastException("You can't add a " + element.getClass().getName() + " to a Section.");
        }
        catch(ClassCastException classcastexception)
        {
            throw new ClassCastException("Insertion of illegal Element: " + classcastexception.getMessage());
        }
    }

    public boolean add(Object obj)
    {
        if(isAddedCompletely())
            throw new IllegalStateException("This LargeElement has already been added to the Document.");
        Element element;
        MarkedSection markedsection;
        Section section1;
        try
        {
            element = (Element)obj;
            if(element.type() == 13)
            {
                Section section = (Section)obj;
                section.setNumbers(++subsections, numbers);
                return super.add(section);
            }
        }
        catch(ClassCastException classcastexception)
        {
            throw new ClassCastException("Insertion of illegal Element: " + classcastexception.getMessage());
        }
        if((obj instanceof MarkedSection) && ((MarkedObject)obj).element.type() == 13)
        {
            markedsection = (MarkedSection)obj;
            section1 = (Section)markedsection.element;
            section1.setNumbers(++subsections, numbers);
            return super.add(markedsection);
        }
        if(element.isNestable())
            return super.add(obj);
        throw new ClassCastException("You can't add a " + element.getClass().getName() + " to a Section.");
    }

    public boolean addAll(Collection collection)
    {
        for(Iterator iterator = collection.iterator(); iterator.hasNext(); add(iterator.next()));
        return true;
    }

    public Section addSection(float f, Paragraph paragraph, int i)
    {
        if(isAddedCompletely())
        {
            throw new IllegalStateException("This LargeElement has already been added to the Document.");
        } else
        {
            Section section = new Section(paragraph, i);
            section.setIndentation(f);
            add(section);
            return section;
        }
    }

    public Section addSection(float f, Paragraph paragraph)
    {
        return addSection(f, paragraph, numberDepth + 1);
    }

    public Section addSection(Paragraph paragraph, int i)
    {
        return addSection(0.0F, paragraph, i);
    }

    public MarkedSection addMarkedSection()
    {
        MarkedSection markedsection = new MarkedSection(new Section(null, numberDepth + 1));
        add(markedsection);
        return markedsection;
    }

    public Section addSection(Paragraph paragraph)
    {
        return addSection(0.0F, paragraph, numberDepth + 1);
    }

    public Section addSection(float f, String s, int i)
    {
        return addSection(f, new Paragraph(s), i);
    }

    public Section addSection(String s, int i)
    {
        return addSection(new Paragraph(s), i);
    }

    public Section addSection(float f, String s)
    {
        return addSection(f, new Paragraph(s));
    }

    public Section addSection(String s)
    {
        return addSection(new Paragraph(s));
    }

    public void setTitle(Paragraph paragraph)
    {
        title = paragraph;
    }

    public Paragraph getTitle()
    {
        return constructTitle(title, numbers, numberDepth, numberStyle);
    }

    public static Paragraph constructTitle(Paragraph paragraph, ArrayList arraylist, int i, int j)
    {
        if(paragraph == null)
            return null;
        int k = Math.min(arraylist.size(), i);
        if(k < 1)
            return paragraph;
        StringBuffer stringbuffer = new StringBuffer(" ");
        for(int l = 0; l < k; l++)
        {
            stringbuffer.insert(0, ".");
            stringbuffer.insert(0, ((Integer)arraylist.get(l)).intValue());
        }

        if(j == 1)
            stringbuffer.deleteCharAt(stringbuffer.length() - 2);
        Paragraph paragraph1 = new Paragraph(paragraph);
        paragraph1.add(0, new Chunk(stringbuffer.toString(), paragraph.getFont()));
        return paragraph1;
    }

    public void setNumberDepth(int i)
    {
        numberDepth = i;
    }

    public int getNumberDepth()
    {
        return numberDepth;
    }

    public void setNumberStyle(int i)
    {
        numberStyle = i;
    }

    public int getNumberStyle()
    {
        return numberStyle;
    }

    public void setIndentationLeft(float f)
    {
        indentationLeft = f;
    }

    public float getIndentationLeft()
    {
        return indentationLeft;
    }

    public void setIndentationRight(float f)
    {
        indentationRight = f;
    }

    public float getIndentationRight()
    {
        return indentationRight;
    }

    public void setIndentation(float f)
    {
        indentation = f;
    }

    public float getIndentation()
    {
        return indentation;
    }

    public void setBookmarkOpen(boolean flag)
    {
        bookmarkOpen = flag;
    }

    public boolean isBookmarkOpen()
    {
        return bookmarkOpen;
    }

    public void setTriggerNewPage(boolean flag)
    {
        triggerNewPage = flag;
    }

    public boolean isTriggerNewPage()
    {
        return triggerNewPage && notAddedYet;
    }

    public void setBookmarkTitle(String s)
    {
        bookmarkTitle = s;
    }

    public Paragraph getBookmarkTitle()
    {
        if(bookmarkTitle == null)
            return getTitle();
        else
            return new Paragraph(bookmarkTitle);
    }

    public void setChapterNumber(int i)
    {
        numbers.set(numbers.size() - 1, new Integer(i));
        Iterator iterator = iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object obj = iterator.next();
            if(obj instanceof Section)
                ((Section)obj).setChapterNumber(i);
        } while(true);
    }

    public int getDepth()
    {
        return numbers.size();
    }

    private void setNumbers(int i, ArrayList arraylist)
    {
        numbers = new ArrayList();
        numbers.add(new Integer(i));
        numbers.addAll(arraylist);
    }

    public boolean isNotAddedYet()
    {
        return notAddedYet;
    }

    public void setNotAddedYet(boolean flag)
    {
        notAddedYet = flag;
    }

    protected boolean isAddedCompletely()
    {
        return addedCompletely;
    }

    protected void setAddedCompletely(boolean flag)
    {
        addedCompletely = flag;
    }

    public void flushContent()
    {
        setNotAddedYet(false);
        title = null;
        for(Iterator iterator = iterator(); iterator.hasNext(); iterator.remove())
        {
            Element element = (Element)iterator.next();
            if(!(element instanceof Section))
                continue;
            Section section = (Section)element;
            if(!section.isComplete() && size() == 1)
            {
                section.flushContent();
                return;
            }
            section.setAddedCompletely(true);
        }

    }

    public boolean isComplete()
    {
        return complete;
    }

    public void setComplete(boolean flag)
    {
        complete = flag;
    }

    public void newPage()
    {
        add(Chunk.NEXTPAGE);
    }

    public static final int NUMBERSTYLE_DOTTED = 0;
    public static final int NUMBERSTYLE_DOTTED_WITHOUT_FINAL_DOT = 1;
    private static final long serialVersionUID = 0x2e21d558d8a63c0bL;
    protected Paragraph title;
    protected String bookmarkTitle;
    protected int numberDepth;
    protected int numberStyle;
    protected float indentationLeft;
    protected float indentationRight;
    protected float indentation;
    protected boolean bookmarkOpen;
    protected boolean triggerNewPage;
    protected int subsections;
    protected ArrayList numbers;
    protected boolean complete;
    protected boolean addedCompletely;
    protected boolean notAddedYet;
}
