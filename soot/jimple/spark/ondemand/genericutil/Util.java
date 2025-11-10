// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package soot.jimple.spark.ondemand.genericutil;

import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.security.Permission;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.jimple.spark.ondemand.genericutil:
//            Predicate, ObjectVisitor, Mapper

public class Util
{

    public Util()
    {
    }

    public static long fact(long n_)
    {
        long result = 1L;
        for(long i = 1L; i <= n_; i++)
            result *= i;

        return result;
    }

    public static BigInteger fact(BigInteger n_)
    {
        BigInteger result = BigInteger.ONE;
        for(BigInteger i = BigInteger.ONE; i.compareTo(n_) <= 0; i = i.add(BigInteger.ONE))
            result = result.multiply(i);

        return result;
    }

    public static double fact(double n_)
    {
        n_ += 9.9999999999999995E-007D;
        double result = 1.0D;
        for(double i = 1.0D; i <= n_; i++)
            result *= i;

        return result;
    }

    public static int fact(int n_)
    {
        int result = 1;
        for(int i = 1; i <= n_; i++)
            result *= i;

        return result;
    }

    public static int binaryLogUp(int n_)
    {
        int k;
        for(k = 0; 1 << k < n_; k++);
        return k;
    }

    public static int binaryLogUp(long n_)
    {
        int k;
        for(k = 0; 1L << k < n_; k++);
        return k;
    }

    public static String str(int ints_[])
    {
        StringBuffer s = new StringBuffer();
        s.append("[");
        for(int i = 0; i < ints_.length; i++)
        {
            if(i > 0)
                s.append(", ");
            s.append(ints_[i]);
        }

        s.append("]");
        return s.toString();
    }

    public static String objArrayToString(Object o[])
    {
        return objArrayToString(o, "[", "]", ", ");
    }

    public static String objArrayToString(Object o[], String start, String end, String sep)
    {
        StringBuffer s = new StringBuffer();
        s.append(start);
        for(int i = 0; i < o.length; i++)
        {
            if(o[i] == null)
                continue;
            if(i > 0)
                s.append(sep);
            s.append(o[i].toString());
        }

        s.append(end);
        return s.toString();
    }

    public static String str(Throwable thrown_)
    {
        ByteArrayOutputStream traceDump = new ByteArrayOutputStream();
        PrintWriter w = new PrintWriter(traceDump);
        logger.error(thrown_.getMessage(), thrown_);
        w.close();
        return traceDump.toString();
    }

    public static boolean forSome(Collection c_, Predicate p_)
    {
        for(Iterator iterator = c_.iterator(); iterator.hasNext();)
        {
            Object t = iterator.next();
            if(p_.test(t))
                return true;
        }

        return false;
    }

    public static Object find(Collection c_, Predicate p_)
    {
        for(Iterator iter = c_.iterator(); iter.hasNext();)
        {
            Object obj = iter.next();
            if(p_.test(obj))
                return obj;
        }

        return null;
    }

