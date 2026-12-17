import java.util.ArrayList;

public class SocialMedia {
    private static ArrayList<String> posts;

    public SocialMedia(String filename) {
        posts = FileOperator.getStringData(filename);
    }

    public static int postsWithLength(int minLength) {
        int count = 0;

        for (String post : posts) {
            if (post.length() >= minLength) {
                count++;
            }
        }

        return count;
    }

    public static ArrayList<String> postsWithHashtag(String hashtag) {
        String tag = "#" + hashtag;
        ArrayList<String> matches = new ArrayList<String>();

        for (String post : posts) {
            if (post.toLowerCase().contains(tag.toLowerCase())) {
                matches.add(post);
            }
        }

        return matches;
    }

    public static void main(String[] args) {
        // Test with sample1.txt (programming posts)
        System.out.println("=== TESTING SAMPLE1.TXT ===");
        SocialMedia sample1 = new SocialMedia("sample1.txt");
        // Test postsWithLength 50  then 70 
        System.out.println("Posts with at least 50 characters: " + SocialMedia.postsWithLength(50));
        System.out.println("Posts with at least 70 characters: " + SocialMedia.postsWithLength(70));
        // Test postsWithHashtag Java
        System.out.println("Posts with Hashtag 'Java':");
        for (String post : SocialMedia.postsWithHashtag("Java")) {
            System.out.println(post);
        }

        // Test with sample1.txt (programming posts)
        System.out.println();
        System.out.println();
        System.out.println("=== TESTING SAMPLE2.TXT ===");
        SocialMedia sample2 = new SocialMedia("sample2.txt");
        // Test postsWithLength 80 
        System.out.println("Posts with at least 80 characters: " + SocialMedia.postsWithLength(80));
        // Test postsWithHashtag Marvel/ Test postsWithHashtag EndgameHype
        for (String post : SocialMedia.postsWithHashtag("EndgameHype")) {
            System.out.println(post);
        }
    }
}