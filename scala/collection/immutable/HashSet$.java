// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashSet.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.collection.GenTraversable;
import scala.collection.generic.*;

// Referenced classes of package scala.collection.immutable:
//            HashSet

public final class HashSet$ extends ImmutableSetFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return setCanBuildFrom();
    }

    public HashSet empty()
    {
        return HashSet.EmptyHashSet..MODULE$;
    }

    public HashSet.HashTrieSet scala$collection$immutable$HashSet$$makeHashTrieSet(int hash0, HashSet elem0, int hash1, HashSet elem1, int level)
    {
        int index0;
        int index1;
        index0 = hash0 >>> level & 0x1f;
        index1 = hash1 >>> level & 0x1f;
        if(index0 == index1) goto _L2; else goto _L1
_L1:
        int bitmap;
        HashSet elems[];
        bitmap = 1 << index0 | 1 << index1;
        elems = new HashSet[2];
        if(index0 < index1)
        {
            elems[0] = elem0;
            elems[1] = elem1;
        } else
        {
            elems[0] = elem1;
            elems[1] = elem0;
        }
        new HashSet.HashTrieSet(bitmap, elems, elem0.size() + elem1.size());
          goto _L3
_L2:
        HashSet elems[];
        int bitmap;
        HashSet.HashTrieSet child;
        elems = new HashSet[1];
        bitmap = 1 << index0;
        child = scala$collection$immutable$HashSet$$makeHashTrieSet(hash0, elem0, hash1, elem1, level + 5);
        elems[0] = child;
        new HashSet.HashTrieSet(bitmap, elems, child.size());
_L3:
        return;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenTraversable empty()
    {
        return empty();
    }

    private HashSet$()
    {
    }

    public static final HashSet$ MODULE$ = this;

    static 
    {
        new HashSet$();
    }
}
