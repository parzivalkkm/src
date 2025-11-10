// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExternalID.scala

package scala.xml.dtd;

import scala.Predef$;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.xml.parsing.TokenTests;

public abstract class ExternalID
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

    public String quoted(String s)
    {
        Predef$ predef$ = Predef$.MODULE$;
        char c = (new StringOps(s)).contains(BoxesRunTime.boxToCharacter('"')) ? '\'' : '"';
        return (new StringBuilder()).append(c).append(s).append(BoxesRunTime.boxToCharacter(c)).toString();
    }

    public String toString()
    {
        ObjectRef quotedSystemLiteral$lzy = new ObjectRef(null);
        ObjectRef quotedPublicLiteral$lzy = new ObjectRef(null);
        VolatileByteRef bitmap$0 = new VolatileByteRef((byte)0);
        return publicId() != null ? (new StringBuilder()).append("PUBLIC ").append(quotedPublicLiteral$1(quotedPublicLiteral$lzy, bitmap$0)).append(systemId() != null ? ((Object) ((new StringBuilder()).append(" ").append(quotedSystemLiteral$1(quotedSystemLiteral$lzy, bitmap$0)).toString())) : "").toString() : (new StringBuilder()).append("SYSTEM ").append(quotedSystemLiteral$1(quotedSystemLiteral$lzy, bitmap$0)).toString();
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return sb.append(toString());
    }

    public abstract String systemId();

    public abstract String publicId();

    private final String quotedSystemLiteral$lzycompute$1(ObjectRef quotedSystemLiteral$lzy$1, VolatileByteRef bitmap$0$1)
    {
        ExternalID externalid = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0$1.elem & 1) == 0)
        {
            quotedSystemLiteral$lzy$1.elem = quoted(systemId());
            bitmap$0$1.elem = (byte)(bitmap$0$1.elem | 1);
        }
        this;
        JVM INSTR monitorexit ;
        return (String)quotedSystemLiteral$lzy$1.elem;
        externalid;
        JVM INSTR monitorexit ;
        throw ;
    }

    private final String quotedSystemLiteral$1(ObjectRef quotedSystemLiteral$lzy$1, VolatileByteRef bitmap$0$1)
    {
        return (byte)(bitmap$0$1.elem & 1) != 0 ? (String)quotedSystemLiteral$lzy$1.elem : quotedSystemLiteral$lzycompute$1(quotedSystemLiteral$lzy$1, bitmap$0$1);
    }

    private final String quotedPublicLiteral$lzycompute$1(ObjectRef quotedPublicLiteral$lzy$1, VolatileByteRef bitmap$0$1)
    {
        ExternalID externalid = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0$1.elem & 2) == 0)
        {
            quotedPublicLiteral$lzy$1.elem = quoted(publicId());
            bitmap$0$1.elem = (byte)(bitmap$0$1.elem | 2);
        }
        this;
        JVM INSTR monitorexit ;
        return (String)quotedPublicLiteral$lzy$1.elem;
        externalid;
        JVM INSTR monitorexit ;
        throw ;
    }

    private final String quotedPublicLiteral$1(ObjectRef quotedPublicLiteral$lzy$1, VolatileByteRef bitmap$0$1)
    {
        return (byte)(bitmap$0$1.elem & 2) != 0 ? (String)quotedPublicLiteral$lzy$1.elem : quotedPublicLiteral$lzycompute$1(quotedPublicLiteral$lzy$1, bitmap$0$1);
    }

    public ExternalID()
    {
        scala.xml.parsing.TokenTests.class.$init$(this);
    }
}
