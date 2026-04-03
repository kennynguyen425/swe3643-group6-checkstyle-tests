/*
LineLength
fileExtensions = (default)""
ignorePattern = ^.*is OK.*regexp.*$
max = (default)80
tabWidth = 4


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
final class InputLineLengthSimpleFive
{
    // Contains a tab ->\t<-

    //  ->\t<-  ->\t<-  ->\t<-  ->\t<-  ->\t<-  ->\t<-      // violation, 'Line is longer than 80 characters (found 122).'
    //  ->\t<-  ->\t<-  ->\t<-  ->\t<-// no violation, 68 characters

    // Tests in order:
    // testTabLineExceedsMaxLength_customWidth
    // testTabLineWithinMaxLength_customWidth
}
