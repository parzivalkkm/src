// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Description.java

package org.hamcrest;


// Referenced classes of package org.hamcrest:
//            SelfDescribing

public interface Description
{
    public static final class NullDescription
        implements Description
    {

        public Description appendDescriptionOf(SelfDescribing value)
        {
            return this;
        }

        public Description appendList(String start, String separator, String end, Iterable iterable)
        {
            return this;
        }

        public Description appendText(String text)
        {
            return this;
        }

        public Description appendValue(Object value)
        {
            return this;
        }

        public transient Description appendValueList(String start, String separator, String end, Object aobj[])
        {
            return this;
        }

        public Description appendValueList(String start, String separator, String end, Iterable iterable)
        {
            return this;
        }

        public String toString()
        {
            return "";
        }

        public NullDescription()
        {
        }
    }


    public abstract Description appendText(String s);

    public abstract Description appendDescriptionOf(SelfDescribing selfdescribing);

    public abstract Description appendValue(Object obj);

    public transient abstract Description appendValueList(String s, String s1, String s2, Object aobj[]);

    public abstract Description appendValueList(String s, String s1, String s2, Iterable iterable);

    public abstract Description appendList(String s, String s1, String s2, Iterable iterable);

    public static final Description NONE = new NullDescription();

}
