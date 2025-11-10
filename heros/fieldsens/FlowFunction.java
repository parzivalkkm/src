// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowFunction.java

package heros.fieldsens;

import heros.fieldsens.structs.WrappedFact;
import java.util.Set;

// Referenced classes of package heros.fieldsens:
//            AccessPathHandler, AccessPath

public interface FlowFunction
{
    public static class ReadFieldConstraint
        implements Constraint
    {

        public AccessPath applyToAccessPath(AccessPath accPath)
        {
            return accPath.append(new Object[] {
                fieldRef
            });
        }

        public String toString()
        {
            return fieldRef.toString();
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (fieldRef != null ? fieldRef.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(!(obj instanceof ReadFieldConstraint))
                return false;
            ReadFieldConstraint other = (ReadFieldConstraint)obj;
            if(fieldRef == null)
            {
                if(other.fieldRef != null)
                    return false;
            } else
            if(!fieldRef.equals(other.fieldRef))
                return false;
            return true;
        }

        public boolean canBeAppliedTo(AccessPath accPath)
        {
            return !accPath.isAccessInExclusions(fieldRef);
        }

        private Object fieldRef;

        public ReadFieldConstraint(Object fieldRef)
        {
            this.fieldRef = fieldRef;
        }
    }

    public static class WriteFieldConstraint
        implements Constraint
    {

        public AccessPath applyToAccessPath(AccessPath accPath)
        {
            return accPath.appendExcludedFieldReference(new Object[] {
                fieldRef
            });
        }

        public String toString()
        {
            return (new StringBuilder()).append("^").append(fieldRef.toString()).toString();
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (fieldRef != null ? fieldRef.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(!(obj instanceof WriteFieldConstraint))
                return false;
            WriteFieldConstraint other = (WriteFieldConstraint)obj;
            if(fieldRef == null)
            {
                if(other.fieldRef != null)
                    return false;
            } else
            if(!fieldRef.equals(other.fieldRef))
                return false;
            return true;
        }

        public boolean canBeAppliedTo(AccessPath accPath)
        {
            return true;
        }

        private Object fieldRef;

        public WriteFieldConstraint(Object fieldRef)
        {
            this.fieldRef = fieldRef;
        }
    }

    public static interface Constraint
    {

        public abstract AccessPath applyToAccessPath(AccessPath accesspath);

        public abstract boolean canBeAppliedTo(AccessPath accesspath);
    }

    public static class ConstrainedFact
    {

        public WrappedFact getFact()
        {
            return fact;
        }

        public Constraint getConstraint()
        {
            return constraint;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (constraint != null ? constraint.hashCode() : 0);
            result = 31 * result + (fact != null ? fact.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(!(obj instanceof ConstrainedFact))
                return false;
            ConstrainedFact other = (ConstrainedFact)obj;
            if(constraint == null)
            {
                if(other.constraint != null)
                    return false;
            } else
            if(!constraint.equals(other.constraint))
                return false;
            if(fact == null)
            {
                if(other.fact != null)
                    return false;
            } else
            if(!fact.equals(other.fact))
                return false;
            return true;
        }

        public String toString()
        {
            return (new StringBuilder()).append(fact.toString()).append("<").append(constraint).append(">").toString();
        }

        private WrappedFact fact;
        private Constraint constraint;

        ConstrainedFact(WrappedFact fact)
        {
            this.fact = fact;
            constraint = null;
        }

        ConstrainedFact(WrappedFact fact, Constraint constraint)
        {
            this.fact = fact;
            this.constraint = constraint;
        }
    }


    public abstract Set computeTargets(Object obj, AccessPathHandler accesspathhandler);
}
