// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultLocalCreation.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import soot.Local;
import soot.Type;
import soot.jimple.Jimple;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            LocalCreation

public class DefaultLocalCreation extends LocalCreation
{

    public DefaultLocalCreation(Collection locals)
    {
        this(locals, "soot");
    }

    public DefaultLocalCreation(Collection locals, String prefix)
    {
        super(locals, prefix);
        this.locals = new HashSet(locals.size());
        Local l;
        for(Iterator iterator = locals.iterator(); iterator.hasNext(); this.locals.add(l.getName()))
            l = (Local)iterator.next();

        counter = 0;
    }

    public Local newLocal(Type type)
    {
        return newLocal(prefix, type);
    }

    public Local newLocal(String prefix, Type type)
    {
        int suffix;
        for(suffix = prefix.equals(this.prefix) ? counter : 0; locals.contains((new StringBuilder()).append(prefix).append(suffix).toString()); suffix++);
        if(prefix.equals(this.prefix))
            counter = suffix + 1;
        String newName = (new StringBuilder()).append(prefix).append(suffix).toString();
        Local newLocal = Jimple.v().newLocal(newName, type);
        localChain.add(newLocal);
        locals.add(newName);
        return newLocal;
    }

    public static final String DEFAULT_PREFIX = "soot";
    private final Set locals;
    private int counter;
}
