// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.i18n.filter;


// Referenced classes of package org.bouncycastle.i18n.filter:
//            Filter

public class HTMLFilter
    implements Filter
{

    public HTMLFilter()
    {
    }

    public String doFilter(String s)
    {
        StringBuffer stringbuffer = new StringBuffer(s);
        for(int i = 0; i < stringbuffer.length(); i += 4)
        {
            char c = stringbuffer.charAt(i);
            switch(c)
            {
            case 60: // '<'
                stringbuffer.replace(i, i + 1, "&#60");
                break;

            case 62: // '>'
                stringbuffer.replace(i, i + 1, "&#62");
                break;

            case 40: // '('
                stringbuffer.replace(i, i + 1, "&#40");
                break;

            case 41: // ')'
                stringbuffer.replace(i, i + 1, "&#41");
                break;

            case 35: // '#'
                stringbuffer.replace(i, i + 1, "&#35");
                break;

            case 38: // '&'
                stringbuffer.replace(i, i + 1, "&#38");
                break;

            case 34: // '"'
                stringbuffer.replace(i, i + 1, "&#34");
                break;

            case 39: // '\''
                stringbuffer.replace(i, i + 1, "&#39");
                break;

            case 37: // '%'
                stringbuffer.replace(i, i + 1, "&#37");
                break;

            case 59: // ';'
                stringbuffer.replace(i, i + 1, "&#59");
                break;

            case 43: // '+'
                stringbuffer.replace(i, i + 1, "&#43");
                break;

            case 45: // '-'
                stringbuffer.replace(i, i + 1, "&#45");
                break;

            case 36: // '$'
            case 42: // '*'
            case 44: // ','
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
            case 58: // ':'
            case 61: // '='
            default:
                i -= 3;
                break;
            }
        }

        return stringbuffer.toString();
    }

    public String doFilterUrl(String s)
    {
        return doFilter(s);
    }
}
