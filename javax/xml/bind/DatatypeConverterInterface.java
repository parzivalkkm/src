// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DatatypeConverterInterface.java

package javax.xml.bind;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;

public interface DatatypeConverterInterface
{

    public abstract String parseString(String s);

    public abstract BigInteger parseInteger(String s);

    public abstract int parseInt(String s);

    public abstract long parseLong(String s);

    public abstract short parseShort(String s);

    public abstract BigDecimal parseDecimal(String s);

    public abstract float parseFloat(String s);

    public abstract double parseDouble(String s);

    public abstract boolean parseBoolean(String s);

    public abstract byte parseByte(String s);

    public abstract QName parseQName(String s, NamespaceContext namespacecontext);

    public abstract Calendar parseDateTime(String s);

    public abstract byte[] parseBase64Binary(String s);

    public abstract byte[] parseHexBinary(String s);

    public abstract long parseUnsignedInt(String s);

    public abstract int parseUnsignedShort(String s);

    public abstract Calendar parseTime(String s);

    public abstract Calendar parseDate(String s);

    public abstract String parseAnySimpleType(String s);

    public abstract String printString(String s);

    public abstract String printInteger(BigInteger biginteger);

    public abstract String printInt(int i);

    public abstract String printLong(long l);

    public abstract String printShort(short word0);

    public abstract String printDecimal(BigDecimal bigdecimal);

    public abstract String printFloat(float f);

    public abstract String printDouble(double d);

    public abstract String printBoolean(boolean flag);

    public abstract String printByte(byte byte0);

    public abstract String printQName(QName qname, NamespaceContext namespacecontext);

    public abstract String printDateTime(Calendar calendar);

    public abstract String printBase64Binary(byte abyte0[]);

    public abstract String printHexBinary(byte abyte0[]);

    public abstract String printUnsignedInt(long l);

    public abstract String printUnsignedShort(int i);

    public abstract String printTime(Calendar calendar);

    public abstract String printDate(Calendar calendar);

    public abstract String printAnySimpleType(String s);
}
