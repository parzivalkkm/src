// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JoinHandlingNode.java

package heros.solver;

import java.util.Arrays;

public interface JoinHandlingNode
{
    public static class JoinKey
    {

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + Arrays.hashCode(elements);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            JoinKey other = (JoinKey)obj;
            return Arrays.equals(elements, other.elements);
        }

        private Object elements[];

        public transient JoinKey(Object elements[])
        {
            this.elements = elements;
        }
    }


    public abstract boolean handleJoin(Object obj);

    public abstract JoinKey createJoinKey();

    public abstract void setCallingContext(Object obj);
}
