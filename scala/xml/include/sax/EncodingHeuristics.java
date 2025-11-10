// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodingHeuristics.scala

package scala.xml.include.sax;

import java.io.InputStream;

// Referenced classes of package scala.xml.include.sax:
//            EncodingHeuristics$

public final class EncodingHeuristics
{
    public static class EncodingNames.
    {

        public String bigUCS4()
        {
            return bigUCS4;
        }

        public String littleUCS4()
        {
            return littleUCS4;
        }

        public String unusualUCS4()
        {
            return unusualUCS4;
        }

        public String bigUTF16()
        {
            return bigUTF16;
        }

        public String littleUTF16()
        {
            return littleUTF16;
        }

        public String utf8()
        {
            return utf8;
        }

        public String _mthdefault()
        {
            return _flddefault;
        }

        public static final EncodingNames. MODULE$ = this;
        private final String bigUCS4 = "UCS-4";
        private final String littleUCS4 = "UCS-4";
        private final String unusualUCS4 = "UCS-4";
        private final String bigUTF16 = "UTF-16BE";
        private final String littleUTF16 = "UTF-16LE";
        private final String utf8 = "UTF-8";
        private final String _flddefault = utf8();

        static 
        {
            new EncodingNames.();
        }

        public EncodingNames.()
        {
        }
    }


    public static String readEncodingFromStream(InputStream inputstream)
    {
        return EncodingHeuristics$.MODULE$.readEncodingFromStream(inputstream);
    }
}
