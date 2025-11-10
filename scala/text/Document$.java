// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;


// Referenced classes of package scala.text:
//            DocNil$, DocBreak$, DocText, DocGroup, 
//            DocNest, Document

public final class Document$
{

    public DocNil$ empty()
    {
        return DocNil$.MODULE$;
    }

    public DocBreak$ _mthbreak()
    {
        return DocBreak$.MODULE$;
    }

    public Document text(String s)
    {
        return new DocText(s);
    }

    public Document group(Document d)
    {
        return new DocGroup(d);
    }

    public Document nest(int i, Document d)
    {
        return new DocNest(i, d);
    }

    private Document$()
    {
    }

    public static final Document$ MODULE$ = this;

    static 
    {
        new Document$();
    }
}
