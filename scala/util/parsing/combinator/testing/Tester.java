// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tester.scala

package scala.util.parsing.combinator.testing;

import scala.Console$;
import scala.collection.mutable.StringBuilder;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.combinator.lexical.Scanners;
import scala.util.parsing.combinator.syntactical.TokenParsers;

/**
 * @deprecated Class Tester is deprecated
 */

public abstract class Tester
{

    public abstract TokenParsers syntactic();

    public abstract scala.util.parsing.combinator.Parsers.Parser parser();

    public void test(String in)
    {
        Console$.MODULE$.println((new StringBuilder()).append("\nin : ").append(in).toString());
        Console$.MODULE$.println(syntactic().phrase(parser()).apply(new scala.util.parsing.combinator.lexical.Scanners.Scanner((Scanners)syntactic().lexical(), in)));
    }

    public Tester()
    {
    }
}
