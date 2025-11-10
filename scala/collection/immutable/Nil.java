// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   List.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.Nothing$;

// Referenced classes of package scala.collection.immutable:
//            Nil$, List, Seq, LinearSeq, 
//            Stream, Range, Map, Vector, 
//            Set, IndexedSeq

public final class Nil
{

    public static Iterator productIterator()
    {
        return Nil$.MODULE$.productIterator();
    }

    public static Object productElement(int i)
    {
        return Nil$.MODULE$.productElement(i);
    }

    public static int productArity()
    {
        return Nil$.MODULE$.productArity();
    }

    public static String productPrefix()
    {
        return Nil$.MODULE$.productPrefix();
    }

    public static boolean equals(Object obj)
    {
        return Nil$.MODULE$.equals(obj);
    }

    public static List tail()
    {
        return Nil$.MODULE$.tail();
    }

    public static Nothing$ head()
    {
        return Nil$.MODULE$.head();
    }

    public static boolean isEmpty()
    {
        return Nil$.MODULE$.isEmpty();
    }

    public static Combiner parCombiner()
    {
        return Nil$.MODULE$.parCombiner();
    }

    public static scala.collection.immutable.Seq toSeq()
    {
        return Nil$.MODULE$.toSeq();
    }

    public static boolean corresponds(GenSeq genseq, Function2 function2)
    {
        return Nil$.MODULE$.corresponds(genseq, function2);
    }

    public static Iterator iterator()
    {
        return Nil$.MODULE$.iterator();
    }

    public static int hashCode()
    {
        return Nil$.MODULE$.hashCode();
    }

    public static LinearSeq toCollection(LinearSeqLike linearseqlike)
    {
        return Nil$.MODULE$.toCollection(linearseqlike);
    }

    public static LinearSeq thisCollection()
    {
        return Nil$.MODULE$.thisCollection();
    }

    public static scala.collection.immutable.LinearSeq seq()
    {
        return Nil$.MODULE$.seq();
    }

    public static int lastIndexWhere(Function1 function1, int i)
    {
        return Nil$.MODULE$.lastIndexWhere(function1, i);
    }

    public static int indexWhere(Function1 function1, int i)
    {
        return Nil$.MODULE$.indexWhere(function1, i);
    }

    public static int segmentLength(Function1 function1, int i)
    {
        return Nil$.MODULE$.segmentLength(function1, i);
    }

    public static boolean isDefinedAt(int i)
    {
        return Nil$.MODULE$.isDefinedAt(i);
    }

    public static int lengthCompare(int i)
    {
        return Nil$.MODULE$.lengthCompare(i);
    }

    public static boolean sameElements(GenIterable geniterable)
    {
        return Nil$.MODULE$.sameElements(geniterable);
    }

    public static LinearSeqOptimized dropRight(int i)
    {
        return Nil$.MODULE$.dropRight(i);
    }

    public static Object last()
    {
        return Nil$.MODULE$.last();
    }

    public static Object reduceRight(Function2 function2)
    {
        return Nil$.MODULE$.reduceRight(function2);
    }

    public static Object reduceLeft(Function2 function2)
    {
        return Nil$.MODULE$.reduceLeft(function2);
    }

    public static Object foldLeft(Object obj, Function2 function2)
    {
        return Nil$.MODULE$.foldLeft(obj, function2);
    }

    public static Option find(Function1 function1)
    {
        return Nil$.MODULE$.find(function1);
    }

    public static boolean contains(Object obj)
    {
        return Nil$.MODULE$.contains(obj);
    }

    public static boolean exists(Function1 function1)
    {
        return Nil$.MODULE$.exists(function1);
    }

    public static boolean forall(Function1 function1)
    {
        return Nil$.MODULE$.forall(function1);
    }

    public static Object apply(int i)
    {
        return Nil$.MODULE$.apply(i);
    }

    public static int length()
    {
        return Nil$.MODULE$.length();
    }

    public static List removeDuplicates()
    {
        return Nil$.MODULE$.removeDuplicates();
    }

    public static void foreach(Function1 function1)
    {
        Nil$.MODULE$.foreach(function1);
    }

    public static Stream toStream()
    {
        return Nil$.MODULE$.toStream();
    }

    public static String stringPrefix()
    {
        return Nil$.MODULE$.stringPrefix();
    }

