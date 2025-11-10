// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultSymbolFactory.java

package java_cup.runtime;


// Referenced classes of package java_cup.runtime:
//            SymbolFactory, Symbol

public class DefaultSymbolFactory
    implements SymbolFactory
{

    /**
     * @deprecated Method DefaultSymbolFactory is deprecated
     */

    public DefaultSymbolFactory()
    {
    }

    public Symbol newSymbol(String name, int id, Symbol left, Symbol right, Object value)
    {
        return new Symbol(id, left, right, value);
    }

    public Symbol newSymbol(String name, int id, Symbol left, Object value)
    {
        return new Symbol(id, left, value);
    }

    public Symbol newSymbol(String name, int id, Symbol left, Symbol right)
    {
        return new Symbol(id, left, right);
    }

    public Symbol newSymbol(String name, int id, int left, int right, Object value)
    {
        return new Symbol(id, left, right, value);
    }

    public Symbol newSymbol(String name, int id, int left, int right)
    {
        return new Symbol(id, left, right);
    }

    public Symbol startSymbol(String name, int id, int state)
    {
        return new Symbol(id, state);
    }

    public Symbol newSymbol(String name, int id)
    {
        return new Symbol(id);
    }

    public Symbol newSymbol(String name, int id, Object value)
    {
        return new Symbol(id, value);
    }
}
