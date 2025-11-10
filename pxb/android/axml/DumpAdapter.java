// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DumpAdapter.java

package pxb.android.axml;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package pxb.android.axml:
//            AxmlVisitor, ValueWrapper, NodeVisitor

public class DumpAdapter extends AxmlVisitor
{

    public DumpAdapter()
    {
        this(null);
    }

    public DumpAdapter(NodeVisitor nv)
    {
        this(nv, 0, ((Map) (new HashMap())));
    }

    public DumpAdapter(NodeVisitor nv, int x, Map nses)
    {
        super(nv);
        deep = x;
        this.nses = nses;
    }

    public void attr(String ns, String name, int resourceId, int type, Object obj)
    {
        for(int i = 0; i < deep; i++)
            System.out.print("  ");

        if(ns != null)
            System.out.print(String.format("%s:", new Object[] {
                getPrefix(ns)
            }));
        System.out.print(name);
        if(resourceId != -1)
            System.out.print(String.format("(%08x)", new Object[] {
                Integer.valueOf(resourceId)
            }));
        if(obj instanceof String)
            System.out.print(String.format("=[%08x]\"%s\"", new Object[] {
                Integer.valueOf(type), obj
            }));
        else
        if(obj instanceof Boolean)
            System.out.print(String.format("=[%08x]\"%b\"", new Object[] {
                Integer.valueOf(type), obj
            }));
        else
        if(obj instanceof ValueWrapper)
        {
            ValueWrapper w = (ValueWrapper)obj;
            System.out.print(String.format("=[%08x]@%08x, raw: \"%s\"", new Object[] {
                Integer.valueOf(type), Integer.valueOf(w.ref), w.raw
            }));
        } else
        if(type == 1)
            System.out.print(String.format("=[%08x]@%08x", new Object[] {
                Integer.valueOf(type), obj
            }));
        else
            System.out.print(String.format("=[%08x]%08x", new Object[] {
                Integer.valueOf(type), obj
            }));
        System.out.println();
        super.attr(ns, name, resourceId, type, obj);
    }

    public NodeVisitor child(String ns, String name)
    {
        for(int i = 0; i < deep; i++)
            System.out.print("  ");

        System.out.print("<");
        if(ns != null)
            System.out.print((new StringBuilder()).append(getPrefix(ns)).append(":").toString());
        System.out.println(name);
        NodeVisitor nv = super.child(ns, name);
        if(nv != null)
            return new DumpAdapter(nv, deep + 1, nses);
        else
            return null;
    }

    protected String getPrefix(String uri)
    {
        if(nses != null)
        {
            String prefix = (String)nses.get(uri);
            if(prefix != null)
                return prefix;
        }
        return uri;
    }

    public void ns(String prefix, String uri, int ln)
    {
        System.out.println((new StringBuilder()).append(prefix).append("=").append(uri).toString());
        nses.put(uri, prefix);
        super.ns(prefix, uri, ln);
    }

    public void text(int ln, String value)
    {
        for(int i = 0; i < deep + 1; i++)
            System.out.print("  ");

        System.out.print("T: ");
        System.out.println(value);
        super.text(ln, value);
    }

    protected int deep;
    protected Map nses;
}
