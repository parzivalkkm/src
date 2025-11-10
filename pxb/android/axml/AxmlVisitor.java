// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AxmlVisitor.java

package pxb.android.axml;


// Referenced classes of package pxb.android.axml:
//            NodeVisitor

public class AxmlVisitor extends NodeVisitor
{

    public AxmlVisitor()
    {
    }

    public AxmlVisitor(NodeVisitor av)
    {
        super(av);
    }

    public void ns(String prefix, String uri, int ln)
    {
        if(nv != null && (nv instanceof AxmlVisitor))
            ((AxmlVisitor)nv).ns(prefix, uri, ln);
    }
}
