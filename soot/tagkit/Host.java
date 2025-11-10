// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Host.java

package soot.tagkit;

import java.util.List;

// Referenced classes of package soot.tagkit:
//            Tag

public interface Host
{

    public abstract List getTags();

    public abstract Tag getTag(String s);

    public abstract void addTag(Tag tag);

    public abstract void removeTag(String s);

    public abstract boolean hasTag(String s);

    public abstract void removeAllTags();

    public abstract void addAllTagsOf(Host host);

    public abstract int getJavaSourceStartLineNumber();

    public abstract int getJavaSourceStartColumnNumber();
}
