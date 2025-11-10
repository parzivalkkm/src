// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Symbol.java

package scm;

import java.util.Hashtable;

// Referenced classes of package scm:
//            Obj, Env

class Symbol
    implements Obj
{

    Symbol(String s)
    {
        name = s;
    }

    static Symbol intern(String s)
    {
        Symbol ret;
        if((ret = (Symbol)internset.get(s)) == null)
        {
            ret = new Symbol(s);
            internset.put(s, ret);
        }
        return ret;
    }

    public Obj eval(Env e)
    {
        return e.lookup(this);
    }

    public String toString()
    {
        return name;
    }

    static Hashtable internset = new Hashtable();
    String name;

}
