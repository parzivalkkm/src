// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeRewriter.java

package org.jf.dexlib2.rewriter;


// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter

public class TypeRewriter
    implements Rewriter
{

    public TypeRewriter()
    {
    }

    public String rewrite(String value)
    {
        if(value.length() > 0 && value.charAt(0) == '[')
        {
            int dimensions;
            for(dimensions = 0; value.charAt(dimensions) == '['; dimensions++);
            String unwrappedType = value.substring(dimensions);
            String rewrittenType = rewriteUnwrappedType(unwrappedType);
            if(unwrappedType != rewrittenType)
                return (new StringBuilder(dimensions + rewrittenType.length())).append(value, 0, dimensions).append(rewrittenType).toString();
            else
                return value;
        } else
        {
            return rewriteUnwrappedType(value);
        }
    }

    protected String rewriteUnwrappedType(String value)
    {
        return value;
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((String)obj);
    }
}
