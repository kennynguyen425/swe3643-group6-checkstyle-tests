/*
LineLength
fileExtensions = (default)""
ignorePattern = ^.*is OK.*regexp.*$
max = (default)80
tabWidth = (default)0
message.maxLineLen = {0},{1}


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
final class InputLineLengthSimple1Four
{
    // Contains a tab ->	<-
    // Single Tab --------------------------------------	// violation, '80,85'
    // Single Tab Line within max length	// no violation, 78 characters
    //  								Multiple Tabs which exceeds max length // violation, '80,133'
    //  		        		            // violation, '80,81'
    //  	----------------------------------// no violation, 80 characters

    // Tests in order:
    // testTabLineExceedsMaxLength
    // testTabLineWithinMaxLength
    // testMultipleTabsExceedsMaxLength
    // testMixedTabsAndSpaces
    // testAtLineLengthLimit
}
