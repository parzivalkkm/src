// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TMap.java

package gnu.trove.map;

import gnu.trove.function.TObjectFunction;
import gnu.trove.procedure.TObjectObjectProcedure;
import gnu.trove.procedure.TObjectProcedure;
import java.util.Map;

public interface TMap
    extends Map
{

    public abstract Object putIfAbsent(Object obj, Object obj1);

    public abstract boolean forEachKey(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachValue(TObjectProcedure tobjectprocedure);

    public abstract boolean forEachEntry(TObjectObjectProcedure tobjectobjectprocedure);

    public abstract boolean retainEntries(TObjectObjectProcedure tobjectobjectprocedure);

    public abstract void transformValues(TObjectFunction tobjectfunction);
}
