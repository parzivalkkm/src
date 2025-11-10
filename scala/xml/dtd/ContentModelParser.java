// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentModelParser.scala

package scala.xml.dtd;

import scala.collection.Seq;
import scala.util.regexp.Base;
import scala.util.regexp.WordExp;

// Referenced classes of package scala.xml.dtd:
//            ContentModelParser$, ContentModel

public final class ContentModelParser
{

    public static scala.util.regexp.WordExp.Letter atom()
    {
        return ContentModelParser$.MODULE$.atom();
    }

    public static scala.util.regexp.Base.RegExp particle()
    {
        return ContentModelParser$.MODULE$.particle();
    }

    public static scala.util.regexp.Base.Alt choiceRest(scala.util.regexp.Base.RegExp regexp1)
    {
        return ContentModelParser$.MODULE$.choiceRest(regexp1);
    }

    public static scala.util.regexp.Base.RegExp seqRest(scala.util.regexp.Base.RegExp regexp1)
    {
        return ContentModelParser$.MODULE$.seqRest(regexp1);
    }

    public static scala.util.regexp.Base.RegExp regexp()
    {
        return ContentModelParser$.MODULE$.regexp();
    }

    public static void sOpt()
    {
        ContentModelParser$.MODULE$.sOpt();
    }

    public static ContentModel contentspec()
    {
        return ContentModelParser$.MODULE$.contentspec();
    }

    public static scala.util.regexp.Base.RegExp maybeSuffix(scala.util.regexp.Base.RegExp regexp1)
    {
        return ContentModelParser$.MODULE$.maybeSuffix(regexp1);
    }

    public static void accept(int i)
    {
        ContentModelParser$.MODULE$.accept(i);
    }

    public static ContentModel parse(String s)
    {
        return ContentModelParser$.MODULE$.parse(s);
    }

    public static boolean checkPubID(String s)
    {
        return ContentModelParser$.MODULE$.checkPubID(s);
    }

    public static boolean checkSysID(String s)
    {
        return ContentModelParser$.MODULE$.checkSysID(s);
    }

    public static boolean isValidIANAEncoding(Seq seq)
    {
        return ContentModelParser$.MODULE$.isValidIANAEncoding(seq);
    }

    public static boolean isPubIDChar(char c)
    {
        return ContentModelParser$.MODULE$.isPubIDChar(c);
    }

    public static boolean isName(String s)
    {
        return ContentModelParser$.MODULE$.isName(s);
    }

    public static boolean isNameStart(char c)
    {
        return ContentModelParser$.MODULE$.isNameStart(c);
    }

    public static boolean isNameChar(char c)
    {
        return ContentModelParser$.MODULE$.isNameChar(c);
    }

    public static boolean isAlphaDigit(char c)
    {
        return ContentModelParser$.MODULE$.isAlphaDigit(c);
    }

    public static boolean isAlpha(char c)
    {
        return ContentModelParser$.MODULE$.isAlpha(c);
    }

    public static boolean isSpace(Seq seq)
    {
        return ContentModelParser$.MODULE$.isSpace(seq);
    }

    public static boolean isSpace(char c)
    {
        return ContentModelParser$.MODULE$.isSpace(c);
    }

    public static int name()
    {
        return ContentModelParser$.MODULE$.name();
    }

    public static int readToken()
    {
        return ContentModelParser$.MODULE$.readToken();
    }

    public static void accS(Seq seq)
    {
        ContentModelParser$.MODULE$.accS(seq);
    }

    public static void acc(char c)
    {
        ContentModelParser$.MODULE$.acc(c);
    }

    public static void next()
    {
        ContentModelParser$.MODULE$.next();
    }

    public static boolean isIdentChar()
    {
        return ContentModelParser$.MODULE$.isIdentChar();
    }

    public static void nextToken()
    {
        ContentModelParser$.MODULE$.nextToken();
    }

    public static void initScanner(String s)
    {
        ContentModelParser$.MODULE$.initScanner(s);
    }

    public static void value_$eq(String s)
    {
        ContentModelParser$.MODULE$.value_$eq(s);
    }

    public static String value()
    {
        return ContentModelParser$.MODULE$.value();
    }

    public static void token_$eq(int i)
    {
        ContentModelParser$.MODULE$.token_$eq(i);
    }

    public static int token()
    {
        return ContentModelParser$.MODULE$.token();
    }

    public static char ENDCH()
    {
        return ContentModelParser$.MODULE$.ENDCH();
    }

    public static String token2string(int i)
    {
        return ContentModelParser$.MODULE$.token2string(i);
    }

    public static int S()
    {
        return ContentModelParser$.MODULE$.S();
    }

    public static int END()
    {
        return ContentModelParser$.MODULE$.END();
    }

    public static int CHOICE()
    {
        return ContentModelParser$.MODULE$.CHOICE();
    }

    public static int OPT()
    {
        return ContentModelParser$.MODULE$.OPT();
    }

    public static int PLUS()
    {
        return ContentModelParser$.MODULE$.PLUS();
    }

    public static int STAR()
    {
        return ContentModelParser$.MODULE$.STAR();
    }

    public static int COMMA()
    {
        return ContentModelParser$.MODULE$.COMMA();
    }

    public static int RPAREN()
    {
        return ContentModelParser$.MODULE$.RPAREN();
    }

    public static int LPAREN()
    {
        return ContentModelParser$.MODULE$.LPAREN();
    }

    public static int NAME()
    {
        return ContentModelParser$.MODULE$.NAME();
    }

    public static int TOKEN_PCDATA()
    {
        return ContentModelParser$.MODULE$.TOKEN_PCDATA();
    }
}
