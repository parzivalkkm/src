// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.i18n.filter;


// Referenced classes of package org.bouncycastle.i18n.filter:
//            Filter

public class SQLFilter
    implements Filter
{

    public SQLFilter()
    {
    }

    public String doFilter(String s)
    {
        StringBuffer stringbuffer = new StringBuffer(s);
        for(int i = 0; i < stringbuffer.length(); i++)
        {
            char c = stringbuffer.charAt(i);
            switch(c)
            {
            case 39: // '\''
                stringbuffer.replace(i, i + 1, "\\'");
                i++;
                break;

            case 34: // '"'
                stringbuffer.replace(i, i + 1, "\\\"");
                i++;
                break;

            case 61: // '='
                stringbuffer.replace(i, i + 1, "\\=");
                i++;
                break;

            case 45: // '-'
                stringbuffer.replace(i, i + 1, "\\-");
                i++;
                break;

            case 47: // '/'
                stringbuffer.replace(i, i + 1, "\\/");
                i++;
                break;

            case 92: // '\\'
                stringbuffer.replace(i, i + 1, "\\\\");
                i++;
                break;

            case 59: // ';'
                stringbuffer.replace(i, i + 1, "\\;");
                i++;
                break;

            case 13: // '\r'
                stringbuffer.replace(i, i + 1, "\\r");
                i++;
                break;

            case 10: // '\n'
                stringbuffer.replace(i, i + 1, "\\n");
                i++;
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
