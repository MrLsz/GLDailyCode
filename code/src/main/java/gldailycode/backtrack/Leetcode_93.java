package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

public class Leetcode_93 {
        private List<String> resultList = new ArrayList<>();
        
        public List<String> restoreIpAddresses(String s) {
            backtrack(s, 0, new StringBuilder(), new ArrayList<>());
            return resultList;
        }

        private void backtrack(String s, int stepIndex, StringBuilder pathBuilder, List<String> pathList) {
            if (stepIndex == s.length() && pathList.size() == 4) {
                StringBuilder tempBuilder = new StringBuilder();
                for (String strNumber : pathList) {
                    if (tempBuilder.isEmpty()) {
                        tempBuilder.append(strNumber);
                    } else {
                        tempBuilder.append(".").append(strNumber);
                    }
                }
                
                resultList.add(tempBuilder.toString());
                return;
            }

            for (int index = stepIndex; index < s.length(); index++) {
                pathBuilder.append(s.charAt(index));
                if (checkString(pathBuilder.toString())) {
                    pathList.add(pathBuilder.toString());
                    backtrack(s, index + 1, new StringBuilder(), pathList);
                    pathList.remove(pathList.size() - 1);
                }
            }
        }

        private boolean checkString(String strNumber) {
            if (strNumber.isEmpty() 
                || strNumber.length() > 3 
                ||Integer.valueOf(strNumber) > 255
                || (strNumber.length() > 1 && strNumber.charAt(0) == '0')) {
                return false;
            }

            return true;
        }
}
