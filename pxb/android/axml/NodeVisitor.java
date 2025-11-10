// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeVisitor.java

package pxb.android.axml;


public abstract class NodeVisitor
{

    public NodeVisitor()
    {
    }

    public NodeVisitor(NodeVisitor nv)
    {
        this.nv = nv;
    }

    public void attr(String ns, String name, int resourceId, int type, Object obj)
    {
        if(nv != null)
            nv.attr(ns, name, resourceId, type, obj);
    }

    public NodeVisitor child(String ns, String name)
    {
        if(nv != null)
            return nv.child(ns, name);
        else
            return null;
    }

    public void end()
    {
        if(nv != null)
            nv.end();
    }

    public void line(int ln)
    {
        if(nv != null)
            nv.line(ln);
    }

    public void text(int lineNumber, String value)
    {
        if(nv != null)
            nv.text(lineNumber, value);
    }

    public static final int TYPE_FIRST_INT = 16;
    public static final int TYPE_INT_BOOLEAN = 18;
    public static final int TYPE_INT_HEX = 17;
    public static final int TYPE_REFERENCE = 1;
    public static final int TYPE_STRING = 3;
    protected NodeVisitor nv;
}
