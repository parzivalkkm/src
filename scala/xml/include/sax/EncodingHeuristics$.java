// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodingHeuristics.scala

package scala.xml.include.sax;

import java.io.InputStream;
import scala.*;
import scala.collection.LinearSeqOptimized;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.runtime.BoxesRunTime;
import scala.runtime.ObjectRef;
import scala.util.matching.Regex;

// Referenced classes of package scala.xml.include.sax:
//            EncodingHeuristics

public final class EncodingHeuristics$
{

    public String readEncodingFromStream(InputStream in)
    {
        ObjectRef ret = new ObjectRef(null);
        in.mark(1024);
        Tuple4 bytes = new Tuple4(BoxesRunTime.boxToInteger(in.read()), BoxesRunTime.boxToInteger(in.read()), BoxesRunTime.boxToInteger(in.read()), BoxesRunTime.boxToInteger(in.read()));
        String s;
        if(bytes != null && 0 == BoxesRunTime.unboxToInt(bytes._1()) && 0 == BoxesRunTime.unboxToInt(bytes._2()) && 254 == BoxesRunTime.unboxToInt(bytes._3()) && 255 == BoxesRunTime.unboxToInt(bytes._4()))
            s = EncodingHeuristics.EncodingNames..MODULE$.bigUCS4();
        else
        if(bytes != null && 255 == BoxesRunTime.unboxToInt(bytes._1()) && 254 == BoxesRunTime.unboxToInt(bytes._2()) && 0 == BoxesRunTime.unboxToInt(bytes._3()) && 0 == BoxesRunTime.unboxToInt(bytes._4()))
            s = EncodingHeuristics.EncodingNames..MODULE$.littleUCS4();
        else
        if(bytes != null && 0 == BoxesRunTime.unboxToInt(bytes._1()) && 0 == BoxesRunTime.unboxToInt(bytes._2()) && 255 == BoxesRunTime.unboxToInt(bytes._3()) && 254 == BoxesRunTime.unboxToInt(bytes._4()))
            s = EncodingHeuristics.EncodingNames..MODULE$.unusualUCS4();
        else
        if(bytes != null && 254 == BoxesRunTime.unboxToInt(bytes._1()) && 255 == BoxesRunTime.unboxToInt(bytes._2()) && 0 == BoxesRunTime.unboxToInt(bytes._3()) && 0 == BoxesRunTime.unboxToInt(bytes._4()))
            s = EncodingHeuristics.EncodingNames..MODULE$.unusualUCS4();
        else
        if(bytes != null && 254 == BoxesRunTime.unboxToInt(bytes._1()) && 255 == BoxesRunTime.unboxToInt(bytes._2()))
            s = EncodingHeuristics.EncodingNames..MODULE$.bigUTF16();
        else
        if(bytes != null && 255 == BoxesRunTime.unboxToInt(bytes._1()) && 254 == BoxesRunTime.unboxToInt(bytes._2()))
            s = EncodingHeuristics.EncodingNames..MODULE$.littleUTF16();
        else
        if(bytes != null && 239 == BoxesRunTime.unboxToInt(bytes._1()) && 187 == BoxesRunTime.unboxToInt(bytes._2()) && 191 == BoxesRunTime.unboxToInt(bytes._3()))
            s = EncodingHeuristics.EncodingNames..MODULE$.utf8();
        else
            s = null;
        ret.elem = s;
        if((String)ret.elem == null)
        {
            String s1;
            if(bytes != null && 0 == BoxesRunTime.unboxToInt(bytes._1()) && 0 == BoxesRunTime.unboxToInt(bytes._2()) && 0 == BoxesRunTime.unboxToInt(bytes._3()) && 60 == BoxesRunTime.unboxToInt(bytes._4()))
                s1 = EncodingHeuristics.EncodingNames..MODULE$.bigUCS4();
            else
            if(bytes != null && 60 == BoxesRunTime.unboxToInt(bytes._1()) && 0 == BoxesRunTime.unboxToInt(bytes._2()) && 0 == BoxesRunTime.unboxToInt(bytes._3()) && 0 == BoxesRunTime.unboxToInt(bytes._4()))
                s1 = EncodingHeuristics.EncodingNames..MODULE$.littleUCS4();
            else
            if(bytes != null && 0 == BoxesRunTime.unboxToInt(bytes._1()) && 0 == BoxesRunTime.unboxToInt(bytes._2()) && 60 == BoxesRunTime.unboxToInt(bytes._3()) && 0 == BoxesRunTime.unboxToInt(bytes._4()))
                s1 = EncodingHeuristics.EncodingNames..MODULE$.unusualUCS4();
            else
            if(bytes != null && 0 == BoxesRunTime.unboxToInt(bytes._1()) && 60 == BoxesRunTime.unboxToInt(bytes._2()) && 0 == BoxesRunTime.unboxToInt(bytes._3()) && 0 == BoxesRunTime.unboxToInt(bytes._4()))
                s1 = EncodingHeuristics.EncodingNames..MODULE$.unusualUCS4();
            else
            if(bytes != null && 0 == BoxesRunTime.unboxToInt(bytes._1()) && 60 == BoxesRunTime.unboxToInt(bytes._2()) && 0 == BoxesRunTime.unboxToInt(bytes._3()) && 63 == BoxesRunTime.unboxToInt(bytes._4()))
                s1 = EncodingHeuristics.EncodingNames..MODULE$.bigUTF16();
            else
            if(bytes != null && 60 == BoxesRunTime.unboxToInt(bytes._1()) && 0 == BoxesRunTime.unboxToInt(bytes._2()) && 63 == BoxesRunTime.unboxToInt(bytes._3()) && 0 == BoxesRunTime.unboxToInt(bytes._4()))
                s1 = EncodingHeuristics.EncodingNames..MODULE$.littleUTF16();
            else
            if(bytes != null && 60 == BoxesRunTime.unboxToInt(bytes._1()) && 63 == BoxesRunTime.unboxToInt(bytes._2()) && 120 == BoxesRunTime.unboxToInt(bytes._3()) && 109 == BoxesRunTime.unboxToInt(bytes._4()))
                s1 = readASCIIEncoding$1(in, 1024);
            else
            if(bytes != null && 76 == BoxesRunTime.unboxToInt(bytes._1()) && 111 == BoxesRunTime.unboxToInt(bytes._2()) && 167 == BoxesRunTime.unboxToInt(bytes._3()) && 148 == BoxesRunTime.unboxToInt(bytes._4()))
                s1 = EncodingHeuristics.EncodingNames..MODULE$.utf8();
            else
                s1 = EncodingHeuristics.EncodingNames..MODULE$.utf8();
            ret.elem = s1;
            return resetAndRet$1(in, ret);
        } else
        {
            return resetAndRet$1(in, ret);
        }
    }

