// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckMSet.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.tagkit.Tag;
import soot.toolkits.scalar.ArraySparseSet;
import soot.toolkits.scalar.FlowSet;

public class CheckMSet
{

    CheckMSet(Map m1, Map m2)
    {
        checkKeySet(m1, m2);
        check(m1, m2);
    }

    private void checkKeySet(Map m1, Map m2)
    {
        Iterator keySetIt2 = m2.keySet().iterator();
        FlowSet temp = new ArraySparseSet();
label0:
        do
        {
            Object key2;
label1:
            {
                if(!keySetIt2.hasNext())
                    break label0;
                key2 = keySetIt2.next();
                if(!(key2 instanceof List))
                    break label1;
                Iterator it = ((List)key2).iterator();
                Object obj;
                do
                {
label2:
                    {
                        Object o;
label3:
                        do
                        {
                            if(!it.hasNext())
                                continue label0;
                            obj = it.next();
                            if(obj instanceof List)
                            {
                                Iterator itit = ((List)obj).iterator();
                                do
                                {
                                    if(!itit.hasNext())
                                        continue label3;
                                    o = itit.next();
                                    temp.add(o);
                                } while(m1.containsKey(o));
                                break;
                            }
                            break label2;
                        } while(true);
                        throw new RuntimeException((new StringBuilder()).append("1--before compacting map does not contains key ").append(o).toString());
                    }
                    temp.add(obj);
                } while(m1.containsKey(obj));
                throw new RuntimeException((new StringBuilder()).append("2--before compacting map does not contains key ").append(obj).toString());
            }
            if(!(key2 instanceof JPegStmt))
                throw new RuntimeException((new StringBuilder()).append("key error: ").append(key2).toString());
            temp.add(key2);
            if(!m1.containsKey(key2))
                throw new RuntimeException((new StringBuilder()).append("3--before compacting map does not contains key ").append(key2).toString());
        } while(true);
        for(Iterator keySetIt1 = m1.keySet().iterator(); keySetIt1.hasNext();)
        {
            Object key1 = keySetIt1.next();
            if(!temp.contains(key1))
                throw new RuntimeException((new StringBuilder()).append("after compacting map does not contains key ").append(key1).toString());
        }

    }

    private void check(Map m1, Map m2)
    {
        Iterator keySetIt = m2.keySet().iterator();
label0:
        do
        {
            Object key;
            FlowSet mSet2;
label1:
            {
                if(!keySetIt.hasNext())
                    break label0;
                key = keySetIt.next();
                if(key instanceof JPegStmt)
                    mSet2 = (Tag)((JPegStmt)key).getTags().get(0);
                mSet2 = (FlowSet)m2.get(key);
                if(!(key instanceof List))
                    break label1;
                Iterator it = ((List)key).iterator();
                FlowSet mSet1;
                do
                {
                    Object obj;
label2:
                    {
label3:
                        do
                        {
                            if(!it.hasNext())
                                continue label0;
                            obj = it.next();
                            if(obj instanceof List)
                            {
                                Iterator itit = ((List)obj).iterator();
                                FlowSet mSet11;
                                do
                                {
                                    if(!itit.hasNext())
                                        continue label3;
                                    Object oo = itit.next();
                                    mSet11 = (FlowSet)m1.get(oo);
                                    if(mSet11 == null)
                                        throw new RuntimeException((new StringBuilder()).append("1--mSet of ").append(obj).append(" is null!").toString());
                                } while(compare(mSet11, mSet2));
                                break;
                            }
                            break label2;
                        } while(true);
                        throw new RuntimeException("1--mSet before and after are NOT the same!");
                    }
                    mSet1 = (FlowSet)m1.get(obj);
                    if(mSet1 == null)
                        throw new RuntimeException((new StringBuilder()).append("2--mSet of ").append(obj).append(" is null!").toString());
                } while(compare(mSet1, mSet2));
                throw new RuntimeException("2--mSet before and after are NOT the same!");
            }
            FlowSet mSet1 = (FlowSet)m1.get(key);
            if(!compare(mSet1, mSet2))
                throw new RuntimeException("3--mSet before and after are NOT the same!");
        } while(true);
    }

    private boolean compare(FlowSet mSet1, FlowSet mSet2)
    {
        Iterator it;
        Object o;
        it = mSet2.iterator();
        FlowSet temp = new ArraySparseSet();
        while(it.hasNext()) 
        {
            Object obj = it.next();
            if(obj instanceof List)
            {
                Iterator listIt = ((List)obj).iterator();
                while(listIt.hasNext()) 
                {
                    Object o = listIt.next();
                    if(o instanceof List)
                    {
                        Iterator itit = ((List)o).iterator();
                        while(itit.hasNext()) 
                            temp.add(itit.next());
                    } else
                    {
                        temp.add(o);
                    }
                }
            } else
            {
                temp.add(obj);
            }
        }
        for(Iterator it1 = mSet1.iterator(); it1.hasNext();)
        {
            o = it1.next();
            if(!temp.contains(o))
            {
                System.out.println((new StringBuilder()).append("mSet2: \n").append(mSet2).toString());
                System.err.println((new StringBuilder()).append("mSet2 does not contains ").append(o).toString());
                return false;
            }
        }

        it = mSet2.iterator();
_L2:
        Object obj;
        Iterator listIt;
        if(!it.hasNext())
            break MISSING_BLOCK_LABEL_478;
        obj = it.next();
        if(!(obj instanceof List))
            continue; /* Loop/switch isn't completed */
        listIt = ((List)obj).iterator();
_L4:
        if(!listIt.hasNext()) goto _L2; else goto _L1
_L1:
        Object oo;
        o = listIt.next();
        if(!(o instanceof List))
            continue; /* Loop/switch isn't completed */
        Iterator itit = ((List)o).iterator();
        do
        {
            if(!itit.hasNext())
                continue; /* Loop/switch isn't completed */
            oo = itit.next();
        } while(mSet1.contains(oo));
        break; /* Loop/switch isn't completed */
        if(true) goto _L4; else goto _L3
_L3:
        System.err.println((new StringBuilder()).append("1--mSet1 does not contains ").append(oo).toString());
        return false;
        if(mSet1.contains(o)) goto _L4; else goto _L5
_L5:
        System.err.println((new StringBuilder()).append("2--mSet1 does not contains ").append(o).toString());
        return false;
        if(mSet1.contains(obj)) goto _L2; else goto _L6
_L6:
        System.err.println((new StringBuilder()).append("3--mSet1 does not contains ").append(obj).toString());
        return false;
        return true;
    }
}