    public static Object foldRight(Object obj, Function2 function2)
    {
        return Nil$.MODULE$.foldRight(obj, function2);
    }

    public static List reverse()
    {
        return Nil$.MODULE$.reverse();
    }

    public static Tuple2 span(Function1 function1)
    {
        return Nil$.MODULE$.span(function1);
    }

    public static List dropWhile(Function1 function1)
    {
        return Nil$.MODULE$.dropWhile(function1);
    }

    public static List takeWhile(Function1 function1)
    {
        return Nil$.MODULE$.takeWhile(function1);
    }

    public static Tuple2 splitAt(int i)
    {
        return Nil$.MODULE$.splitAt(i);
    }

    public static List takeRight(int i)
    {
        return Nil$.MODULE$.takeRight(i);
    }

    public static List slice(int i, int j)
    {
        return Nil$.MODULE$.slice(i, j);
    }

    public static List drop(int i)
    {
        return Nil$.MODULE$.drop(i);
    }

    public static List take(int i)
    {
        return Nil$.MODULE$.take(i);
    }

    public static List toList()
    {
        return Nil$.MODULE$.toList();
    }

    public static Object $plus$colon(Object obj, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.$plus$colon(obj, canbuildfrom);
    }

    public static Object $plus$plus(GenTraversableOnce gentraversableonce, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.$plus$plus(gentraversableonce, canbuildfrom);
    }

    public static List mapConserve(Function1 function1)
    {
        return Nil$.MODULE$.mapConserve(function1);
    }

    public static List reverse_$colon$colon$colon(List list)
    {
        return Nil$.MODULE$.reverse_$colon$colon$colon(list);
    }

    public static List $colon$colon$colon(List list)
    {
        return Nil$.MODULE$.$colon$colon$colon(list);
    }

    public static List $colon$colon(Object obj)
    {
        return Nil$.MODULE$.$colon$colon(obj);
    }

    public static GenericCompanion companion()
    {
        return Nil$.MODULE$.companion();
    }

    public static Function1 compose(Function1 function1)
    {
        return Nil$.MODULE$.compose(function1);
    }

    public static Function1 runWith(Function1 function1)
    {
        return Nil$.MODULE$.runWith(function1);
    }

    public static Object applyOrElse(Object obj, Function1 function1)
    {
        return Nil$.MODULE$.applyOrElse(obj, function1);
    }

    public static Function1 lift()
    {
        return Nil$.MODULE$.lift();
    }

    public static PartialFunction andThen(Function1 function1)
    {
        return Nil$.MODULE$.andThen(function1);
    }

    public static PartialFunction orElse(PartialFunction partialfunction)
    {
        return Nil$.MODULE$.orElse(partialfunction);
    }

    public static boolean startsWith(GenSeq genseq)
    {
        return Nil$.MODULE$.startsWith(genseq);
    }

    public static int lastIndexWhere(Function1 function1)
    {
        return Nil$.MODULE$.lastIndexWhere(function1);
    }

    public static int lastIndexOf(Object obj, int i)
    {
        return Nil$.MODULE$.lastIndexOf(obj, i);
    }

    public static int lastIndexOf(Object obj)
    {
        return Nil$.MODULE$.lastIndexOf(obj);
    }

    public static int indexOf(Object obj, int i)
    {
        return Nil$.MODULE$.indexOf(obj, i);
    }

    public static int indexOf(Object obj)
    {
        return Nil$.MODULE$.indexOf(obj);
    }

    public static int indexWhere(Function1 function1)
    {
        return Nil$.MODULE$.indexWhere(function1);
    }

    public static int prefixLength(Function1 function1)
    {
        return Nil$.MODULE$.prefixLength(function1);
    }

    public static String toString()
    {
        return Nil$.MODULE$.toString();
    }

    public static SeqView view(int i, int j)
    {
        return Nil$.MODULE$.view(i, j);
    }

    public static SeqView view()
    {
        return Nil$.MODULE$.view();
    }

    public static Range indices()
    {
        return Nil$.MODULE$.indices();
    }

    public static Seq toSeq()
    {
        return Nil$.MODULE$.toSeq();
    }

    public static Object sorted(Ordering ordering)
    {
        return Nil$.MODULE$.sorted(ordering);
    }

    public static Object sortBy(Function1 function1, Ordering ordering)
    {
        return Nil$.MODULE$.sortBy(function1, ordering);
    }

