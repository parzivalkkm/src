// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.factories.RomanAlphabetFactory;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text:
//            Chunk, Element, DocumentException, ListItem, 
//            TextElementArray, ElementListener

public class List
    implements TextElementArray
{

    public List()
    {
        this(false, false);
    }

    public List(float f)
    {
        list = new ArrayList();
        numbered = false;
        lettered = false;
        lowercase = false;
        autoindent = false;
        alignindent = false;
        first = 1;
        symbol = new Chunk("- ");
        preSymbol = "";
        postSymbol = ". ";
        indentationLeft = 0.0F;
        indentationRight = 0.0F;
        symbolIndent = 0.0F;
        symbolIndent = f;
    }

    public List(boolean flag)
    {
        this(flag, false);
    }

    public List(boolean flag, boolean flag1)
    {
        list = new ArrayList();
        numbered = false;
        lettered = false;
        lowercase = false;
        autoindent = false;
        alignindent = false;
        first = 1;
        symbol = new Chunk("- ");
        preSymbol = "";
        postSymbol = ". ";
        indentationLeft = 0.0F;
        indentationRight = 0.0F;
        symbolIndent = 0.0F;
        numbered = flag;
        lettered = flag1;
        autoindent = true;
        alignindent = true;
    }

    public List(boolean flag, float f)
    {
        this(flag, false, f);
    }

    public List(boolean flag, boolean flag1, float f)
    {
        list = new ArrayList();
        numbered = false;
        lettered = false;
        lowercase = false;
        autoindent = false;
        alignindent = false;
        first = 1;
        symbol = new Chunk("- ");
        preSymbol = "";
        postSymbol = ". ";
        indentationLeft = 0.0F;
        indentationRight = 0.0F;
        symbolIndent = 0.0F;
        numbered = flag;
        lettered = flag1;
        symbolIndent = f;
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            for(Iterator iterator = list.iterator(); iterator.hasNext(); elementlistener.add((Element)iterator.next()));
            return true;
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public int type()
    {
        return 14;
    }

    public ArrayList getChunks()
    {
        ArrayList arraylist = new ArrayList();
        for(Iterator iterator = list.iterator(); iterator.hasNext(); arraylist.addAll(((Element)iterator.next()).getChunks()));
        return arraylist;
    }

    public boolean add(Object obj)
    {
        if(obj instanceof ListItem)
        {
            ListItem listitem = (ListItem)obj;
            if(numbered || lettered)
            {
                Chunk chunk = new Chunk(preSymbol, symbol.getFont());
                int i = first + list.size();
                if(lettered)
                    chunk.append(RomanAlphabetFactory.getString(i, lowercase));
                else
                    chunk.append(String.valueOf(i));
                chunk.append(postSymbol);
                listitem.setListSymbol(chunk);
            } else
            {
                listitem.setListSymbol(symbol);
            }
            listitem.setIndentationLeft(symbolIndent, autoindent);
            listitem.setIndentationRight(0.0F);
            return list.add(listitem);
        }
        if(obj instanceof List)
        {
            List list1 = (List)obj;
            list1.setIndentationLeft(list1.getIndentationLeft() + symbolIndent);
            first--;
            return list.add(list1);
        }
        if(obj instanceof String)
            return add(new ListItem((String)obj));
        else
            return false;
    }

    public void normalizeIndentation()
    {
        float f = 0.0F;
        Iterator iterator = list.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Element element = (Element)iterator.next();
            if(element instanceof ListItem)
                f = Math.max(f, ((ListItem)element).getIndentationLeft());
        } while(true);
        iterator = list.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Element element1 = (Element)iterator.next();
            if(element1 instanceof ListItem)
                ((ListItem)element1).setIndentationLeft(f);
        } while(true);
    }

    public void setNumbered(boolean flag)
    {
        numbered = flag;
    }

    public void setLettered(boolean flag)
    {
        lettered = flag;
    }

    public void setLowercase(boolean flag)
    {
        lowercase = flag;
    }

    public void setAutoindent(boolean flag)
    {
        autoindent = flag;
    }

    public void setAlignindent(boolean flag)
    {
        alignindent = flag;
    }

    public void setFirst(int i)
    {
        first = i;
    }

    public void setListSymbol(Chunk chunk)
    {
        symbol = chunk;
    }

    public void setListSymbol(String s)
    {
        symbol = new Chunk(s);
    }

    public void setIndentationLeft(float f)
    {
        indentationLeft = f;
    }

    public void setIndentationRight(float f)
    {
        indentationRight = f;
    }

    public void setSymbolIndent(float f)
    {
        symbolIndent = f;
    }

    public ArrayList getItems()
    {
        return list;
    }

    public int size()
    {
        return list.size();
    }

    public boolean isEmpty()
    {
        return list.isEmpty();
    }

    public float getTotalLeading()
    {
        if(list.size() < 1)
        {
            return -1F;
        } else
        {
            ListItem listitem = (ListItem)list.get(0);
            return listitem.getTotalLeading();
        }
    }

    public boolean isNumbered()
    {
        return numbered;
    }

    public boolean isLettered()
    {
        return lettered;
    }

    public boolean isLowercase()
    {
        return lowercase;
    }

    public boolean isAutoindent()
    {
        return autoindent;
    }

    public boolean isAlignindent()
    {
        return alignindent;
    }

    public int getFirst()
    {
        return first;
    }

    public Chunk getSymbol()
    {
        return symbol;
    }

    public float getIndentationLeft()
    {
        return indentationLeft;
    }

    public float getIndentationRight()
    {
        return indentationRight;
    }

    public float getSymbolIndent()
    {
        return symbolIndent;
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return true;
    }

    public String getPostSymbol()
    {
        return postSymbol;
    }

    public void setPostSymbol(String s)
    {
        postSymbol = s;
    }

    public String getPreSymbol()
    {
        return preSymbol;
    }

    public void setPreSymbol(String s)
    {
        preSymbol = s;
    }

    public static final boolean ORDERED = true;
    public static final boolean UNORDERED = false;
    public static final boolean NUMERICAL = false;
    public static final boolean ALPHABETICAL = true;
    public static final boolean UPPERCASE = false;
    public static final boolean LOWERCASE = true;
    protected ArrayList list;
    protected boolean numbered;
    protected boolean lettered;
    protected boolean lowercase;
    protected boolean autoindent;
    protected boolean alignindent;
    protected int first;
    protected Chunk symbol;
    protected String preSymbol;
    protected String postSymbol;
    protected float indentationLeft;
    protected float indentationRight;
    protected float symbolIndent;
}
