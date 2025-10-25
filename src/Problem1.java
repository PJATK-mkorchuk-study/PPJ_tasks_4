public class Problem1 {
    public static void main(String[] args) {
        boolean isFemale = true;
        final String gender = isFemale ? "Female" : "Male";
        boolean isYoung = true;
        final String gender2;
        if(isFemale && isYoung) {
            gender2 = "Girl";
            System.out.println(gender2);
        } else if(!isFemale && isYoung) {
            gender2 = "Boy";
            System.out.println(gender2);
        } else if(isFemale && !isYoung) {
            gender2 = "Women";
            System.out.println(gender2);
        } else if (!isFemale && !isYoung) {
            gender2 = "Men";
            System.out.println(gender2);
        }

    }
}
