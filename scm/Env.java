// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Env.java

package scm;

import java.util.Hashtable;

// Referenced classes of package scm:
//            SchemeError, Obj, Symbol, Cell

class Env
{

    Env()
    {
        bindings = null;
    }

    Obj lookup(Symbol cvar)
    {
        Env f = this;
        Object ret = null;
        Hashtable b = bindings;
        for(; ret == null && f != null; f = f.parent)
        {
            b = f.bindings;
            if(b != null)
                ret = b.get(cvar);
        }

        if(ret == null)
            throw new SchemeError((new StringBuilder()).append("Unbound variable ").append(cvar).toString());
        if(ret == MAGIC_KLUDGE)
            return null;
        else
            return (Obj)ret;
    }

    void setvar(Symbol cvar, Obj val)
    {
        Env f = this;
        Object ret = null;
        Hashtable b = bindings;
        for(; ret == null && f != null; f = f.parent)
        {
            b = f.bindings;
            if(b != null)
                ret = b.get(cvar);
        }

        if(ret == null)
            throw new SchemeError((new StringBuilder()).append("Attempted to set unbound variable ").append(cvar).toString());
        if(val == null)
            b.put(cvar, MAGIC_KLUDGE);
        else
            b.put(cvar, val);
    }

    void definevar(Symbol v, Obj val)
    {
        if(bindings == null)
            bindings = new Hashtable();
        if(val == null)
            bindings.put(v, MAGIC_KLUDGE);
        else
            bindings.put(v, val);
    }

    Env extendenv(Cell formals, Cell params)
    {
        Env ret = new Env();
        ret.parent = this;
        if(formals == null)
        {
            if(params != null)
                throw new SchemeError("mismatched arglist to entend env");
        } else
        {
            ret.bindings = new Hashtable();
            while(formals != null) 
            {
                Symbol thissym = (Symbol)formals.car;
                Obj thisval = params.car;
                if(thisval == null)
                    ret.bindings.put(thissym, MAGIC_KLUDGE);
                else
                    ret.bindings.put(thissym, thisval);
                formals = formals.cdr;
                params = params.cdr;
            }
            if(params != null)
                throw new SchemeError("mismatched arglist to extend env");
        }
        return ret;
    }

    public String toString()
    {
        return (new StringBuilder()).append("Binding is ").append(bindings).append("\nparent is ").append(parent).toString();
    }

    Hashtable bindings;
    static Object MAGIC_KLUDGE = "**jas-nil-internal";
    Env parent;

}
