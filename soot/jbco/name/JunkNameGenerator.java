// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JunkNameGenerator.java

package soot.jbco.name;


// Referenced classes of package soot.jbco.name:
//            AbstractNameGenerator, NameGenerator

public class JunkNameGenerator extends AbstractNameGenerator
    implements NameGenerator
{

    public JunkNameGenerator()
    {
    }

    protected char[][] getChars()
    {
        return stringChars;
    }

    private static final char stringChars[][] = {
        {
            'S', '5', '$'
        }, {
            'l', '1', 'I'
        }, {
            '_'
        }
    };

}
