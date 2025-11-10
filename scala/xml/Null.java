// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Null.scala

package scala.xml;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.Null$;

// Referenced classes of package scala.xml:
//            Null$, NamespaceBinding, Equality, Node, 
//            MetaData

public final class Null
{

    public static Iterator productIterator()
    {
        return Null$.MODULE$.productIterator();
    }

    public static Object productElement(int i)
    {
        return Null$.MODULE$.productElement(i);
    }

    public static int productArity()
    {
        return Null$.MODULE$.productArity();
    }

    public static String productPrefix()
    {
        return Null$.MODULE$.productPrefix();
    }

    public static NamespaceBinding append$default$2()
    {
        return Null$.MODULE$.append$default$2();
    }

    public static scala.xml.Null$ remove(String s, NamespaceBinding namespacebinding, String s1)
    {
        return Null$.MODULE$.remove(s, namespacebinding, s1);
    }

    public static scala.xml.Null$ remove(String s)
    {
        return Null$.MODULE$.remove(s);
    }

    public static boolean wellformed(NamespaceBinding namespacebinding)
    {
        return Null$.MODULE$.wellformed(namespacebinding);
    }

    public static StringBuilder buildString(StringBuilder stringbuilder)
    {
        return Null$.MODULE$.buildString(stringbuilder);
    }

    public static String toString()
    {
        return Null$.MODULE$.toString();
    }

    public static Seq apply(String s)
    {
        return Null$.MODULE$.apply(s);
    }

    public static Null$ apply(String s, NamespaceBinding namespacebinding, String s1)
    {
        return Null$.MODULE$.apply(s, namespacebinding, s1);
    }

    public static boolean strict_$eq$eq(Equality equality)
    {
        return Null$.MODULE$.strict_$eq$eq(equality);
    }

    public static int length(int i)
    {
        return Null$.MODULE$.length(i);
    }

    public static int length()
    {
        return Null$.MODULE$.length();
    }

    public static boolean isPrefixed()
    {
        return Null$.MODULE$.isPrefixed();
    }

    public static Null$ value()
    {
        return Null$.MODULE$.value();
    }

    public static Null$ key()
    {
        return Null$.MODULE$.key();
    }

    public static Null$ next()
    {
        return Null$.MODULE$.next();
    }

    public static boolean hasNext()
    {
        return Null$.MODULE$.hasNext();
    }

    public static Null$ getNamespace(Node node)
    {
        return Null$.MODULE$.getNamespace(node);
    }

    public static MetaData copy(MetaData metadata)
    {
        return Null$.MODULE$.copy(metadata);
    }

    public static MetaData filter(Function1 function1)
    {
        return Null$.MODULE$.filter(function1);
    }

    public static MetaData append(MetaData metadata, NamespaceBinding namespacebinding)
    {
        return Null$.MODULE$.append(metadata, namespacebinding);
    }

    public static int size()
    {
        return Null$.MODULE$.size();
    }

    public static Iterator iterator()
    {
        return Null$.MODULE$.iterator();
    }

    public static boolean xml_$bang$eq(Object obj)
    {
        return Null$.MODULE$.xml_$bang$eq(obj);
    }

    public static boolean xml_$eq$eq(Object obj)
    {
        return Null$.MODULE$.xml_$eq$eq(obj);
    }

    public static boolean equals(Object obj)
    {
        return Null$.MODULE$.equals(obj);
    }

    public static int hashCode()
    {
        return Null$.MODULE$.hashCode();
    }

    public static boolean strict_$bang$eq(Equality equality)
    {
        return Null$.MODULE$.strict_$bang$eq(equality);
    }

    public static MetaData remove(String s, Node node, String s1)
    {
        return Null$.MODULE$.remove(s, node, s1);
    }

    public static Option get(String s, NamespaceBinding namespacebinding, String s1)
    {
        return Null$.MODULE$.get(s, namespacebinding, s1);
    }

    public static Option get(String s, Node node, String s1)
    {
        return Null$.MODULE$.get(s, node, s1);
    }

    public static Option get(String s)
    {
        return Null$.MODULE$.get(s);
    }

    public static Map asAttrMap()
    {
        return Null$.MODULE$.asAttrMap();
    }

