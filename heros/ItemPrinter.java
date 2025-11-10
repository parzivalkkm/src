// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ItemPrinter.java

package heros;


public interface ItemPrinter
{

    public abstract String printNode(Object obj, Object obj1);

    public abstract String printFact(Object obj);

    public abstract String printMethod(Object obj);

    public static final ItemPrinter DEFAULT_PRINTER = new ItemPrinter() {

        public String printNode(Object node, Object parentMethod)
        {
            return node.toString();
        }

        public String printFact(Object fact)
        {
            return fact.toString();
        }

        public String printMethod(Object method)
        {
            return method.toString();
        }

    }
;

}
