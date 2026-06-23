package app;

public class Corrector {

    public String handleData(String[] strs) {
        if (strs != null && strs.length > 0) {

            StringBuilder sb = new StringBuilder();
            int count = 0;

            for (String str : strs) {

                str = str.replace("b", "o");

                count++;
                sb.append(count).append(") ").append(str).append("\n");
            }

            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();

        } else {
            return "";
        }
    }
}
