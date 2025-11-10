// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.HyphenationEvent;
import java.util.*;

// Referenced classes of package com.lowagie.text:
//            Font, Chunk, Element, DocumentException, 
//            RtfElementInterface, TextElementArray, ElementListener, SpecialSymbol

public class Phrase extends ArrayList
    implements TextElementArray
{

    public Phrase()
    {
        this(16F);
    }

    public Phrase(Phrase phrase)
    {
        leading = (0.0F / 0.0F);
        hyphenation = null;
        addAll(phrase);
        leading = phrase.getLeading();
        font = phrase.getFont();
        setHyphenation(phrase.getHyphenation());
    }

    public Phrase(float f)
    {
        leading = (0.0F / 0.0F);
        hyphenation = null;
        leading = f;
        font = new Font();
    }

    public Phrase(Chunk chunk)
    {
        leading = (0.0F / 0.0F);
        hyphenation = null;
        super.add(chunk);
        font = chunk.getFont();
        setHyphenation(chunk.getHyphenation());
    }

    public Phrase(float f, Chunk chunk)
    {
        leading = (0.0F / 0.0F);
        hyphenation = null;
        leading = f;
        super.add(chunk);
        font = chunk.getFont();
        setHyphenation(chunk.getHyphenation());
    }

    public Phrase(String s)
    {
        this((0.0F / 0.0F), s, new Font());
    }

    public Phrase(String s, Font font1)
    {
        this((0.0F / 0.0F), s, font1);
    }

    public Phrase(float f, String s)
    {
        this(f, s, new Font());
    }

    public Phrase(float f, String s, Font font1)
    {
        leading = (0.0F / 0.0F);
        hyphenation = null;
        leading = f;
        font = font1;
        if(s != null && s.length() != 0)
            super.add(new Chunk(s, font1));
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            for(Iterator iterator = iterator(); iterator.hasNext(); elementlistener.add((Element)iterator.next()));
            return true;
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public int type()
    {
        return 11;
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
        return true;
    }

    public void add(int i, Object obj)
    {
        if(obj == null)
            return;
        try
        {
            Element element = (Element)obj;
            if(element.type() == 10)
            {
                Chunk chunk = (Chunk)element;
                if(!font.isStandardFont())
                    chunk.setFont(font.difference(chunk.getFont()));
                if(hyphenation != null)
                    chunk.setHyphenation(hyphenation);
                super.add(i, chunk);
            } else
            if(element.type() == 11 || element.type() == 17 || element.type() == 29 || element.type() == 22 || element.type() == 55 || element.type() == 50)
                super.add(i, element);
            else
                throw new ClassCastException(String.valueOf(element.type()));
        }
        catch(ClassCastException classcastexception)
        {
            throw new ClassCastException("Insertion of illegal Element: " + classcastexception.getMessage());
        }
    }

    public boolean add(Object obj)
    {
        if(obj == null)
            return false;
        if(obj instanceof String)
            return super.add(new Chunk((String)obj, font));
        if(obj instanceof RtfElementInterface)
            return super.add(obj);
        Element element = (Element)obj;
        element.type();
        JVM INSTR lookupswitch 10: default 241
    //                   10: 148
    //                   11: 157
    //                   12: 157
    //                   14: 235
    //                   17: 235
    //                   22: 235
    //                   23: 235
    //                   29: 235
    //                   50: 235
    //                   55: 235;
           goto _L1 _L2 _L3 _L3 _L4 _L4 _L4 _L4 _L4 _L4 _L4
_L2:
        return addChunk((Chunk)obj);
_L3:
        try
        {
            Phrase phrase = (Phrase)obj;
            boolean flag = true;
            for(Iterator iterator = phrase.iterator(); iterator.hasNext();)
            {
                Element element1 = (Element)iterator.next();
                if(element1 instanceof Chunk)
                    flag &= addChunk((Chunk)element1);
                else
                    flag &= add(element1);
            }

            return flag;
        }
        catch(ClassCastException classcastexception)
        {
            throw new ClassCastException("Insertion of illegal Element: " + classcastexception.getMessage());
        }
_L4:
        return super.add(obj);
_L1:
        throw new ClassCastException(String.valueOf(element.type()));
    }

    public boolean addAll(Collection collection)
    {
        for(Iterator iterator = collection.iterator(); iterator.hasNext(); add(iterator.next()));
        return true;
    }

    protected boolean addChunk(Chunk chunk)
    {
        Font font1 = chunk.getFont();
        String s = chunk.getContent();
        if(font != null && !font.isStandardFont())
            font1 = font.difference(chunk.getFont());
        if(size() > 0 && !chunk.hasAttributes())
            try
            {
                Chunk chunk1 = (Chunk)get(size() - 1);
                if(!chunk1.hasAttributes() && (font1 == null || font1.compareTo(chunk1.getFont()) == 0) && !"".equals(chunk1.getContent().trim()) && !"".equals(s.trim()))
                {
                    chunk1.append(s);
                    return true;
                }
            }
            catch(ClassCastException classcastexception) { }
        Chunk chunk2 = new Chunk(s, font1);
        chunk2.setAttributes(chunk.getAttributes());
        if(chunk2.getHyphenation() == null)
            chunk2.setHyphenation(hyphenation);
        return super.add(chunk2);
    }

    protected void addSpecial(Object obj)
    {
        super.add(obj);
    }

    public void setLeading(float f)
    {
        leading = f;
    }

    public void setFont(Font font1)
    {
        font = font1;
    }

    public float getLeading()
    {
        if(Float.isNaN(leading) && font != null)
            return font.getCalculatedLeading(1.5F);
        else
            return leading;
    }

    public boolean hasLeading()
    {
        return !Float.isNaN(leading);
    }

    public Font getFont()
    {
        return font;
    }

    public String getContent()
    {
        StringBuffer stringbuffer = new StringBuffer();
        for(Iterator iterator = getChunks().iterator(); iterator.hasNext(); stringbuffer.append(iterator.next().toString()));
        return stringbuffer.toString();
    }

    public boolean isEmpty()
    {
        switch(size())
        {
        case 0: // '\0'
            return true;

        case 1: // '\001'
            Element element = (Element)get(0);
            return element.type() == 10 && ((Chunk)element).isEmpty();
        }
        return false;
    }

    public HyphenationEvent getHyphenation()
    {
        return hyphenation;
    }

    public void setHyphenation(HyphenationEvent hyphenationevent)
    {
        hyphenation = hyphenationevent;
    }

    private Phrase(boolean flag)
    {
        leading = (0.0F / 0.0F);
        hyphenation = null;
    }

    public static final Phrase getInstance(String s)
    {
        return getInstance(16, s, new Font());
    }

    public static final Phrase getInstance(int i, String s)
    {
        return getInstance(i, s, new Font());
    }

    public static final Phrase getInstance(int i, String s, Font font1)
    {
        Phrase phrase = new Phrase(true);
        phrase.setLeading(i);
        phrase.font = font1;
        int j;
        if(font1.getFamily() != 3 && font1.getFamily() != 4 && font1.getBaseFont() == null)
            while((j = SpecialSymbol.index(s)) > -1) 
            {
                if(j > 0)
                {
                    String s1 = s.substring(0, j);
                    phrase.add(new Chunk(s1, font1));
                    s = s.substring(j);
                }
                Font font2 = new Font(3, font1.getSize(), font1.getStyle(), font1.getColor());
                StringBuffer stringbuffer = new StringBuffer();
                stringbuffer.append(SpecialSymbol.getCorrespondingSymbol(s.charAt(0)));
                for(s = s.substring(1); SpecialSymbol.index(s) == 0; s = s.substring(1))
                    stringbuffer.append(SpecialSymbol.getCorrespondingSymbol(s.charAt(0)));

                phrase.add(new Chunk(stringbuffer.toString(), font2));
            }
        if(s != null && s.length() != 0)
            phrase.add(new Chunk(s, font1));
        return phrase;
    }

    private static final long serialVersionUID = 0x24afef48d9796e47L;
    protected float leading;
    protected Font font;
    protected HyphenationEvent hyphenation;
}
