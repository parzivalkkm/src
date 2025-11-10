// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractHost.java

package soot.tagkit;

import java.util.*;

// Referenced classes of package soot.tagkit:
//            Tag, SourceLnPosTag, LineNumberTag, Host

public class AbstractHost
    implements Host
{

    public AbstractHost()
    {
        mTagList = null;
    }

    public List getTags()
    {
        return mTagList != null ? mTagList : Collections.emptyList();
    }

    public void removeTag(String aName)
    {
        int tagIndex = searchForTag(aName);
        if(tagIndex != -1)
            mTagList.remove(tagIndex);
    }

    private int searchForTag(String aName)
    {
        if(mTagList != null)
        {
            int i = 0;
            for(Iterator iterator = mTagList.iterator(); iterator.hasNext();)
            {
                Tag tag = (Tag)iterator.next();
                if(tag != null && tag.getName().equals(aName))
                    return i;
                i++;
            }

        }
        return -1;
    }

    public Tag getTag(String aName)
    {
        int tagIndex = searchForTag(aName);
        return tagIndex != -1 ? (Tag)mTagList.get(tagIndex) : null;
    }

    public boolean hasTag(String aName)
    {
        return searchForTag(aName) != -1;
    }

    public void addTag(Tag t)
    {
        if(mTagList == null)
            mTagList = new ArrayList(1);
        mTagList.add(t);
    }

    public void removeAllTags()
    {
        mTagList = null;
    }

    public void addAllTagsOf(Host h)
    {
        List tags = h.getTags();
        if(!tags.isEmpty())
        {
            if(mTagList == null)
                mTagList = new ArrayList(tags.size());
            mTagList.addAll(tags);
        }
    }

    public int getJavaSourceStartLineNumber()
    {
        if(line <= 0)
        {
            SourceLnPosTag tag = (SourceLnPosTag)getTag("SourceLnPosTag");
            if(tag != null)
            {
                line = tag.startLn();
            } else
            {
                LineNumberTag tag2 = (LineNumberTag)getTag("LineNumberTag");
                line = tag2 != null ? tag2.getLineNumber() : -1;
            }
        }
        return line;
    }

    public int getJavaSourceStartColumnNumber()
    {
        if(col <= 0)
        {
            SourceLnPosTag tag = (SourceLnPosTag)getTag("SourceLnPosTag");
            col = tag != null ? tag.startPos() : -1;
        }
        return col;
    }

    protected int line;
    protected int col;
    protected List mTagList;
}
