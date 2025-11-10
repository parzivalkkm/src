// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalTypeSet.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;

class LocalTypeSet extends BitSet
{

    public LocalTypeSet(List locals, List types)
    {
        super(locals.size() * types.size());
        this.locals = locals;
        this.types = types;
        Scene.v().getOrMakeFastHierarchy();
    }

    protected int indexOf(Local l, RefType t)
    {
        int index_l = locals.indexOf(l);
        int index_t = types.indexOf(t);
        if(index_l == -1 || index_t == -1)
            throw new RuntimeException("Invalid local or type in LocalTypeSet");
        else
            return index_l * types.size() + index_t;
    }

    public void killLocal(Local l)
    {
        int typesSize = types.size();
        int base = typesSize * locals.indexOf(l);
        for(int i = 0; i < typesSize; i++)
            clear(i + base);

    }

    public void localCopy(Local to, Local from)
    {
        int typesSize = types.size();
        int baseTo = typesSize * locals.indexOf(to);
        int baseFrom = typesSize * locals.indexOf(from);
        for(int i = 0; i < typesSize; i++)
            if(get(i + baseFrom))
                set(i + baseTo);
            else
                clear(i + baseTo);

    }

    public void clearAllBits()
    {
        int i = 0;
        for(int e = types.size() * locals.size(); i < e; i++)
            clear(i);

    }

    public void setAllBits()
    {
        int i = 0;
        for(int e = types.size() * locals.size(); i < e; i++)
            set(i);

    }

    public void localMustBeSubtypeOf(Local l, RefType t)
    {
        FastHierarchy fh = Scene.v().getFastHierarchy();
        Iterator iterator = types.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Type type = (Type)iterator.next();
            RefType supertype = (RefType)type;
            if(fh.canStoreType(t, supertype))
                set(indexOf(l, supertype));
        } while(true);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        for(Iterator iterator = locals.iterator(); iterator.hasNext();)
        {
            Local l = (Local)iterator.next();
            Iterator iterator1 = types.iterator();
            while(iterator1.hasNext()) 
            {
                Type t = (Type)iterator1.next();
                RefType rt = (RefType)t;
                int index = indexOf(l, rt);
                if(get(index))
                    sb.append("((").append(l).append(',').append(rt).append(") -> elim cast check) ");
            }
        }

        return sb.toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/pointer/LocalTypeSet);
    protected final List locals;
    protected final List types;

}
