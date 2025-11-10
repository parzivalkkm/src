// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaTokenParsers.scala

package scala.util.parsing.combinator;


// Referenced classes of package scala.util.parsing.combinator:
//            RegexParsers, Parsers

public interface JavaTokenParsers
    extends RegexParsers
{

    public abstract Parsers.Parser ident();

    public abstract Parsers.Parser wholeNumber();

    public abstract Parsers.Parser decimalNumber();

    public abstract Parsers.Parser stringLiteral();

    public abstract Parsers.Parser floatingPointNumber();
}