    public static Object sortWith(Function2 function2)
    {
        return Nil$.MODULE$.sortWith(function2);
    }

    public static Object padTo(int i, Object obj, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.padTo(i, obj, canbuildfrom);
    }

    public static Object $colon$plus(Object obj, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.$colon$plus(obj, canbuildfrom);
    }

    public static Object updated(int i, Object obj, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.updated(i, obj, canbuildfrom);
    }

    public static Object patch(int i, GenSeq genseq, int j, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.patch(i, genseq, j, canbuildfrom);
    }

    public static Object distinct()
    {
        return Nil$.MODULE$.distinct();
    }

    public static Object intersect(GenSeq genseq)
    {
        return Nil$.MODULE$.intersect(genseq);
    }

    public static Object diff(GenSeq genseq)
    {
        return Nil$.MODULE$.diff(genseq);
    }

    public static Object union(GenSeq genseq, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.union(genseq, canbuildfrom);
    }

    public static boolean containsSlice(GenSeq genseq)
    {
        return Nil$.MODULE$.containsSlice(genseq);
    }

    public static int lastIndexOfSlice(GenSeq genseq, int i)
    {
        return Nil$.MODULE$.lastIndexOfSlice(genseq, i);
    }

    public static int lastIndexOfSlice(GenSeq genseq)
    {
        return Nil$.MODULE$.lastIndexOfSlice(genseq);
    }

    public static int indexOfSlice(GenSeq genseq, int i)
    {
        return Nil$.MODULE$.indexOfSlice(genseq, i);
    }

    public static int indexOfSlice(GenSeq genseq)
    {
        return Nil$.MODULE$.indexOfSlice(genseq);
    }

    public static boolean endsWith(GenSeq genseq)
    {
        return Nil$.MODULE$.endsWith(genseq);
    }

    public static boolean startsWith(GenSeq genseq, int i)
    {
        return Nil$.MODULE$.startsWith(genseq, i);
    }

    public static Iterator reverseIterator()
    {
        return Nil$.MODULE$.reverseIterator();
    }

    public static Object reverseMap(Function1 function1, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.reverseMap(function1, canbuildfrom);
    }

    public static Object reverse()
    {
        return Nil$.MODULE$.reverse();
    }

    public static Iterator combinations(int i)
    {
        return Nil$.MODULE$.combinations(i);
    }

    public static Iterator permutations()
    {
        return Nil$.MODULE$.permutations();
    }

    public static int size()
    {
        return Nil$.MODULE$.size();
    }

    public static Seq toCollection(Object obj)
    {
        return Nil$.MODULE$.toCollection(obj);
    }

    public static Seq thisCollection()
    {
        return Nil$.MODULE$.thisCollection();
    }

    public static Seq seq()
    {
        return Nil$.MODULE$.seq();
    }

    public static IterableView view(int i, int j)
    {
        return Nil$.MODULE$.view(i, j);
    }

    public static IterableView view()
    {
        return Nil$.MODULE$.view();
    }

    public static boolean canEqual(Object obj)
    {
        return Nil$.MODULE$.canEqual(obj);
    }

    public static Object zipWithIndex(CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.zipWithIndex(canbuildfrom);
    }

    public static Object zipAll(GenIterable geniterable, Object obj, Object obj1, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.zipAll(geniterable, obj, obj1, canbuildfrom);
    }

