// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DuplicateKeyException.java

package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.constructor:
//            ConstructorException

public class DuplicateKeyException extends ConstructorException
{

    protected DuplicateKeyException(Mark contextMark, Object key, Mark problemMark)
    {
        super("while constructing a mapping", contextMark, (new StringBuilder()).append("found duplicate key ").append(key).toString(), problemMark);
    }
}
