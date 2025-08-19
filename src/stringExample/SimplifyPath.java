package stringExample;

import java.util.*;

public class SimplifyPath {

    public static void main(String[] args) {
        String absPath = "/home/";
//        String absPath = "/home//foo/";
//        String absPath = "/home/user/Documents/../Pictures";
//        String absPath = "/../";
//        String absPath = "/.../a/../b/c/../d/./";

        String result = simplifyPath(absPath);

        System.out.println(result);
    }

    public static String simplifyPath(String path) {

        Deque<String> stack = new ArrayDeque<>();

        for (String part : path.split("/")) {
            if (part.equals("") || part.equals(".")) {
                continue;
            } else if (part.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.removeLast();
                }
            } else {
                stack.addLast(part);
            }
        }

        return "/" + String.join("/", stack);

    }

}