    public static String prefixedKey()
    {
        return Null$.MODULE$.prefixedKey();
    }

    public static boolean canEqual(Object obj)
    {
        return Null$.MODULE$.canEqual(obj);
    }

    public static Seq apply(String s, Node node, String s1)
    {
        return Null$.MODULE$.apply(s, node, s1);
    }

    public static IterableView view(int i, int j)
    {
        return Null$.MODULE$.view(i, j);
    }

    public static IterableView view()
    {
        return Null$.MODULE$.view();
    }

    public static Stream toStream()
    {
        return Null$.MODULE$.toStream();
    }

    public static boolean sameElements(GenIterable geniterable)
    {
        return Null$.MODULE$.sameElements(geniterable);
    }

    public static Object zipWithIndex(CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.zipWithIndex(canbuildfrom);
    }

    public static Object zipAll(GenIterable geniterable, Object obj, Object obj1, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.zipAll(geniterable, obj, obj1, canbuildfrom);
    }

    public static Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.zip(geniterable, canbuildfrom);
    }

    public static void copyToArray(Object obj, int i, int j)
    {
        Null$.MODULE$.copyToArray(obj, i, j);
    }

    public static Object dropRight(int i)
    {
        return Null$.MODULE$.dropRight(i);
    }

    public static Object takeRight(int i)
    {
        return Null$.MODULE$.takeRight(i);
    }

    public static Iterator sliding(int i, int j)
    {
        return Null$.MODULE$.sliding(i, j);
    }

    public static Iterator sliding(int i)
    {
        return Null$.MODULE$.sliding(i);
    }

    public static Iterator grouped(int i)
    {
        return Null$.MODULE$.grouped(i);
    }

    public static Object takeWhile(Function1 function1)
    {
        return Null$.MODULE$.takeWhile(function1);
    }

    public static Object drop(int i)
    {
        return Null$.MODULE$.drop(i);
    }

    public static Object take(int i)
    {
        return Null$.MODULE$.take(i);
    }

    public static Object slice(int i, int j)
    {
        return Null$.MODULE$.slice(i, j);
    }

    public static Object head()
    {
        return Null$.MODULE$.head();
    }

    public static Iterator toIterator()
    {
        return Null$.MODULE$.toIterator();
    }

    public static Iterable toIterable()
    {
        return Null$.MODULE$.toIterable();
    }

    public static Object reduceRight(Function2 function2)
    {
        return Null$.MODULE$.reduceRight(function2);
    }

    public static Object foldRight(Object obj, Function2 function2)
    {
        return Null$.MODULE$.foldRight(obj, function2);
    }

    public static boolean isEmpty()
    {
        return Null$.MODULE$.isEmpty();
    }

    public static Option find(Function1 function1)
    {
        return Null$.MODULE$.find(function1);
    }

    public static boolean exists(Function1 function1)
    {
        return Null$.MODULE$.exists(function1);
    }

    public static boolean forall(Function1 function1)
    {
        return Null$.MODULE$.forall(function1);
    }

    public static void foreach(Function1 function1)
    {
        Null$.MODULE$.foreach(function1);
    }

    public static Iterable toCollection(Object obj)
    {
        return Null$.MODULE$.toCollection(obj);
    }

    public static Iterable thisCollection()
    {
        return Null$.MODULE$.thisCollection();
    }

    public static Iterable seq()
    {
        return Null$.MODULE$.seq();
    }

    public static GenericCompanion companion()
    {
        return Null$.MODULE$.companion();
    }

    public static Object $div$colon$bslash(Object obj, Function2 function2)
    {
        return Null$.MODULE$.$div$colon$bslash(obj, function2);
    }

    public static StringBuilder addString(StringBuilder stringbuilder)
    {
        return Null$.MODULE$.addString(stringbuilder);
    }

    public static StringBuilder addString(StringBuilder stringbuilder, String s)
    {
        return Null$.MODULE$.addString(stringbuilder, s);
    }

    public static StringBuilder addString(StringBuilder stringbuilder, String s, String s1, String s2)
    {
        return Null$.MODULE$.addString(stringbuilder, s, s1, s2);
    }

    public static String mkString()
    {
        return Null$.MODULE$.mkString();
    }

    public static String mkString(String s)
    {
        return Null$.MODULE$.mkString(s);
    }

    public static String mkString(String s, String s1, String s2)
    {
        return Null$.MODULE$.mkString(s, s1, s2);
    }

    public static Map toMap(scala.Predef..less.colon.less less1)
    {
        return Null$.MODULE$.toMap(less1);
    }

    public static Vector toVector()
    {
        return Null$.MODULE$.toVector();
    }

    public static Set toSet()
    {
        return Null$.MODULE$.toSet();
    }

    public static Buffer toBuffer()
    {
        return Null$.MODULE$.toBuffer();
    }

    public static IndexedSeq toIndexedSeq()
    {
        return Null$.MODULE$.toIndexedSeq();
    }

    public static Seq toSeq()
    {
        return Null$.MODULE$.toSeq();
    }

    public static List toList()
    {
        return Null$.MODULE$.toList();
    }

    public static Object toArray(ClassTag classtag)
    {
        return Null$.MODULE$.toArray(classtag);
    }

    public static void copyToArray(Object obj)
    {
        Null$.MODULE$.copyToArray(obj);
    }

    public static void copyToArray(Object obj, int i)
    {
        Null$.MODULE$.copyToArray(obj, i);
    }

    public static void copyToBuffer(Buffer buffer)
    {
        Null$.MODULE$.copyToBuffer(buffer);
    }

    public static Object minBy(Function1 function1, Ordering ordering)
    {
        return Null$.MODULE$.minBy(function1, ordering);
    }

    public static Object maxBy(Function1 function1, Ordering ordering)
    {
        return Null$.MODULE$.maxBy(function1, ordering);
    }

    public static Object max(Ordering ordering)
    {
        return Null$.MODULE$.max(ordering);
    }

    public static Object min(Ordering ordering)
    {
        return Null$.MODULE$.min(ordering);
    }

    public static Object product(Numeric numeric)
    {
        return Null$.MODULE$.product(numeric);
    }

    public static Object sum(Numeric numeric)
    {
        return Null$.MODULE$.sum(numeric);
    }

    public static Object aggregate(Object obj, Function2 function2, Function2 function2_1)
    {
        return Null$.MODULE$.aggregate(obj, function2, function2_1);
    }

    public static Object fold(Object obj, Function2 function2)
    {
        return Null$.MODULE$.fold(obj, function2);
    }

    public static Option reduceOption(Function2 function2)
    {
        return Null$.MODULE$.reduceOption(function2);
    }

    public static Object reduce(Function2 function2)
    {
        return Null$.MODULE$.reduce(function2);
    }

    public static Option reduceRightOption(Function2 function2)
    {
        return Null$.MODULE$.reduceRightOption(function2);
    }

    public static Option reduceLeftOption(Function2 function2)
    {
        return Null$.MODULE$.reduceLeftOption(function2);
    }

    public static Object reduceLeft(Function2 function2)
    {
        return Null$.MODULE$.reduceLeft(function2);
    }

    public static Object foldLeft(Object obj, Function2 function2)
    {
        return Null$.MODULE$.foldLeft(obj, function2);
    }

    public static Object $colon$bslash(Object obj, Function2 function2)
    {
        return Null$.MODULE$.$colon$bslash(obj, function2);
    }

    public static Object $div$colon(Object obj, Function2 function2)
    {
        return Null$.MODULE$.$div$colon(obj, function2);
    }

    public static Option collectFirst(PartialFunction partialfunction)
    {
        return Null$.MODULE$.collectFirst(partialfunction);
    }

    public static int count(Function1 function1)
    {
        return Null$.MODULE$.count(function1);
    }

    public static boolean nonEmpty()
    {
        return Null$.MODULE$.nonEmpty();
    }

    public static List reversed()
    {
        return Null$.MODULE$.reversed();
    }

    public static Parallel par()
    {
        return Null$.MODULE$.par();
    }

    public static FilterMonadic withFilter(Function1 function1)
    {
        return Null$.MODULE$.withFilter(function1);
    }

    public static TraversableView view(int i, int j)
    {
        return Null$.MODULE$.view(i, j);
    }

    public static TraversableView view()
    {
        return Null$.MODULE$.view();
    }

    public static String stringPrefix()
    {
        return Null$.MODULE$.stringPrefix();
    }

    public static Object to(CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.to(canbuildfrom);
    }

    public static Traversable toTraversable()
    {
        return Null$.MODULE$.toTraversable();
    }

    public static Iterator inits()
    {
        return Null$.MODULE$.inits();
    }

    public static Iterator tails()
    {
        return Null$.MODULE$.tails();
    }

    public static Tuple2 splitAt(int i)
    {
        return Null$.MODULE$.splitAt(i);
    }

    public static Tuple2 span(Function1 function1)
    {
        return Null$.MODULE$.span(function1);
    }

    public static Object dropWhile(Function1 function1)
    {
        return Null$.MODULE$.dropWhile(function1);
    }

    public static Object init()
    {
        return Null$.MODULE$.init();
    }

    public static Option lastOption()
    {
        return Null$.MODULE$.lastOption();
    }

    public static Object last()
    {
        return Null$.MODULE$.last();
    }

    public static Object tail()
    {
        return Null$.MODULE$.tail();
    }

    public static Option headOption()
    {
        return Null$.MODULE$.headOption();
    }

    public static Object scanRight(Object obj, Function2 function2, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.scanRight(obj, function2, canbuildfrom);
    }

    public static Object scanLeft(Object obj, Function2 function2, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.scanLeft(obj, function2, canbuildfrom);
    }

    public static Object scan(Object obj, Function2 function2, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.scan(obj, function2, canbuildfrom);
    }

    public static Map groupBy(Function1 function1)
    {
        return Null$.MODULE$.groupBy(function1);
    }

    public static Tuple2 partition(Function1 function1)
    {
        return Null$.MODULE$.partition(function1);
    }

    public static Object collect(PartialFunction partialfunction, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.collect(partialfunction, canbuildfrom);
    }

    public static Object filterNot(Function1 function1)
    {
        return Null$.MODULE$.filterNot(function1);
    }

    public static Object filter(Function1 function1)
    {
        return Null$.MODULE$.filter(function1);
    }

    public static Object flatMap(Function1 function1, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.flatMap(function1, canbuildfrom);
    }

    public static Object map(Function1 function1, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.map(function1, canbuildfrom);
    }

    public static Object $plus$plus$colon(Traversable traversable, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.$plus$plus$colon(traversable, canbuildfrom);
    }

    public static Object $plus$plus$colon(TraversableOnce traversableonce, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.$plus$plus$colon(traversableonce, canbuildfrom);
    }

    public static Object $plus$plus(GenTraversableOnce gentraversableonce, CanBuildFrom canbuildfrom)
    {
        return Null$.MODULE$.$plus$plus(gentraversableonce, canbuildfrom);
    }

    public static boolean hasDefiniteSize()
    {
        return Null$.MODULE$.hasDefiniteSize();
    }

    public static Combiner parCombiner()
    {
        return Null$.MODULE$.parCombiner();
    }

    public static Traversable toCollection(Object obj)
    {
        return Null$.MODULE$.toCollection(obj);
    }

    public static Traversable thisCollection()
    {
        return Null$.MODULE$.thisCollection();
    }

    public static boolean isTraversableAgain()
    {
        return Null$.MODULE$.isTraversableAgain();
    }

    public static Object repr()
    {
        return Null$.MODULE$.repr();
    }

    public static GenTraversable transpose(Function1 function1)
    {
        return Null$.MODULE$.transpose(function1);
    }

    public static GenTraversable flatten(Function1 function1)
    {
        return Null$.MODULE$.flatten(function1);
    }

    public static Tuple3 unzip3(Function1 function1)
    {
        return Null$.MODULE$.unzip3(function1);
    }

    public static Tuple2 unzip(Function1 function1)
    {
        return Null$.MODULE$.unzip(function1);
    }

    public static Builder genericBuilder()
    {
        return Null$.MODULE$.genericBuilder();
    }

    public static Builder newBuilder()
    {
        return Null$.MODULE$.newBuilder();
    }

    public static Traversable seq()
    {
        return Null$.MODULE$.seq();
    }
}
