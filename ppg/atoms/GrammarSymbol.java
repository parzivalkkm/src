// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GrammarSymbol.java

package ppg.atoms;

import ppg.util.CodeWriter;
import ppg.util.Equatable;

// Referenced classes of package ppg.atoms:
//            GrammarPart

public abstract class GrammarSymbol extends GrammarPart
    implements Equatable
{

    public GrammarSymbol()
    {
    }

    public String getName()
    {
        return name;
    }

    public void unparse(CodeWriter cw)
    {
        cw.begin(0);
        cw.write(name);
        if(label != null)
            cw.write(":" + label);
        cw.end();
    }

    public String toString()
    {
        String result = name;
        if(label != null)
            result = result + ":" + label;
        return result;
    }

    protected String name;
    protected String label;
}
