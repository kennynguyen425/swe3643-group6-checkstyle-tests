/*
LineLength
fileExtensions = (default)""
ignorePattern = ^.*is OK.*regexp.*$
max = (default)80
tabWidth = (default)0


*/

package com.puppycrawl.tools.checkstyle.checks.sizes.linelength;

/**
 * Contains simple mistakes:
 * - Long lines
 * - Tabs
 * - Format of variables and parameters
 * - Order of modifiers
 * @author Oliver Burn
 **/
final class InputLineLengthSimpleFour
{
    // Contains a tab ->\t<-

    // Single Tab --------------------------------------->\t<-// violation, 'Line is longer than 80 characters (found 124).'
    // Single Tab Line within max length->\t<- // no violation, 77 characters
    //  ->\t<-->\t<-->\t<-->\t<-->\t<-->\t<-->\t<-->\t<-Multiple Tabs which exceeds max length // violation, 'Line is longer than 80 characters (found 157).'
    //  ->\t<-->\t<-        ->\t<-->\t<-            // violation, 'Line is longer than 80 characters (found 114).'
    //  ->\t<-------------------------------------// no violation, 80 characters

    // Tests in order:
    // testTabLineExceedsMaxLength
    // testTabLineWithinMaxLength
    // testMultipleTabsExceedsMaxLength
    // testMixedTabsAndSpaces
    // testAtLineLengthLimit
}
