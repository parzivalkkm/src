// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.util;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.util.encoders.Hex;

public class ASN1Dump
{

    public ASN1Dump()
    {
    }

    static String _dumpAsString(String s, DERObject derobject)
    {
        if(derobject instanceof ASN1Sequence)
        {
            StringBuffer stringbuffer = new StringBuffer();
            Enumeration enumeration = ((ASN1Sequence)derobject).getObjects();
            String s2 = s + "    ";
            stringbuffer.append(s);
            if(derobject instanceof BERConstructedSequence)
                stringbuffer.append("BER ConstructedSequence");
            else
            if(derobject instanceof DERConstructedSequence)
                stringbuffer.append("DER ConstructedSequence");
            else
            if(derobject instanceof BERSequence)
                stringbuffer.append("BER Sequence");
            else
            if(derobject instanceof DERSequence)
                stringbuffer.append("DER Sequence");
            else
                stringbuffer.append("Sequence");
            stringbuffer.append(System.getProperty("line.separator"));
            while(enumeration.hasMoreElements()) 
            {
                Object obj = enumeration.nextElement();
                if(obj == null || obj.equals(new DERNull()))
                {
                    stringbuffer.append(s2);
                    stringbuffer.append("NULL");
                    stringbuffer.append(System.getProperty("line.separator"));
                } else
                if(obj instanceof DERObject)
                    stringbuffer.append(_dumpAsString(s2, (DERObject)obj));
                else
                    stringbuffer.append(_dumpAsString(s2, ((DEREncodable)obj).getDERObject()));
            }
            return stringbuffer.toString();
        }
        if(derobject instanceof DERTaggedObject)
        {
            StringBuffer stringbuffer1 = new StringBuffer();
            String s1 = s + "    ";
            stringbuffer1.append(s);
            if(derobject instanceof BERTaggedObject)
                stringbuffer1.append("BER Tagged [");
            else
                stringbuffer1.append("Tagged [");
            DERTaggedObject dertaggedobject = (DERTaggedObject)derobject;
            stringbuffer1.append(Integer.toString(dertaggedobject.getTagNo()));
            stringbuffer1.append(']');
            if(!dertaggedobject.isExplicit())
                stringbuffer1.append(" IMPLICIT ");
            stringbuffer1.append(System.getProperty("line.separator"));
            if(dertaggedobject.isEmpty())
            {
                stringbuffer1.append(s1);
                stringbuffer1.append("EMPTY");
                stringbuffer1.append(System.getProperty("line.separator"));
            } else
            {
                stringbuffer1.append(_dumpAsString(s1, dertaggedobject.getObject()));
            }
            return stringbuffer1.toString();
        }
        if(derobject instanceof DERConstructedSet)
        {
            StringBuffer stringbuffer2 = new StringBuffer();
            Enumeration enumeration1 = ((ASN1Set)derobject).getObjects();
            String s3 = s + "    ";
            stringbuffer2.append(s);
            stringbuffer2.append("ConstructedSet");
            stringbuffer2.append(System.getProperty("line.separator"));
            while(enumeration1.hasMoreElements()) 
            {
                Object obj1 = enumeration1.nextElement();
                if(obj1 == null)
                {
                    stringbuffer2.append(s3);
                    stringbuffer2.append("NULL");
                    stringbuffer2.append(System.getProperty("line.separator"));
                } else
                if(obj1 instanceof DERObject)
                    stringbuffer2.append(_dumpAsString(s3, (DERObject)obj1));
                else
                    stringbuffer2.append(_dumpAsString(s3, ((DEREncodable)obj1).getDERObject()));
            }
            return stringbuffer2.toString();
        }
        if(derobject instanceof BERSet)
        {
            StringBuffer stringbuffer3 = new StringBuffer();
            Enumeration enumeration2 = ((ASN1Set)derobject).getObjects();
            String s4 = s + "    ";
            stringbuffer3.append(s);
            stringbuffer3.append("BER Set");
            stringbuffer3.append(System.getProperty("line.separator"));
            while(enumeration2.hasMoreElements()) 
            {
                Object obj2 = enumeration2.nextElement();
                if(obj2 == null)
                {
                    stringbuffer3.append(s4);
                    stringbuffer3.append("NULL");
                    stringbuffer3.append(System.getProperty("line.separator"));
                } else
                if(obj2 instanceof DERObject)
                    stringbuffer3.append(_dumpAsString(s4, (DERObject)obj2));
                else
                    stringbuffer3.append(_dumpAsString(s4, ((DEREncodable)obj2).getDERObject()));
            }
            return stringbuffer3.toString();
        }
        if(derobject instanceof DERSet)
        {
            StringBuffer stringbuffer4 = new StringBuffer();
            Enumeration enumeration3 = ((ASN1Set)derobject).getObjects();
            String s5 = s + "    ";
            stringbuffer4.append(s);
            stringbuffer4.append("DER Set");
            stringbuffer4.append(System.getProperty("line.separator"));
            while(enumeration3.hasMoreElements()) 
            {
                Object obj3 = enumeration3.nextElement();
                if(obj3 == null)
                {
                    stringbuffer4.append(s5);
                    stringbuffer4.append("NULL");
                    stringbuffer4.append(System.getProperty("line.separator"));
                } else
                if(obj3 instanceof DERObject)
                    stringbuffer4.append(_dumpAsString(s5, (DERObject)obj3));
                else
                    stringbuffer4.append(_dumpAsString(s5, ((DEREncodable)obj3).getDERObject()));
            }
            return stringbuffer4.toString();
        }
        if(derobject instanceof DERObjectIdentifier)
            return s + "ObjectIdentifier(" + ((DERObjectIdentifier)derobject).getId() + ")" + System.getProperty("line.separator");
        if(derobject instanceof DERBoolean)
            return s + "Boolean(" + ((DERBoolean)derobject).isTrue() + ")" + System.getProperty("line.separator");
        if(derobject instanceof DERInteger)
            return s + "Integer(" + ((DERInteger)derobject).getValue() + ")" + System.getProperty("line.separator");
        if(derobject instanceof BERConstructedOctetString)
            return s + "BER Constructed Octet String" + "[" + ((ASN1OctetString)derobject).getOctets().length + "] " + System.getProperty("line.separator");
        if(derobject instanceof DEROctetString)
            return s + "DER Octet String" + "[" + ((ASN1OctetString)derobject).getOctets().length + "] " + System.getProperty("line.separator");
        if(derobject instanceof DERBitString)
            return s + "DER Bit String" + "[" + ((DERBitString)derobject).getBytes().length + ", " + ((DERBitString)derobject).getPadBits() + "] " + System.getProperty("line.separator");
        if(derobject instanceof DERIA5String)
            return s + "IA5String(" + ((DERIA5String)derobject).getString() + ") " + System.getProperty("line.separator");
        if(derobject instanceof DERUTF8String)
            return s + "UTF8String(" + ((DERUTF8String)derobject).getString() + ") " + System.getProperty("line.separator");
        if(derobject instanceof DERPrintableString)
            return s + "PrintableString(" + ((DERPrintableString)derobject).getString() + ") " + System.getProperty("line.separator");
        if(derobject instanceof DERVisibleString)
            return s + "VisibleString(" + ((DERVisibleString)derobject).getString() + ") " + System.getProperty("line.separator");
        if(derobject instanceof DERBMPString)
            return s + "BMPString(" + ((DERBMPString)derobject).getString() + ") " + System.getProperty("line.separator");
        if(derobject instanceof DERT61String)
            return s + "T61String(" + ((DERT61String)derobject).getString() + ") " + System.getProperty("line.separator");
        if(derobject instanceof DERUTCTime)
            return s + "UTCTime(" + ((DERUTCTime)derobject).getTime() + ") " + System.getProperty("line.separator");
        if(derobject instanceof DERGeneralizedTime)
            return s + "GeneralizedTime(" + ((DERGeneralizedTime)derobject).getTime() + ") " + System.getProperty("line.separator");
        if(derobject instanceof DERUnknownTag)
            return s + "Unknown " + Integer.toString(((DERUnknownTag)derobject).getTag(), 16) + " " + new String(Hex.encode(((DERUnknownTag)derobject).getData())) + System.getProperty("line.separator");
        else
            return s + derobject.toString() + System.getProperty("line.separator");
    }

    public static String dumpAsString(Object obj)
    {
        if(obj instanceof DERObject)
            return _dumpAsString("", (DERObject)obj);
        if(obj instanceof DEREncodable)
            return _dumpAsString("", ((DEREncodable)obj).getDERObject());
        else
            return "unknown object type " + obj.toString();
    }

    private static final String TAB = "    ";
}
