// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HorrorNameGenerator.java

package soot.jbco.name;


// Referenced classes of package soot.jbco.name:
//            AbstractNameGenerator, NameGenerator

public class HorrorNameGenerator extends AbstractNameGenerator
    implements NameGenerator
{

    public HorrorNameGenerator()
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
            'l', '1', 'I', '\u0399'
        }, {
            '0', 'O', '\u041E', '\u039F', '\u0555'
        }, {
            'o', '\u043E', '\u03BF'
        }, {
            'T', '\u0422', '\u03A4'
        }, {
            'H', '\u041D', '\u0397'
        }, {
            'E', '\u0415', '\u0395'
        }, {
            'P', '\u0420', '\u03A1'
        }, {
            'B', '\u0412', '\u0392'
        }, {
            '_'
        }
    };

}
