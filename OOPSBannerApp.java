public class OOPSBannerApp {

    public static void main(String[] args) {

        // Store banner lines in a String array
        String[] banner = {
            String.join("", "  *****     *****    ******     *****  "),
            String.join("", " *     *   *     *   *     *   *     * "),
            String.join("", " *     *   *     *   *     *   *       "),
            String.join("", " *     *   *     *   ******     *****  "),
            String.join("", " *     *   *     *   *               * "),
            String.join("", " *     *   *     *   *         *     * "),
            String.join("", "  *****     *****    *          *****  ")
        };

        for (String line : banner) {
            System.out.println(line);
        }
    }
}