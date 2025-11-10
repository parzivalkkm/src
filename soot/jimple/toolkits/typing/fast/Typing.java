// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Typing.java

package soot.jimple.toolkits.typing.fast;

import java.util.*;
import soot.Local;
import soot.Type;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            BottomType

public class Typing
{

    public Typing(Collection vs)
    {
        map = new HashMap(vs.size());
    }

    public Typing(Typing tg)
    {
        map = new HashMap(tg.map);
    }

    public Map getMap()
    {
        return map;
    }

    public Type get(Local v)
    {
        Type t = (Type)map.get(v);
        return ((Type) (t != null ? t : BottomType.v()));
    }

    public Type set(Local v, Type t)
    {
        return (t instanceof BottomType) ? null : (Type)map.put(v, t);
    }

    public Collection getAllLocals()
    {
        return map.keySet();
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext(); sb.append(','))
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
            sb.append(e.getKey());
            sb.append(':');
            sb.append(e.getValue());
        }

        sb.append('}');
        return sb.toString();
    }

    protected HashMap map;
}
