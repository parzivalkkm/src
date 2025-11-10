// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TokenParsers.scala

package scala.util.parsing.combinator.syntactical;

import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.token.Tokens;

public interface TokenParsers
    extends Parsers
{

    public abstract Tokens lexical();
}
