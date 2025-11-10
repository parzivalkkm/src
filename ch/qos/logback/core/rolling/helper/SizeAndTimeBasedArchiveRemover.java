// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SizeAndTimeBasedArchiveRemover.java

package ch.qos.logback.core.rolling.helper;

import java.io.File;
import java.time.Instant;
import java.util.Arrays;
import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Referenced classes of package ch.qos.logback.core.rolling.helper:
//            TimeBasedArchiveRemover, FileNamePattern, FileFilterUtil, RollingCalendar

public class SizeAndTimeBasedArchiveRemover extends TimeBasedArchiveRemover
{

    public SizeAndTimeBasedArchiveRemover(FileNamePattern fileNamePattern, RollingCalendar rc)
    {
        super(fileNamePattern, rc);
    }

    protected File[] getFilesInPeriod(Instant instantOfPeriodToClean)
    {
        File archive0 = new File(fileNamePattern.convertMultipleArguments(new Object[] {
            instantOfPeriodToClean, Integer.valueOf(0)
        }));
        File parentDir = getParentDir(archive0);
        String stemRegex = createStemRegex(instantOfPeriodToClean);
        File matchingFileArray[] = FileFilterUtil.filesInFolderMatchingStemRegex(parentDir, stemRegex);
        return matchingFileArray;
    }

    private String createStemRegex(Instant instantOfPeriodToClean)
    {
        String regex = fileNamePattern.toRegexForFixedDate(instantOfPeriodToClean);
        return FileFilterUtil.afterLastSlash(regex);
    }

    protected void descendingSort(File matchingFileArray[], Instant instant)
    {
        String regexForIndexExtreaction = createStemRegex(instant);
        final Pattern pattern = Pattern.compile(regexForIndexExtreaction);
        Arrays.sort(matchingFileArray, new Comparator() {

            public int compare(File f1, File f2)
            {
                int index1 = extractIndex(pattern, f1);
                int index2 = extractIndex(pattern, f2);
                if(index1 == index2)
                    return 0;
                return index2 >= index1 ? 1 : -1;
            }

            private int extractIndex(Pattern pattern, File f1)
            {
                Matcher matcher = pattern.matcher(f1.getName());
                if(matcher.find())
                {
                    String indexAsStr = matcher.group(1);
                    if(indexAsStr == null || indexAsStr.isEmpty())
                        return -1;
                    else
                        return Integer.parseInt(indexAsStr);
                } else
                {
                    return -1;
                }
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((File)obj, (File)obj1);
            }

            final Pattern val$pattern;
            final SizeAndTimeBasedArchiveRemover this$0;

            
            {
                this.this$0 = SizeAndTimeBasedArchiveRemover.this;
                pattern = pattern1;
                super();
            }
        }
);
    }

    protected static final int NO_INDEX = -1;
}