    public static Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.zip(geniterable, canbuildfrom);
    }

    public static void copyToArray(Object obj, int i, int j)
    {
        Nil$.MODULE$.copyToArray(obj, i, j);
    }

    public static Object dropRight(int i)
    {
        return Nil$.MODULE$.dropRight(i);
    }

    public static Object takeRight(int i)
    {
        return Nil$.MODULE$.takeRight(i);
    }

    public static Iterator sliding(int i, int j)
    {
        return Nil$.MODULE$.sliding(i, j);
    }

    public static Iterator sliding(int i)
    {
        return Nil$.MODULE$.sliding(i);
    }

    public static Iterator grouped(int i)
    {
        return Nil$.MODULE$.grouped(i);
    }

    public static Object takeWhile(Function1 function1)
    {
        return Nil$.MODULE$.takeWhile(function1);
    }

    public static Object drop(int i)
    {
        return Nil$.MODULE$.drop(i);
    }

    public static Object take(int i)
    {
        return Nil$.MODULE$.take(i);
    }

    public static Object slice(int i, int j)
    {
        return Nil$.MODULE$.slice(i, j);
    }

    public static Object head()
    {
        return Nil$.MODULE$.head();
    }

    public static Iterator toIterator()
    {
        return Nil$.MODULE$.toIterator();
    }

    public static Iterable toIterable()
    {
        return Nil$.MODULE$.toIterable();
    }

    public static Iterable toCollection(Object obj)
    {
        return Nil$.MODULE$.toCollection(obj);
    }

    public static Iterable thisCollection()
    {
        return Nil$.MODULE$.thisCollection();
    }

    public static Iterable seq()
    {
        return Nil$.MODULE$.seq();
    }

    public static Object $div$colon$bslash(Object obj, Function2 function2)
    {
        return Nil$.MODULE$.$div$colon$bslash(obj, function2);
    }

    public static StringBuilder addString(StringBuilder stringbuilder)
    {
        return Nil$.MODULE$.addString(stringbuilder);
    }

    public static StringBuilder addString(StringBuilder stringbuilder, String s)
    {
        return Nil$.MODULE$.addString(stringbuilder, s);
    }

    public static StringBuilder addString(StringBuilder stringbuilder, String s, String s1, String s2)
    {
        return Nil$.MODULE$.addString(stringbuilder, s, s1, s2);
    }

    public static String mkString()
    {
        return Nil$.MODULE$.mkString();
    }

    public static String mkString(String s)
    {
        return Nil$.MODULE$.mkString(s);
    }

    public static String mkString(String s, String s1, String s2)
    {
        return Nil$.MODULE$.mkString(s, s1, s2);
    }

    public static Map toMap(scala.Predef..less.colon.less less1)
    {
        return Nil$.MODULE$.toMap(less1);
    }

    public static Vector toVector()
    {
        return Nil$.MODULE$.toVector();
    }

    public static Set toSet()
    {
        return Nil$.MODULE$.toSet();
    }

    public static Buffer toBuffer()
    {
        return Nil$.MODULE$.toBuffer();
    }

    public static IndexedSeq toIndexedSeq()
    {
        return Nil$.MODULE$.toIndexedSeq();
    }

    public static Object toArray(ClassTag classtag)
    {
        return Nil$.MODULE$.toArray(classtag);
    }

    public static void copyToArray(Object obj)
    {
        Nil$.MODULE$.copyToArray(obj);
    }

    public static void copyToArray(Object obj, int i)
    {
        Nil$.MODULE$.copyToArray(obj, i);
    }

    public static void copyToBuffer(Buffer buffer)
    {
        Nil$.MODULE$.copyToBuffer(buffer);
    }

    public static Object minBy(Function1 function1, Ordering ordering)
    {
        return Nil$.MODULE$.minBy(function1, ordering);
    }

    public static Object maxBy(Function1 function1, Ordering ordering)
    {
        return Nil$.MODULE$.maxBy(function1, ordering);
    }

    public static Object max(Ordering ordering)
    {
        return Nil$.MODULE$.max(ordering);
    }

    public static Object min(Ordering ordering)
    {
        return Nil$.MODULE$.min(ordering);
    }

    public static Object product(Numeric numeric)
    {
        return Nil$.MODULE$.product(numeric);
    }

    public static Object sum(Numeric numeric)
    {
        return Nil$.MODULE$.sum(numeric);
    }

    public static Object aggregate(Object obj, Function2 function2, Function2 function2_1)
    {
        return Nil$.MODULE$.aggregate(obj, function2, function2_1);
    }

    public static Object fold(Object obj, Function2 function2)
    {
        return Nil$.MODULE$.fold(obj, function2);
    }

    public static Option reduceOption(Function2 function2)
    {
        return Nil$.MODULE$.reduceOption(function2);
    }

    public static Object reduce(Function2 function2)
    {
        return Nil$.MODULE$.reduce(function2);
    }

    public static Option reduceRightOption(Function2 function2)
    {
        return Nil$.MODULE$.reduceRightOption(function2);
    }

    public static Option reduceLeftOption(Function2 function2)
    {
        return Nil$.MODULE$.reduceLeftOption(function2);
    }

    public static Object $colon$bslash(Object obj, Function2 function2)
    {
        return Nil$.MODULE$.$colon$bslash(obj, function2);
    }

    public static Object $div$colon(Object obj, Function2 function2)
    {
        return Nil$.MODULE$.$div$colon(obj, function2);
    }

    public static Option collectFirst(PartialFunction partialfunction)
    {
        return Nil$.MODULE$.collectFirst(partialfunction);
    }

    public static int count(Function1 function1)
    {
        return Nil$.MODULE$.count(function1);
    }

    public static boolean nonEmpty()
    {
        return Nil$.MODULE$.nonEmpty();
    }

    public static List reversed()
    {
        return Nil$.MODULE$.reversed();
    }

    public static Parallel par()
    {
        return Nil$.MODULE$.par();
    }

    public static FilterMonadic withFilter(Function1 function1)
    {
        return Nil$.MODULE$.withFilter(function1);
    }

    public static TraversableView view(int i, int j)
    {
        return Nil$.MODULE$.view(i, j);
    }

    public static TraversableView view()
    {
        return Nil$.MODULE$.view();
    }

    public static Object to(CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.to(canbuildfrom);
    }

    public static Traversable toTraversable()
    {
        return Nil$.MODULE$.toTraversable();
    }

    public static Iterator inits()
    {
        return Nil$.MODULE$.inits();
    }

    public static Iterator tails()
    {
        return Nil$.MODULE$.tails();
    }

    public static Object dropWhile(Function1 function1)
    {
        return Nil$.MODULE$.dropWhile(function1);
    }

    public static Object init()
    {
        return Nil$.MODULE$.init();
    }

    public static Option lastOption()
    {
        return Nil$.MODULE$.lastOption();
    }

    public static Object tail()
    {
        return Nil$.MODULE$.tail();
    }

    public static Option headOption()
    {
        return Nil$.MODULE$.headOption();
    }

    public static Object scanRight(Object obj, Function2 function2, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.scanRight(obj, function2, canbuildfrom);
    }

    public static Object scanLeft(Object obj, Function2 function2, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.scanLeft(obj, function2, canbuildfrom);
    }

    public static Object scan(Object obj, Function2 function2, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.scan(obj, function2, canbuildfrom);
    }

    public static Map groupBy(Function1 function1)
    {
        return Nil$.MODULE$.groupBy(function1);
    }

    public static Tuple2 partition(Function1 function1)
    {
        return Nil$.MODULE$.partition(function1);
    }

    public static Object collect(PartialFunction partialfunction, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.collect(partialfunction, canbuildfrom);
    }

    public static Object filterNot(Function1 function1)
    {
        return Nil$.MODULE$.filterNot(function1);
    }

    public static Object filter(Function1 function1)
    {
        return Nil$.MODULE$.filter(function1);
    }

    public static Object flatMap(Function1 function1, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.flatMap(function1, canbuildfrom);
    }

    public static Object map(Function1 function1, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.map(function1, canbuildfrom);
    }

    public static Object $plus$plus$colon(Traversable traversable, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.$plus$plus$colon(traversable, canbuildfrom);
    }

    public static Object $plus$plus$colon(TraversableOnce traversableonce, CanBuildFrom canbuildfrom)
    {
        return Nil$.MODULE$.$plus$plus$colon(traversableonce, canbuildfrom);
    }

    public static boolean hasDefiniteSize()
    {
        return Nil$.MODULE$.hasDefiniteSize();
    }

    public static Traversable toCollection(Object obj)
    {
        return Nil$.MODULE$.toCollection(obj);
    }

    public static Traversable thisCollection()
    {
        return Nil$.MODULE$.thisCollection();
    }

    public static boolean isTraversableAgain()
    {
        return Nil$.MODULE$.isTraversableAgain();
    }

    public static Object repr()
    {
        return Nil$.MODULE$.repr();
    }

    public static GenTraversable transpose(Function1 function1)
    {
        return Nil$.MODULE$.transpose(function1);
    }

    public static GenTraversable flatten(Function1 function1)
    {
        return Nil$.MODULE$.flatten(function1);
    }

    public static Tuple3 unzip3(Function1 function1)
    {
        return Nil$.MODULE$.unzip3(function1);
    }

    public static Tuple2 unzip(Function1 function1)
    {
        return Nil$.MODULE$.unzip(function1);
    }

    public static Builder genericBuilder()
    {
        return Nil$.MODULE$.genericBuilder();
    }

    public static Builder newBuilder()
    {
        return Nil$.MODULE$.newBuilder();
    }

    public static Traversable seq()
    {
        return Nil$.MODULE$.seq();
    }
}
