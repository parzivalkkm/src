// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SymbolFactory.java

package java_cup.runtime;


// Referenced classes of package java_cup.runtime:
//            Symbol

public interface SymbolFactory
{

    public abstract Symbol newSymbol(String s, int i, Symbol symbol, Symbol symbol1, Object obj);

    public abstract Symbol newSymbol(String s, int i, Symbol symbol, Symbol symbol1);

    public abstract Symbol newSymbol(String s, int i, Symbol symbol, Object obj);

    public abstract Symbol newSymbol(String s, int i, Object obj);

    public abstract Symbol newSymbol(String s, int i);

    public abstract Symbol startSymbol(String s, int i, int j);
}
