// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StdTagPrinter.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            TagPrinter, Tag

public class StdTagPrinter
    implements TagPrinter
{

    public StdTagPrinter()
    {
    }

    public String print(String aClassName, String aFieldOrMtdSignature, Tag aTag)
    {
        return aTag.toString();
    }
}
