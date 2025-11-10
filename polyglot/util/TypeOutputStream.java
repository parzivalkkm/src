// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeOutputStream.java

package polyglot.util;

import java.io.*;
import java.util.*;
import polyglot.main.Report;
import polyglot.types.*;

// Referenced classes of package polyglot.util:
//            IdentityKey

public class TypeOutputStream extends ObjectOutputStream
{

    public TypeOutputStream(OutputStream out, TypeSystem ts, Type root)
        throws IOException
    {
        super(out);
        this.ts = ts;
        roots = ts.getTypeEncoderRootSet(root);
        placeHolders = new HashMap();
        if(Report.should_report("serialize", 2))
            Report.report(2, "Began TypeOutputStream with roots: " + roots);
        enableReplaceObject(true);
    }

    protected Object placeHolder(TypeObject o)
    {
        Object k = new IdentityKey(o);
        Object p = placeHolders.get(k);
        if(p == null)
        {
            p = ts.placeHolder(o, roots);
            placeHolders.put(k, p);
        }
        return p;
    }

    protected Object replaceObject(Object o)
        throws IOException
    {
        if(roots.contains(o))
        {
            if(Report.should_report("serialize", 2))
                Report.report(2, "+ In roots: " + o + " : " + o.getClass());
            return o;
        }
        if(o instanceof TypeObject)
        {
            Object r = placeHolder((TypeObject)o);
            if(Report.should_report("serialize", 2))
                if(r != o)
                    Report.report(2, "+ Replacing: " + o + " : " + o.getClass() + " with " + r);
                else
                    Report.report(2, "+ " + o + " : " + o.getClass());
            return r;
        }
        if(Report.should_report("serialize", 2))
            Report.report(2, "+ " + o + " : " + o.getClass());
        return o;
    }

    protected TypeSystem ts;
    protected Set roots;
    protected Map placeHolders;
}
