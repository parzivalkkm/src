// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParamUtil.java

package org.jf.dexlib2.immutable.util;

import java.util.Iterator;
import org.jf.dexlib2.immutable.ImmutableMethodParameter;

public class ParamUtil
{

    public ParamUtil()
    {
    }

    private static int findTypeEnd(String str, int index)
    {
        char c = str.charAt(index);
        switch(c)
        {
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 70: // 'F'
        case 73: // 'I'
        case 74: // 'J'
        case 83: // 'S'
        case 90: // 'Z'
            return index + 1;

        case 76: // 'L'
            while(str.charAt(index++) != ';') ;
            return index;

        case 91: // '['
            while(str.charAt(index++) != '[') ;
            return findTypeEnd(str, index);

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            throw new IllegalArgumentException(String.format("Param string \"%s\" contains invalid type prefix: %s", new Object[] {
                str, Character.toString(c)
            }));
        }
    }

    public static Iterable parseParamString(final String params)
    {
        return new Iterable() {

            public Iterator iterator()
            {
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return index < params.length();
                    }

                    public ImmutableMethodParameter next()
                    {
                        int end = ParamUtil.findTypeEnd(params, index);
                        String ret = params.substring(index, end);
                        index = end;
                        return new ImmutableMethodParameter(ret, null, null);
                    }

                    public void remove()
                    {
                        throw new UnsupportedOperationException();
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    private int index;
                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                        index = 0;
                    }
                }
;
            }

            final String val$params;

            
            {
                params = s;
                super();
            }
        }
;
    }

}
