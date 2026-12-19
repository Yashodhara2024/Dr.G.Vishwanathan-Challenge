LeetCode Problem 150 : Evaluate Reverse Polish Notation
You are given an array of strings tokens that represents an arithmetic expression in a Reverse Polish Notation.
Evaluate the expression. Return an integer that represents the value of the expression.
Note that:
The valid operators are '+', '-', '*', and '/'.
Each operand may be an integer or another expression.
The division between two integers always truncates toward zero.
There will not be any division by zero.
The input represents a valid arithmetic expression in a reverse polish notation.
The answer and all the intermediate calculations can be represented in a 32-bit integer.
 

Example 1:
Input: tokens = ["2","1","+","3","*"]
Output: 9

Code:
import java.util.Stack;
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for (String s : tokens) {
            if (s.equals("+") || s.equals("-") ||
                s.equals("*") || s.equals("/")) {
                int b = st.pop();
                int a = st.pop();
                if (s.equals("+")) {
                    st.push(a + b);
                } 
                else if (s.equals("-")) {
                    st.push(a - b);
                } 
                else if (s.equals("*")) {
                    st.push(a * b);
                } 
                else {
                    st.push(a / b);
                }
            } 
            else {
                st.push(Integer.parseInt(s));
            }
        }
        return st.pop();
    }
}

