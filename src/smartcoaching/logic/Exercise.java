 
package smartcoaching.logic;

/**
 *
 * @author roqayahzaki
 */
public class Exercise { private int id;
    private String name, imageUrl, videoUrl, muscleGroup;

    public Exercise(int id, String name, String imageUrl, String videoUrl, String muscleGroup) {
        this.id = id; this.name = name; this.imageUrl = imageUrl;
        this.videoUrl = videoUrl; this.muscleGroup = muscleGroup;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getImageUrl() { return imageUrl; }
    public String getVideoUrl() { return videoUrl; }
    public String getMuscleGroup() { return muscleGroup; }

    @Override public String toString() { return name; } // what the JList displays
}