    private final String resetAndRet$1(InputStream in$1, ObjectRef ret$1)
    {
        in$1.reset();
        return (String)ret$1.elem;
    }

    private final String readASCIIEncoding$1(InputStream in$1, int bytesToRead$1)
    {
        Option option;
        byte data[] = new byte[bytesToRead$1 - 4];
        int length = in$1.read(data, 0, bytesToRead$1 - 4);
        String declaration = new String(data, 0, length, "ISO-8859-1");
        Predef$ predef$ = Predef$.MODULE$;
        Regex regexp = (new StringOps("(?m).*?encoding\\s*=\\s*[\"'](.+?)['\"]")).r();
        option = regexp.findFirstMatchIn(declaration);
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_78;
        JVM INSTR pop ;
        if(option != null)
            break MISSING_BLOCK_LABEL_97;
        break MISSING_BLOCK_LABEL_86;
        option;
        equals();
        JVM INSTR ifeq 97;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_86;
_L2:
        break MISSING_BLOCK_LABEL_97;
        String s;
        s = EncodingHeuristics.EncodingNames..MODULE$._mthdefault();
        break MISSING_BLOCK_LABEL_136;
        if(!(option instanceof Some))
            break MISSING_BLOCK_LABEL_139;
        Some some = (Some)option;
        s = (String)((scala.util.matching.Regex.MatchData)some.x()).subgroups().apply(0);
        return s;
        throw new MatchError(option);
    }

    private EncodingHeuristics$()
    {
    }

    public static final EncodingHeuristics$ MODULE$ = this;

    static 
    {
        new EncodingHeuristics$();
    }
}
