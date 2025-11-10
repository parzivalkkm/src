// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultTypingStrategy.java

package soot.jimple.toolkits.typing.fast;

import java.util.*;
import soot.*;
import soot.util.*;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            Typing, ITypingStrategy, IHierarchy, TypeResolver

public class DefaultTypingStrategy
    implements ITypingStrategy
{

    public DefaultTypingStrategy()
    {
    }

    public Typing createTyping(Chain locals)
    {
        return new Typing(locals);
    }

    public Typing createTyping(Typing tg)
    {
        return new Typing(tg);
    }

    public static MultiMap getFlatTyping(List tgs)
    {
        MultiMap map = new HashMultiMap();
        Typing tg;
        for(Iterator iterator = tgs.iterator(); iterator.hasNext(); map.putMap(tg.map))
            tg = (Typing)iterator.next();

        return map;
    }

    public static Set getObjectLikeTypings(List tgs)
    {
        Set objectLikeTypeSet = new HashSet();
        objectLikeTypeSet.add(Scene.v().getObjectType());
        objectLikeTypeSet.add(RefType.v("java.io.Serializable"));
        objectLikeTypeSet.add(RefType.v("java.lang.Cloneable"));
        Set objectLikeVars = new HashSet();
        MultiMap ft = getFlatTyping(tgs);
        Iterator iterator = ft.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local l = (Local)iterator.next();
            if(objectLikeTypeSet.equals(ft.get(l)))
                objectLikeVars.add(l);
        } while(true);
        return objectLikeVars;
    }

    public void minimize(List tgs, IHierarchy h)
    {
        Set objectVars = getObjectLikeTypings(tgs);
        ListIterator i = tgs.listIterator();
label0:
        do
        {
            if(!i.hasNext())
                break;
            Typing tgi = (Typing)i.next();
            Iterator iterator = tgs.iterator();
            Typing tgj;
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                tgj = (Typing)iterator.next();
            } while(tgi == tgj || compare(tgi, tgj, h, objectVars) != 1);
            i.remove();
        } while(true);
    }

    public int compare(Typing a, Typing b, IHierarchy h, Collection localsToIgnore)
    {
        int r = 0;
        Iterator iterator = a.map.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local v = (Local)iterator.next();
            if(!localsToIgnore.contains(v))
            {
                Type ta = a.get(v);
                Type tb = b.get(v);
                int cmp;
                if(TypeResolver.typesEqual(ta, tb))
                    cmp = 0;
                else
                if(h.ancestor(ta, tb))
                    cmp = 1;
                else
                if(h.ancestor(tb, ta))
                    cmp = -1;
                else
                    return -2;
                if(cmp == 1 && r == -1 || cmp == -1 && r == 1)
                    return 2;
                if(r == 0)
                    r = cmp;
            }
        } while(true);
        return r;
    }

    public void finalizeTypes(Typing tp)
    {
        Iterator iterator = tp.getAllLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local l = (Local)iterator.next();
            Type t = tp.get(l);
            if(!t.isAllowedInFinalCode())
                tp.set(l, t.getDefaultFinalType());
        } while(true);
    }

    public static final ITypingStrategy INSTANCE = new DefaultTypingStrategy();

}
