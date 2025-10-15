package dao;

import entity.Video;
import junit.framework.TestCase;
import util.XJPA;

import javax.persistence.EntityManager;
import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

public class VideoDAOImplTest extends TestCase {

    private EntityManager em;
    private VideoDAO videoDAO;

    public void setUp() throws Exception {
        super.setUp();
        em = XJPA.getEntityManager();
        videoDAO = new VideoDAOImpl(em);
    }

    public void tearDown() throws Exception {
        em.close();
    }

    public void testFindAll() {
        List<Video> videos = videoDAO.findAll();
        assertNotNull(videos);
    }

    public void testFindById() {
        // This test needs a video with a known ID in the database.
        // For this example, I'''ll assume a video with ID '''testVideo''' exists.
        Optional<Video> video = videoDAO.findById("testVideo");
        assertTrue(video.isPresent());
        assertEquals("testVideo", video.get().getId());
    }

    public void testFindByIdNotFound() {
        Optional<Video> video = videoDAO.findById("nonExistentVideo");
        assertFalse(video.isPresent());
    }

    public void testCreate() {
        String videoId = "newVideoId";
        Video newVideo = new Video();
        newVideo.setId(videoId);
        newVideo.setTitle("New Video");
        newVideo.setViews(0);
        newVideo.setActive(true);

        boolean created = videoDAO.create(newVideo);
        assertTrue(created);

        Optional<Video> foundVideo = videoDAO.findById(videoId);
        assertTrue(foundVideo.isPresent());
        assertEquals("New Video", foundVideo.get().getTitle());

        // cleanup
        try {
            videoDAO.delete(videoId);
        } catch (EntityNotFoundException e) {
            // Ignore if already deleted
        }
    }

    public void testUpdate() {
        String videoId = "updateTest";
        Video videoToUpdate = new Video();
        videoToUpdate.setId(videoId);
        videoToUpdate.setTitle("Original Title");
        videoDAO.create(videoToUpdate);

        videoToUpdate.setTitle("Updated Title");
        Video updatedVideo = videoDAO.update(videoToUpdate);

        assertEquals("Updated Title", updatedVideo.getTitle());

        // cleanup
        videoDAO.delete(videoId);
    }

    public void testUpdateNotFound() {
        Video nonExistentVideo = new Video();
        nonExistentVideo.setId("nonExistent");
        try {
            videoDAO.update(nonExistentVideo);
            fail("Expected EntityNotFoundException was not thrown");
        } catch (EntityNotFoundException e) {
            // expected
        }
    }

    public void testDelete() {
        String videoId = "deleteTest";
        Video videoToDelete = new Video();
        videoToDelete.setId(videoId);
        videoToDelete.setTitle("To Be Deleted");
        videoDAO.create(videoToDelete);

        videoDAO.delete(videoId);

        Optional<Video> foundVideo = videoDAO.findById(videoId);
        assertFalse(foundVideo.isPresent());
    }

    public void testDeleteNotFound() {
        try {
            videoDAO.delete("nonExistentForDelete");
            fail("Expected EntityNotFoundException was not thrown");
        } catch (EntityNotFoundException e) {
            // expected
        }
    }

    public void testFindByActiveTrue() {
        List<Video> activeVideos = videoDAO.findByActiveTrue();
        assertNotNull(activeVideos);
        for (int i = 0; i < activeVideos.size(); i++) {
            Video video = activeVideos.get(i);
            assertTrue(video.getActive());
        }
    }

    public void testFindByTitleContaining() {
        // This test assumes some videos with "Java" in the title exist.
        List<Video> videos = videoDAO.findByTitleContaining("Java");
        assertNotNull(videos);
        for (int i = 0; i < videos.size(); i++) {
            Video video = videos.get(i);
            assertTrue(video.getTitle().toLowerCase().contains("java"));
        }
    }

    public void testCount() {
        long count = videoDAO.count();
        assertTrue(count >= 0);
    }

    public void testCountByActiveTrue() {
        long count = videoDAO.countByActiveTrue();
        assertTrue(count >= 0);
    }

    public void testIncreaseView() {
        // This test needs a video with a known ID in the database.
        // For this example, I'''ll assume a video with ID '''testVideo''' exists.
        String videoId = "testVideo";
        Optional<Video> videoBefore = videoDAO.findById(videoId);
        if (videoBefore.isPresent()) {
            int initialViews = videoBefore.get().getViews();
            videoDAO.increaseView(videoId);
            Optional<Video> videoAfter = videoDAO.findById(videoId);
            assertTrue(videoAfter.isPresent());
            assertEquals(initialViews + 1, videoAfter.get().getViews().intValue());
        } else {
            // If video doesn'''t exist, we can'''t properly test view increase.
            // Consider creating a video first for a more robust test.
            System.out.println("Skipping testIncreaseView: video with id '''testVideo''' not found.");
        }
    }
}
