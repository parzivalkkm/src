// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Scanner.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.sys.package$;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml.dtd:
//            Tokens

public class Scanner extends Tokens
    implements TokenTests
{

    public final boolean isSpace(char ch)
    {
        return scala.xml.parsing.TokenTests.class.isSpace(this, ch);
    }

    public final boolean isSpace(Seq cs)
    {
        return scala.xml.parsing.TokenTests.class.isSpace(this, cs);
    }

    public boolean isAlpha(char c)
    {
        return scala.xml.parsing.TokenTests.class.isAlpha(this, c);
    }

    public boolean isAlphaDigit(char c)
    {
        return scala.xml.parsing.TokenTests.class.isAlphaDigit(this, c);
    }

    public boolean isNameChar(char ch)
    {
        return scala.xml.parsing.TokenTests.class.isNameChar(this, ch);
    }

    public boolean isNameStart(char ch)
    {
        return scala.xml.parsing.TokenTests.class.isNameStart(this, ch);
    }

    public boolean isName(String s)
    {
        return scala.xml.parsing.TokenTests.class.isName(this, s);
    }

    public boolean isPubIDChar(char ch)
    {
        return scala.xml.parsing.TokenTests.class.isPubIDChar(this, ch);
    }

    public boolean isValidIANAEncoding(Seq ianaEncoding)
    {
        return scala.xml.parsing.TokenTests.class.isValidIANAEncoding(this, ianaEncoding);
    }

    public boolean checkSysID(String s)
    {
        return scala.xml.parsing.TokenTests.class.checkSysID(this, s);
    }

    public boolean checkPubID(String s)
    {
        return scala.xml.parsing.TokenTests.class.checkPubID(this, s);
    }

    public final char ENDCH()
    {
        return '\0';
    }

    public int token()
    {
        return token;
    }

    public void token_$eq(int x$1)
    {
        token = x$1;
    }

    public String value()
    {
        return value;
    }

    public void value_$eq(String x$1)
    {
        value = x$1;
    }

    private Iterator it()
    {
        return it;
    }

    private void it_$eq(Iterator x$1)
    {
        it = x$1;
    }

    private char c()
    {
        return c;
    }

    private void c_$eq(char x$1)
    {
        c = x$1;
    }

    public final void initScanner(String s)
    {
        value_$eq("");
        Predef$ predef$ = Predef$.MODULE$;
        it_$eq((new StringOps(s)).iterator());
        token_$eq(11);
        next();
        nextToken();
    }

    public final void nextToken()
    {
        if(token() != 10)
            token_$eq(readToken());
    }

    public final boolean isIdentChar()
    {
        return 'a' <= c() && c() <= 'z' || 'A' <= c() && c() <= 'Z';
    }

    public final void next()
    {
        if(it().hasNext())
            c_$eq(BoxesRunTime.unboxToChar(it().next()));
        else
            c_$eq('\0');
    }

    public final void acc(char d)
    {
        if(c() == d)
        {
            next();
            return;
        } else
        {
            throw package$.MODULE$.error((new StringBuilder()).append("expected '").append(BoxesRunTime.boxToCharacter(d)).append("' found '").append(BoxesRunTime.boxToCharacter(c())).append("' !").toString());
        }
    }

    public final void accS(Seq ds)
    {
        ds.foreach(new Serializable() {

            public final void apply(char d)
            {
                $outer.acc(d);
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToChar(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Scanner $outer;

            public 
            {
                if(Scanner.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Scanner.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public final int readToken()
    {
        if(!isSpace(c())) goto _L2; else goto _L1
_L1:
        for(; isSpace(c()); c_$eq(BoxesRunTime.unboxToChar(it().next())));
        13;
          goto _L3
_L2:
        char c1 = c();
        c1;
        JVM INSTR lookupswitch 9: default 140
    //                   0: 192
    //                   35: 197
    //                   40: 269
    //                   41: 261
    //                   42: 244
    //                   43: 235
    //                   44: 253
    //                   63: 226
    //                   124: 217;
           goto _L4 _L5 _L6 _L7 _L8 _L9 _L10 _L11 _L12 _L13
_L4:
        if(!isNameStart(c())) goto _L15; else goto _L14
_L14:
        name();
          goto _L3
_L15:
        throw package$.MODULE$.error((new StringBuilder()).append("unexpected character:").append(BoxesRunTime.boxToCharacter(c())).toString());
_L5:
        10;
          goto _L3
_L6:
        next();
        accS(Predef$.MODULE$.wrapString("PCDATA"));
        false;
          goto _L3
_L13:
        next();
        9;
          goto _L3
_L12:
        next();
        8;
          goto _L3
_L10:
        next();
        7;
          goto _L3
_L9:
        next();
        6;
          goto _L3
_L11:
        next();
        5;
          goto _L3
_L8:
        next();
        4;
          goto _L3
_L7:
        next();
        3;
_L3:
        return;
    }

    public final int name()
    {
        StringBuilder sb = new StringBuilder();
        do
        {
            sb.append(c());
            next();
        } while(isNameChar(c()));
        value_$eq(sb.toString());
        return 1;
    }

    public Scanner()
    {
        scala.xml.parsing.TokenTests.class.$init$(this);
        token = 10;
        it = null;
        c = 'z';
    }

    private final char ENDCH;
    private int token;
    private String value;
    private Iterator it;
    private char c;
}
