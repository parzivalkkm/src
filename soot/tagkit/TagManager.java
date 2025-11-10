// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TagManager.java

package soot.tagkit;

import soot.G;
import soot.Singletons;

// Referenced classes of package soot.tagkit:
//            StdTagPrinter, Tag, TagPrinter

public class TagManager
{

    public TagManager(soot.Singletons.Global g)
    {
        tagPrinter = new StdTagPrinter();
    }

    public static TagManager v()
    {
        return G.v().soot_tagkit_TagManager();
    }

    public Tag getTagFor(String tagName)
    {
        try
        {
            Class cc = Class.forName((new StringBuilder()).append("soot.tagkit.").append(tagName).toString());
            return (Tag)cc.newInstance();
        }
        catch(ClassNotFoundException e)
        {
            return null;
        }
        catch(IllegalAccessException e)
        {
            throw new RuntimeException();
        }
        catch(InstantiationException e)
        {
            throw new RuntimeException(e.toString());
        }
    }

    public void setTagPrinter(TagPrinter p)
    {
        tagPrinter = p;
    }

    public String print(String aClassName, String aFieldOrMtdSignature, Tag aTag)
    {
        return tagPrinter.print(aClassName, aFieldOrMtdSignature, aTag);
    }

    private TagPrinter tagPrinter;
}
