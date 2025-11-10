// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Symbol.scala

package scala;


// Referenced classes of package scala:
//            UniquenessCache, Serializable, Symbol, Some, 
//            Option

public final class Symbol$ extends UniquenessCache
    implements Serializable
{

    public Symbol apply(String name)
    {
        return (Symbol)super.apply(name);
    }

    public Symbol valueFromKey(String name)
    {
        return new Symbol(name);
    }

    public Option keyFromValue(Symbol sym)
    {
        return new Some(sym.name());
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Option keyFromValue(Object v)
    {
        return keyFromValue((Symbol)v);
    }

    public volatile Object valueFromKey(Object k)
    {
        return valueFromKey((String)k);
    }

    public volatile Object apply(Object name)
    {
        return apply((String)name);
    }

    private Symbol$()
    {
    }

    public static final Symbol$ MODULE$ = this;

    static 
    {
        new Symbol$();
    }
}
