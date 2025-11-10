// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceEntry.java

package com.google.common.cache;


// Referenced classes of package com.google.common.cache:
//            LocalCache

interface ReferenceEntry
{

    public abstract LocalCache.ValueReference getValueReference();

    public abstract void setValueReference(LocalCache.ValueReference valuereference);

    public abstract ReferenceEntry getNext();

    public abstract int getHash();

    public abstract Object getKey();

    public abstract long getAccessTime();

    public abstract void setAccessTime(long l);

    public abstract ReferenceEntry getNextInAccessQueue();

    public abstract void setNextInAccessQueue(ReferenceEntry referenceentry);

    public abstract ReferenceEntry getPreviousInAccessQueue();

    public abstract void setPreviousInAccessQueue(ReferenceEntry referenceentry);

    public abstract long getWriteTime();

    public abstract void setWriteTime(long l);

    public abstract ReferenceEntry getNextInWriteQueue();

    public abstract void setNextInWriteQueue(ReferenceEntry referenceentry);

    public abstract ReferenceEntry getPreviousInWriteQueue();

    public abstract void setPreviousInWriteQueue(ReferenceEntry referenceentry);
}
