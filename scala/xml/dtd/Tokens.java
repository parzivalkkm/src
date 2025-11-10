// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tokens.scala

package scala.xml.dtd;

import scala.MatchError;
import scala.runtime.BoxesRunTime;

public class Tokens
{

    public final int TOKEN_PCDATA()
    {
        return 0;
    }

    public final int NAME()
    {
        return 1;
    }

    public final int LPAREN()
    {
        return 3;
    }

    public final int RPAREN()
    {
        return 4;
    }

    public final int COMMA()
    {
        return 5;
    }

    public final int STAR()
    {
        return 6;
    }

    public final int PLUS()
    {
        return 7;
    }

    public final int OPT()
    {
        return 8;
    }

    public final int CHOICE()
    {
        return 9;
    }

    public final int END()
    {
        return 10;
    }

    public final int S()
    {
        return 13;
    }

    public final String token2string(int i)
    {
        i;
        JVM INSTR tableswitch 0 13: default 72
    //                   0 134
    //                   1 129
    //                   2 72
    //                   3 124
    //                   4 119
    //                   5 114
    //                   6 109
    //                   7 104
    //                   8 99
    //                   9 94
    //                   10 89
    //                   11 72
    //                   12 72
    //                   13 84;
           goto _L1 _L2 _L3 _L1 _L4 _L5 _L6 _L7 _L8 _L9 _L10 _L11 _L1 _L1 _L12
_L1:
        throw new MatchError(BoxesRunTime.boxToInteger(i));
_L12:
        " ";
          goto _L13
_L11:
        "END";
          goto _L13
_L10:
        "|";
          goto _L13
_L9:
        "?";
          goto _L13
_L8:
        "+";
          goto _L13
_L7:
        "*";
          goto _L13
_L6:
        ",";
          goto _L13
_L5:
        ")";
          goto _L13
_L4:
        "(";
          goto _L13
_L3:
        "NAME";
          goto _L13
_L2:
        "#PCDATA";
_L13:
        return;
    }

    public Tokens()
    {
    }

    private final int TOKEN_PCDATA;
    private final int NAME;
    private final int LPAREN;
    private final int RPAREN;
    private final int COMMA;
    private final int STAR;
    private final int PLUS;
    private final int OPT;
    private final int CHOICE;
    private final int END;
    private final int S;
}
