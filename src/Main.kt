//fun lengthOfLastWord(s: String): Int {
//    var count = 0;
//    var lastIndex = 0;
//    for (i in 0..<s.length)
//    {
//        if(s[i] == ' ' && i != s.length - 1 && s[i + 1] != ' ')
//        {
//            lastIndex = i;
//        }
//    }
//
//    for(i in lastIndex..<s.length)
//    {
//        if (s[i] != ' ')
//        {
//            count++;
//        }
//    }
//
//    return count;
//}

//Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M.
//
//Symbol       Value
//I             1
//V             5
//X             10
//L             50
//C             100
//D             500
//M             1000
//For example, 2 is written as II in Roman numeral, just two ones added together. 12 is written as XII, which is simply
// X + II. The number 27 is written as XXVII, which is XX + V + II.
//
//Roman numerals are usually written largest to smallest from left to right. However, the numeral for four is not IIII.
// Instead, the number four is written as IV. Because the one is before the five we subtract it making four. The same
// principle applies to the number nine, which is written as IX. There are six instances where subtraction is used:
//
//I can be placed before V (5) and X (10) to make 4 and 9.
//X can be placed before L (50) and C (100) to make 40 and 90.
//C can be placed before D (500) and M (1000) to make 400 and 900.
//Given a roman numeral, convert it to an integer.

//fun romanToInt(s: String): Int {
//    var number = 0
//
//    for(i in 0..<s.length)
//    {
//        if(i != s.length - 1 )
//        {
//            if(s[i] == 'I' && s[i + 1] != 'V' && s[i + 1] != 'X')
//            {
//                number++;
//                continue;
//            } else if(s[i] == 'I' && (s[i + 1] == 'V' || s[i + 1] == 'X'))
//            {
//                number--;
//                continue;
//            }
//            if(s[i] == 'V')
//            {
//                number += 5;
//                continue;
//            }
//            if(s[i] == 'X' && s[i + 1] != 'L' && s[i + 1] != 'C')
//            {
//                number += 10;
//                continue;
//            }
//            else if( s[i] == 'X' && (s[i + 1] == 'L' || s[i + 1] == 'C'))
//            {
//                number -= 10;
//                continue;
//            }
//            if(s[i] == 'L')
//            {
//                number += 50;
//                continue;
//            }
//            if(s[i] == 'C' && s[i + 1] != 'D' && s[i + 1] != 'M')
//            {
//                number += 100;
//                continue;
//            }else if(s[i] == 'C' && (s[i + 1] == 'D' || s[i + 1] == 'M'))
//            {
//                number -= 100;
//                continue;
//            }
//            if(s[i] == 'D')
//            {
//                number += 500;
//                continue;
//            }
//            if(s[i] == 'M')
//            {
//                number += 1000;
//                continue;
//            }
//        }
//        else
//        {
//            if(s[i] == 'I')
//            {
//                number++;
//            } else if(s[i] == 'V')
//            {
//                number += 5;
//            } else if(s[i] == 'X')
//            {
//                number += 10;
//            } else if(s[i] == 'L')
//            {
//                number += 50;
//            } else if(s[i] == 'C')
//            {
//                number += 100;
//            } else  if(s[i] == 'D')
//            {
//                number += 500;
//            } else if(s[i] == 'M')
//            {
//                number += 1000;
//            }
//        }
//
//
//    }
//
//    return number;
//}

//Given two strings needle and haystack, return the index of the first occurrence
//of needle in haystack, or -1 if needle is not part of haystack.
//
//Example 1:
//
//Input: haystack = "sadbutsad", needle = "sad"
//Output: 0
//Explanation: "sad" occurs at index 0 and 6.
//The first occurrence is at index 0, so we return 0.
//Example 2:
//
//Input: haystack = "leetcode", needle = "leeto"
//Output: -1
//Explanation: "leeto" did not occur in "leetcode", so we return -1.

fun strStr(haystack: String, needle: String): Int
{
    var output : Int = -1;

    for(i in 0..<haystack.length)
    {
        output = i;
        if(haystack[i] == needle[0])
        {
            for(j in 1..needle.length)
            {
                if(needle[j] != haystack[i + j])
                {
                    output = -1;
                    break;
                }
            }
        }
    }

    return output;
}

fun main()
{

}