    public static Collection findAll(Collection c_, Predicate p_)
    {
        Collection result = new LinkedList();
        Iterator iter = c_.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Object obj = iter.next();
            if(p_.test(obj))
                result.add(obj);
        } while(true);
        return result;
    }

    public static boolean forAll(Collection c_, Predicate p_)
    {
        for(Iterator iterator = c_.iterator(); iterator.hasNext();)
        {
            Object t = iterator.next();
            if(!p_.test(t))
                return false;
        }

        return true;
    }

    public static void doForAll(Collection c_, ObjectVisitor v_)
    {
        for(Iterator iter = c_.iterator(); iter.hasNext(); v_.visit(iter.next()));
    }

    public static List map(List srcList, Mapper mapper_)
    {
        ArrayList result = new ArrayList();
        for(Iterator srcIter = srcList.iterator(); srcIter.hasNext(); result.add(mapper_.map(srcIter.next())));
        return result;
    }

    public static List filter(Collection src_, Predicate pred_)
    {
        ArrayList result = new ArrayList();
        Iterator srcIter = src_.iterator();
        do
        {
            if(!srcIter.hasNext())
                break;
            Object curElem = srcIter.next();
            if(pred_.test(curElem))
                result.add(curElem);
        } while(true);
        return result;
    }

    public static void filter(Collection src_, Predicate pred_, List result_)
    {
        Iterator iterator = src_.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object t = iterator.next();
            if(pred_.test(t))
                result_.add(t);
        } while(true);
    }

    public static Set mapToSet(Collection srcSet, Mapper mapper_)
    {
        HashSet result = new HashSet();
        for(Iterator srcIter = srcSet.iterator(); srcIter.hasNext(); result.add(mapper_.map(srcIter.next())));
        return result;
    }

    public static int[] realloc(int data_[], int newSize_)
    {
        if(data_.length < newSize_)
        {
            int newData[] = new int[newSize_];
            System.arraycopy(data_, 0, newData, 0, data_.length);
            return newData;
        } else
        {
            return data_;
        }
    }

    public static void clear(BitSet bitSet_)
    {
        bitSet_.and(EMPTY_BITSET);
    }

    public static String replaceAll(String str_, String sub_, String newSub_)
    {
        if(str_.indexOf(sub_) == -1)
            return str_;
        int subLen = sub_.length();
        StringBuffer result = new StringBuffer(str_);
        int idx;
        while((idx = result.toString().indexOf(sub_)) >= 0) 
            result.replace(idx, idx + subLen, newSub_);
        return result.toString();
    }

    public static String removeAll(String str_, String sub_)
    {
        return replaceAll(str_, sub_, "");
    }

    public static String objectFieldsToString(Object obj)
    {
        SecurityManager oldsecurity = System.getSecurityManager();
        System.setSecurityManager(new SecurityManager() {

            public void checkPermission(Permission permission)
            {
            }

        }
);
        Class c = obj.getClass();
        StringBuffer buf = new StringBuffer(removePackageName(c.getName()));
        for(; c != java/lang/Object; c = c.getSuperclass())
        {
            Field fields[] = c.getDeclaredFields();
            if(fields.length > 0)
                buf = buf.append(" (");
            for(int i = 0; i < fields.length; i++)
            {
                fields[i].setAccessible(true);
                try
                {
                    Class type = fields[i].getType();
                    String name = fields[i].getName();
                    Object value = fields[i].get(obj);
                    buf = buf.append(name);
                    buf = buf.append("=");
                    buf = buf.append(value != null ? value.toString() : "null");
                    buf = buf.append(" : ");
                    buf = buf.append(removePackageName(type.getName()));
                }
                catch(IllegalAccessException e)
                {
                    logger.error(e.getMessage(), e);
                }
                buf = buf.append(i + 1 < fields.length ? "," : ")");
            }

        }

        System.setSecurityManager(oldsecurity);
        return buf.toString();
    }

    public static String removePackageName(String fully_qualified_name_)
    {
        if(fully_qualified_name_ == null)
            return null;
        int lastdot = fully_qualified_name_.lastIndexOf('.');
        if(lastdot < 0)
            return "";
        else
            return fully_qualified_name_.substring(lastdot + 1);
    }

    public static int hashArray(Object objs[])
    {
        int ret = 1;
        for(int i = 0; i < objs.length; i++)
            ret = 31 * ret + (objs[i] != null ? objs[i].hashCode() : 0);

        return ret;
    }

    public static boolean arrayContains(Object arr[], Object obj, int size)
    {
        if(!$assertionsDisabled && obj == null)
            throw new AssertionError();
        for(int i = 0; i < size; i++)
            if(arr[i] != null && arr[i].equals(obj))
                return true;

        return false;
    }

    public static String toStringNull(Object o)
    {
        return o != null ? (new StringBuilder()).append("[").append(o.toString()).append("]").toString() : "";
    }

    public static boolean intersecting(Set s1, Set s2)
    {
        return forSome(s1, new Predicate(s2) {

            public boolean test(Object obj)
            {
                return s2.contains(obj);
            }

            final Set val$s2;

            
            {
                s2 = set;
                super();
            }
        }
);
    }

    public static boolean stringContains(String str, String subStr)
    {
        return str.indexOf(subStr) != -1;
    }

    public static int getInt(Integer i)
    {
        return i != null ? i.intValue() : 0;
    }

    public static String topLevelTypeString(String typeStr)
    {
        int dollarIndex = typeStr.indexOf('$');
        String topLevelTypeStr = dollarIndex != -1 ? typeStr.substring(0, dollarIndex) : typeStr;
        return topLevelTypeStr;
    }

    public static void addIfNotNull(Object val, Collection vals)
    {
        if(val != null)
            vals.add(val);
    }

    public static List pickNAtRandom(List vals, int n, long seed)
    {
        if(vals.size() <= n)
            return vals;
        HashSet elems = new HashSet();
        Random rand = new Random(seed);
        for(int i = 0; i < n; i++)
        {
            boolean added = true;
            do
            {
                int randIndex = rand.nextInt(n);
                added = elems.add(vals.get(randIndex));
            } while(!added);
        }

        return new ArrayList(elems);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/ondemand/genericutil/Util);
    public static final BitSet EMPTY_BITSET = new BitSet();
    public static final boolean FULLY_QUALIFIED_NAMES = false;
    static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/genericutil/Util.desiredAssertionStatus();

}
