// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextFormatEscaper.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            ByteString

final class TextFormatEscaper
{
    private static interface ByteSequence
    {

        public abstract int size();

        public abstract byte byteAt(int i);
    }


    private TextFormatEscaper()
    {
    }

    static String escapeBytes(ByteSequence input)
    {
        StringBuilder builder = new StringBuilder(input.size());
        for(int i = 0; i < input.size(); i++)
        {
            byte b = input.byteAt(i);
            switch(b)
            {
            case 7: // '\007'
                builder.append("\\a");
                break;

            case 8: // '\b'
                builder.append("\\b");
                break;

            case 12: // '\f'
                builder.append("\\f");
                break;

            case 10: // '\n'
                builder.append("\\n");
                break;

            case 13: // '\r'
                builder.append("\\r");
                break;

            case 9: // '\t'
                builder.append("\\t");
                break;

            case 11: // '\013'
                builder.append("\\v");
                break;

            case 92: // '\\'
                builder.append("\\\\");
                break;

            case 39: // '\''
                builder.append("\\'");
                break;

            case 34: // '"'
                builder.append("\\\"");
                break;

            default:
                if(b >= 32 && b <= 126)
                {
                    builder.append((char)b);
                } else
                {
                    builder.append('\\');
                    builder.append((char)(48 + (b >>> 6 & 3)));
                    builder.append((char)(48 + (b >>> 3 & 7)));
                    builder.append((char)(48 + (b & 7)));
                }
                break;
            }
        }

        return builder.toString();
    }

    static String escapeBytes(ByteString input)
    {
        return escapeBytes(new ByteSequence(input) {

            public int size()
            {
                return input.size();
            }

            public byte byteAt(int offset)
            {
                return input.byteAt(offset);
            }

            final ByteString val$input;

            
            {
                input = bytestring;
                super();
            }
        }
);
    }

    static String escapeBytes(byte input[])
    {
        return escapeBytes(new ByteSequence(input) {

            public int size()
            {
                return input.length;
            }

            public byte byteAt(int offset)
            {
                return input[offset];
            }

            final byte val$input[];

            
            {
                input = abyte0;
                super();
            }
        }
);
    }

    static String escapeText(String input)
    {
        return escapeBytes(ByteString.copyFromUtf8(input));
    }

    static String escapeDoubleQuotesAndBackslashes(String input)
    {
        return input.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
