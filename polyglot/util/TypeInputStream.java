// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeInputStream.java

package polyglot.util;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import polyglot.main.Report;
import polyglot.types.*;

// Referenced classes of package polyglot.util:
//            IdentityKey, Enum

public class TypeInputStream extends ObjectInputStream
{

    public TypeInputStream(InputStream in, TypeSystem ts)
        throws IOException
    {
        super(in);
        enableResolveObject(true);
        this.ts = ts;
        cache = new HashMap();
    }

    public TypeSystem getTypeSystem()
    {
        return ts;
    }

    protected Object resolveObject(Object o)
    {
        String s = "";
        if(Report.should_report("serialize", 2))
            try
            {
                s = o.toString();
            }
            catch(NullPointerException e)
            {
                s = "<NullPointerException thrown>";
            }
        if(o instanceof PlaceHolder)
        {
            Object k = new IdentityKey(o);
            TypeObject t = (TypeObject)cache.get(k);
            if(t == null)
            {
                t = ((PlaceHolder)o).resolve(ts);
                cache.put(k, t);
            }
            if(Report.should_report("serialize", 2))
                Report.report(2, "- Resolving " + s + " : " + o.getClass() + " to " + t + " : " + t.getClass());
            return t;
        }
        if(o instanceof Enum)
        {
            if(Report.should_report("serialize", 2))
                Report.report(2, "- Interning " + s + " : " + o.getClass());
            return ((Enum)o).intern();
        }
        if(Report.should_report("serialize", 2))
            Report.report(2, "- " + s + " : " + o.getClass());
        return o;
    }

    protected TypeSystem ts;
    protected Map cache;
}
