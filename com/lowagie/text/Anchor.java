// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text:
//            Phrase, Chunk, DocumentException, ElementListener, 
//            Font

public class Anchor extends Phrase
{

    public Anchor()
    {
        super(16F);
        name = null;
        reference = null;
    }

    public Anchor(float f)
    {
        super(f);
        name = null;
        reference = null;
    }

    public Anchor(Chunk chunk)
    {
        super(chunk);
        name = null;
        reference = null;
    }

    public Anchor(String s)
    {
        super(s);
        name = null;
        reference = null;
    }

    public Anchor(String s, Font font)
    {
        super(s, font);
        name = null;
        reference = null;
    }

    public Anchor(float f, Chunk chunk)
    {
        super(f, chunk);
        name = null;
        reference = null;
    }

    public Anchor(float f, String s)
    {
        super(f, s);
        name = null;
        reference = null;
    }

    public Anchor(float f, String s, Font font)
    {
        super(f, s, font);
        name = null;
        reference = null;
    }

    public Anchor(Phrase phrase)
    {
        super(phrase);
        name = null;
        reference = null;
        if(phrase instanceof Anchor)
        {
            Anchor anchor = (Anchor)phrase;
            setName(anchor.name);
            setReference(anchor.reference);
        }
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            Iterator iterator = getChunks().iterator();
            boolean flag = reference != null && reference.startsWith("#");
            boolean flag1 = true;
            Chunk chunk;
            for(; iterator.hasNext(); elementlistener.add(chunk))
            {
                chunk = (Chunk)iterator.next();
                if(name != null && flag1 && !chunk.isEmpty())
                {
                    chunk.setLocalDestination(name);
                    flag1 = false;
                }
                if(flag)
                    chunk.setLocalGoto(reference.substring(1));
            }

            return true;
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public ArrayList getChunks()
    {
        ArrayList arraylist = new ArrayList();
        Iterator iterator = iterator();
        boolean flag = reference != null && reference.startsWith("#");
        boolean flag1 = true;
        Chunk chunk;
        for(; iterator.hasNext(); arraylist.add(chunk))
        {
            chunk = (Chunk)iterator.next();
            if(name != null && flag1 && !chunk.isEmpty())
            {
                chunk.setLocalDestination(name);
                flag1 = false;
            }
            if(flag)
            {
                chunk.setLocalGoto(reference.substring(1));
                continue;
            }
            if(reference != null)
                chunk.setAnchor(reference);
        }

        return arraylist;
    }

    public int type()
    {
        return 17;
    }

    public void setName(String s)
    {
        name = s;
    }

    public void setReference(String s)
    {
        reference = s;
    }

    public String getName()
    {
        return name;
    }

    public String getReference()
    {
        return reference;
    }

    public URL getUrl()
    {
        try
        {
            return new URL(reference);
        }
        catch(MalformedURLException malformedurlexception)
        {
            return null;
        }
    }

    private static final long serialVersionUID = 0xf42c192fe1186451L;
    protected String name;
    protected String reference;
}
