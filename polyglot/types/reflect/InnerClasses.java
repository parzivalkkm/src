// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClasses.java

package polyglot.types.reflect;

import java.io.DataInputStream;
import java.io.IOException;

// Referenced classes of package polyglot.types.reflect:
//            Attribute

public class InnerClasses extends Attribute
{
    static class Info
    {

        int classIndex;
        int outerClassIndex;
        int nameIndex;
        int modifiers;

        Info()
        {
        }
    }


    public InnerClasses(DataInputStream in, int nameIndex, int length)
        throws IOException
    {
        super(nameIndex, length);
        int count = in.readUnsignedShort();
        classes = new Info[count];
        for(int i = 0; i < count; i++)
        {
            classes[i] = new Info();
            classes[i].classIndex = in.readUnsignedShort();
            classes[i].outerClassIndex = in.readUnsignedShort();
            classes[i].nameIndex = in.readUnsignedShort();
            classes[i].modifiers = in.readUnsignedShort();
        }

    }

    Info classes[];
}
